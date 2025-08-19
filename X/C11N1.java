package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadStatusChangeListener2;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11N1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11N1 implements DownloadCompletedListener {
    public final C11N4 LIZ;
    public final Map<String, AdDownloadModel> LIZIZ;
    public final Map<String, Map<Integer, DownloadStatusChangeListener>> LIZJ;
    public final Map<String, JSONObject> LIZLLL;
    public final TTDownloader LJ;
    public final int LJFF;
    public final Context LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final TransmitHandler LJIIJ;

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) {
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
    }

    public final void LJ() {
        for (AdDownloadModel adDownloadModel : ((HashMap) this.LIZIZ).values()) {
            if (adDownloadModel != null) {
                this.LJ.unbind(adDownloadModel.getDownloadUrl(), this.LJFF);
            }
        }
    }

    public static Activity LIZ(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        if (!((HashMap) this.LIZIZ).containsKey(downloadInfo.getUrl())) {
            return;
        }
        DownloadComponentManager.getInstance().submitCPUTask(new C11LD(this, downloadInfo));
    }

    public final void LJI(final JSONObject jSONObject, final InterfaceC19531711My interfaceC19531711My) {
        this.LJIIJ.post(new Runnable() { // from class: X.11N3
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a = "gsdk.downloadListEvent";

            @Override // java.lang.Runnable
            public final void run() {
                C11N4 c11n4 = this.d.LIZ;
                if (c11n4 != null) {
                    c11n4.LJ(this.a, jSONObject);
                }
                InterfaceC19531711My interfaceC19531711My2 = interfaceC19531711My;
                if (interfaceC19531711My2 != null) {
                    interfaceC19531711My2.onResult(jSONObject);
                }
            }
        });
    }

    public final String LIZLLL(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel) {
        int status = downloadInfo.getStatus();
        if (status != -3) {
            if (status != -2) {
                if (status != -1) {
                    if (status == 1 || status == 2 || status == 3 || status == 4 || status == 5 || status == 7 || status == 8) {
                        return "download_active";
                    }
                    String str = "";
                    if (status == 11) {
                        Iterator it = ((Map) ((ConcurrentHashMap) this.LIZJ).get(downloadInfo.getUrl())).values().iterator();
                        while (it.hasNext()) {
                            if (!(it.next() instanceof DownloadStatusChangeListener2)) {
                                str = "download_active";
                            } else {
                                str = "waiting_patch_apply";
                            }
                        }
                    }
                    return str;
                }
                return "download_failed";
            }
            return "download_paused";
        }
        if (ToolUtils.isInstalledApp(nativeDownloadModel)) {
            return "installed";
        }
        return "download_finished";
    }

    public final void LIZIZ(String str, InterfaceC19531711My interfaceC19531711My) {
        int iLastIndexOf;
        try {
            JSONObject jSONObject = new JSONObject();
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_latest_download_time", 0);
            Map<String, ?> all = sharedPreferences.getAll();
            if (all != null && !all.isEmpty()) {
                String strSubstring = "";
                long j = 0;
                for (String str2 : all.keySet()) {
                    if (!TextUtils.isEmpty(str2) && (iLastIndexOf = str2.lastIndexOf("#")) != -1 && TextUtils.equals(str2.substring(iLastIndexOf + 1), str)) {
                        long j2 = sharedPreferences.getLong(str2, 0L);
                        if (j2 != 0 && j2 > j) {
                            strSubstring = str2.substring(0, iLastIndexOf);
                            j = j2;
                        }
                    }
                }
                if (TextUtils.isEmpty(strSubstring)) {
                    jSONObject.putOpt("downloadList", new JSONArray());
                    jSONObject.putOpt("biz_type", str);
                    LJI(jSONObject, interfaceC19531711My);
                    return;
                }
                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0);
                String string = sharedPreferences2.getString(C0HJ7.LIZ(strSubstring), "");
                if (TextUtils.isEmpty(string)) {
                    string = sharedPreferences2.getString(strSubstring, "");
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("raw_data");
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("status", "latest_download");
                jSONObject2.putOpt("appad", jSONObjectOptJSONObject);
                jSONArray.put(jSONObject2);
                jSONObject.putOpt("downloadList", jSONArray);
                jSONObject.putOpt("biz_type", str);
                LJI(jSONObject, interfaceC19531711My);
                return;
            }
            jSONObject.putOpt("downloadList", new JSONArray());
            jSONObject.putOpt("biz_type", str);
            LJI(jSONObject, interfaceC19531711My);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.gap1", "glatdowta", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
        boolean z;
        if (downloadInfo == null) {
            return;
        }
        if (GameCenterBase.LJIIIIZZ().LJI().optInt("clear_task_group", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        AdDownloadModel adDownloadModel = (AdDownloadModel) ((HashMap) this.LIZIZ).get(downloadInfo.getUrl());
        if ((adDownloadModel != null && adDownloadModel.getDownloadSettings() != null && adDownloadModel.getDownloadSettings().optInt("download_finish_clear_task_group", 1) == 0) || !z) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0);
            String string = sharedPreferences.getString(C0HJ7.LIZ(downloadInfo.getUrl()), "");
            if (TextUtils.isEmpty(string)) {
                string = sharedPreferences.getString(downloadInfo.getUrl(), "");
            }
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("raw_data");
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("task_group", ""))) {
                    jSONObjectOptJSONObject.put("task_group", "");
                    sharedPreferences.edit().putString(C0HJ7.LIZ(downloadInfo.getUrl()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
                    sharedPreferences.getAll();
                }
            }
            KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_group_info", 0).edit().remove(downloadInfo.getUrl()).apply();
            KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_use_new_downloader", 0).edit().remove(downloadInfo.getUrl()).apply();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.gap1", "oins3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C11N1(Context context, boolean z, C11N4 c11n4) {
        boolean z2;
        Context applicationContext = context.getApplicationContext();
        this.LJI = applicationContext;
        this.LIZ = c11n4;
        this.LIZIZ = new HashMap();
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new HashMap();
        this.LJFF = hashCode();
        if (GameCenterBase.LJIIIIZZ().LJII().optInt("need_independent_process", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIIIIZZ = z2;
        this.LJII = GameCenterBase.LJIIIIZZ().LJII().optInt("patch_apply_show_progress", 0) == 1;
        this.LJ = TTDownloader.inst(applicationContext);
        this.LJ.addDownloadCompletedListener(this);
        this.LJIIIZ = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GAppDownloadController_<init>_mMainHandler");
        this.LJIIJ = transmitHandler;
    }

    public final void LJFF(String str, String str2, boolean z) {
        C11M4 c11m4;
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str)) {
            for (String str3 : ((ConcurrentHashMap) this.LIZJ).keySet()) {
                if (!z || !TextUtils.equals(str2, str3)) {
                    Map map = (Map) ((ConcurrentHashMap) this.LIZJ).get(str3);
                    if (map != null) {
                        Iterator it = new ArrayList(map.values()).iterator();
                        while (it.hasNext()) {
                            DownloadStatusChangeListener downloadStatusChangeListener = (DownloadStatusChangeListener) it.next();
                            if ((downloadStatusChangeListener instanceof C11M4) && (jSONObject = (c11m4 = (C11M4) downloadStatusChangeListener).d) != null && TextUtils.equals(jSONObject.optString("task_group", ""), str)) {
                                GameCenterBase gameCenterBaseLJIIIIZZ = GameCenterBase.LJIIIIZZ();
                                Context context = this.LJI;
                                C11OZ c11oz = gameCenterBaseLJIIIIZZ.LJII;
                                if (c11oz != null) {
                                    c11oz.LJII(context, jSONObject);
                                }
                                InterfaceC19528811Lv interfaceC19528811Lv = c11m4.c;
                                boolean z2 = c11m4.e;
                                GameCenterBase gameCenterBaseLJIIIIZZ2 = GameCenterBase.LJIIIIZZ();
                                Context context2 = this.LJI;
                                if (gameCenterBaseLJIIIIZZ2.LJII == null) {
                                    gameCenterBaseLJIIIIZZ2.LJII = new C11OZ(context2);
                                }
                                gameCenterBaseLJIIIIZZ2.LJII.LJI(context2, jSONObject, interfaceC19528811Lv, z2);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LJII(Context context, C11P3 c11p3, AdDownloadModel adDownloadModel, AdDownloadModel adDownloadModel2) {
        int i = c11p3.LJIL;
        if (i != -1) {
            if (i != 0) {
                if (i == 1) {
                    adDownloadModel.setNeedWifi(true);
                    if (adDownloadModel2 != null) {
                        adDownloadModel2.setNeedWifi(true);
                    }
                    if (!DownloadUtils.isWifi(context)) {
                        adDownloadModel.setIsShowToast(false);
                        return;
                    }
                    return;
                }
                return;
            }
            adDownloadModel.setNeedWifi(false);
            if (adDownloadModel2 == null) {
                return;
            }
            adDownloadModel2.setNeedWifi(false);
            return;
        }
        if (adDownloadModel2 == null || !adDownloadModel2.isNeedWifi()) {
            return;
        }
        adDownloadModel.setNeedWifi(true);
        if (DownloadUtils.isWifi(context)) {
            return;
        }
        adDownloadModel.setIsShowToast(false);
    }

    public final void LIZJ(Context context, String str, JSONObject jSONObject, InterfaceC19531711My interfaceC19531711My) {
        int iLastIndexOf;
        try {
            JSONObject jSONObject2 = new JSONObject();
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_latest_finish_time", 0);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Map<String, ?> all = sharedPreferences.getAll();
            if (all != null && !all.isEmpty()) {
                String str2 = "";
                long j = 0;
                for (String str3 : all.keySet()) {
                    if (!TextUtils.isEmpty(str3) && (iLastIndexOf = str3.lastIndexOf("#")) != -1 && TextUtils.equals(str3.substring(iLastIndexOf + 1), str)) {
                        String strSubstring = str3.substring(0, iLastIndexOf);
                        DownloadInfo downloadInfo = TTDownloader.inst(context).getDownloadInfo(strSubstring);
                        if (downloadInfo == null) {
                            editorEdit.remove(strSubstring);
                        } else if (C11QG.LIZ(context, jSONObject, downloadInfo)) {
                            editorEdit.remove(strSubstring);
                        } else if (!DownloadFileUtils.existsAndNotEmpty(new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName()))) {
                            editorEdit.remove(strSubstring);
                        } else {
                            long j2 = sharedPreferences.getLong(str3, 0L);
                            if (j2 != 0 && j2 > j) {
                                str2 = strSubstring;
                                j = j2;
                            }
                        }
                    }
                }
                editorEdit.apply();
                if (TextUtils.isEmpty(str2)) {
                    jSONObject2.putOpt("downloadList", new JSONArray());
                    jSONObject2.putOpt("biz_type", str);
                    LJI(jSONObject2, interfaceC19531711My);
                    return;
                }
                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0);
                String string = sharedPreferences2.getString(C0HJ7.LIZ(str2), "");
                if (TextUtils.isEmpty(string)) {
                    string = sharedPreferences2.getString(str2, "");
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("raw_data");
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt("status", "latest_finish");
                jSONObject3.putOpt("appad", jSONObjectOptJSONObject);
                jSONArray.put(jSONObject3);
                jSONObject2.putOpt("downloadList", jSONArray);
                jSONObject2.putOpt("biz_type", str);
                LJI(jSONObject2, interfaceC19531711My);
                return;
            }
            jSONObject2.putOpt("downloadList", new JSONArray());
            jSONObject2.putOpt("biz_type", str);
            LJI(jSONObject2, interfaceC19531711My);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.gap1", "glatfin1ta", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
