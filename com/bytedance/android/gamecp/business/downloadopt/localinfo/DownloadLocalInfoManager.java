package com.bytedance.android.gamecp.business.downloadopt.localinfo;

import X.C0HJ7;
import X.C11MF;
import X.C11N0;
import X.C11QG;
import X.C11U1;
import X.C11UI;
import X.C11UL;
import X.C11XA;
import X.C19530411Ml;
import X.InterfaceC19531711My;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadTaskKeyManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadLocalInfoManager {
    public static final DownloadLocalInfoManager LIZ = new DownloadLocalInfoManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(4));
    public static final String LIZJ = "DownloadLocalInfo";
    public static final SharedPreferences LIZLLL = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "sp_download_task_info", 0);
    public static final SharedPreferences LJ = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "sp_task_info_key_url", 0);
    public static final SharedPreferences LJFF = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "sp_task_group_info", 0);
    public static final SharedPreferences LJI = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "sp_task_use_new_downloader", 0);
    public static final SharedPreferences LJII = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "sp_latest_download_time", 0);
    public static final SharedPreferences LJIIIIZZ = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "sp_latest_finish_time", 0);

    public static JSONObject LIZLLL(String str) {
        boolean z;
        if (str == null) {
            return null;
        }
        try {
            String strLIZ = C0HJ7.LIZ(str);
            SharedPreferences sharedPreferences = LIZLLL;
            String string = sharedPreferences.getString(strLIZ, "");
            boolean z2 = false;
            if (string != null && string.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                string = sharedPreferences.getString(str, "");
            }
            if (string == null || string.length() == 0) {
                z2 = true;
            }
            if (z2) {
                return null;
            }
            return new JSONObject(string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadopt.localinfo.DownloadLocalInfoManager", "getLocalDownloadInfoByUrl", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Pair LIZ(String str) throws JSONException {
        boolean z = false;
        if (LJI.getInt(str, 0) == 1) {
            z = true;
        }
        String str2 = "";
        String string = LJFF.getString(str, "");
        if (z) {
            C11UL c11ul = C11MF.LIZ;
            C11XA c11xaLJIIJ = c11ul.LJIIJ(str);
            if (c11xaLJIIJ != null) {
                Integer numValueOf = Integer.valueOf(c11xaLJIIJ.LJFF);
                C11UI c11ui = c11xaLJIIJ.LIZ;
                String str3 = c11ui.LJFF;
                if (str3 == null) {
                    str3 = "";
                }
                int i = c11ui.LJJI;
                String str4 = c11ui.LJJIFFI;
                if (str4 != null) {
                    str2 = str4;
                }
                return new Pair(numValueOf, new C11N0(str3, i, str2));
            }
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            C11U1 c11u1 = C19530411Ml.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("task_group", string);
            c11u1.getClass();
            C11XA c11xaLJIIIZ = c11ul.LJIIIZ(C11U1.LJ(jSONObject));
            if (c11xaLJIIIZ != null) {
                Integer numValueOf2 = Integer.valueOf(c11xaLJIIIZ.LJFF);
                C11UI c11ui2 = c11xaLJIIIZ.LIZ;
                String str5 = c11ui2.LJFF;
                if (str5 == null) {
                    str5 = "";
                }
                int i2 = c11ui2.LJJI;
                String str6 = c11ui2.LJJIFFI;
                if (str6 != null) {
                    str2 = str6;
                }
                return new Pair(numValueOf2, new C11N0(str5, i2, str2));
            }
        } else {
            NativeDownloadModel nativeModelByUrl = ModelManager.getInstance().getNativeModelByUrl(str);
            if (nativeModelByUrl != null) {
                Integer numValueOf3 = Integer.valueOf(nativeModelByUrl.getDownloadId());
                String packageName = nativeModelByUrl.getPackageName();
                if (packageName == null) {
                    packageName = "";
                }
                int versionCode = nativeModelByUrl.getVersionCode();
                String versionName = nativeModelByUrl.getVersionName();
                if (versionName != null) {
                    str2 = versionName;
                }
                return new Pair(numValueOf3, new C11N0(packageName, versionCode, str2));
            }
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            DownloadTaskKeyManager downloadTaskKeyManager = DownloadTaskKeyManager.getInstance();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("task_group", string);
            NativeDownloadModel nativeModelByTaskKey = ModelManager.getInstance().getNativeModelByTaskKey(downloadTaskKeyManager.getDownloadTaskKey(11, jSONObject2));
            if (nativeModelByTaskKey != null) {
                Integer numValueOf4 = Integer.valueOf(nativeModelByTaskKey.getDownloadId());
                String packageName2 = nativeModelByTaskKey.getPackageName();
                if (packageName2 == null) {
                    packageName2 = "";
                }
                int versionCode2 = nativeModelByTaskKey.getVersionCode();
                String versionName2 = nativeModelByTaskKey.getVersionName();
                if (versionName2 != null) {
                    str2 = versionName2;
                }
                return new Pair(numValueOf4, new C11N0(packageName2, versionCode2, str2));
            }
        }
        return null;
    }

    public static void LJFF(JSONObject jSONObject, InterfaceC19531711My interfaceC19531711My) {
        if (interfaceC19531711My != null) {
            interfaceC19531711My.onResult(jSONObject);
        }
    }

    public static void LJI(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("biz_type", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('#');
        sb.append(strOptString);
        LJII.edit().putLong(StringBuilderCache.release(sb), System.currentTimeMillis()).apply();
    }

    public static void LIZIZ(String str, InterfaceC19531711My interfaceC19531711My) {
        try {
            JSONObject jSONObject = new JSONObject();
            Map<String, ?> all = LJII.getAll();
            if (all != null && !all.isEmpty()) {
                long j = 0;
                String strSubstring = "";
                for (String str2 : all.keySet()) {
                    if (!TextUtils.isEmpty(str2)) {
                        Intrinsics.checkNotNull(str2);
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, "#", 0, false, 6, (Object) null);
                        if (iLastIndexOf$default != -1) {
                            String strSubstring2 = str2.substring(iLastIndexOf$default + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            if (TextUtils.equals(strSubstring2, str)) {
                                long j2 = LJII.getLong(str2, 0L);
                                if (j2 != 0 && j2 > j) {
                                    strSubstring = str2.substring(0, iLastIndexOf$default);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    j = j2;
                                }
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(strSubstring)) {
                    jSONObject.putOpt("downloadList", new JSONArray());
                    jSONObject.putOpt("biz_type", str);
                    LJFF(jSONObject, interfaceC19531711My);
                    return;
                }
                SharedPreferences sharedPreferences = LIZLLL;
                String string = sharedPreferences.getString(C0HJ7.LIZ(strSubstring), "");
                if (TextUtils.isEmpty(string)) {
                    string = sharedPreferences.getString(strSubstring, "");
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("raw_data");
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("status", "latest_download");
                jSONObject2.putOpt("appad", jSONObjectOptJSONObject);
                jSONArray.put(jSONObject2);
                jSONObject.putOpt("downloadList", jSONArray);
                jSONObject.putOpt("biz_type", str);
                LJFF(jSONObject, interfaceC19531711My);
                return;
            }
            jSONObject.putOpt("downloadList", new JSONArray());
            jSONObject.putOpt("biz_type", str);
            LJFF(jSONObject, interfaceC19531711My);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.downloadopt.localinfo.DownloadLocalInfoManager", "glatdowta", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LIZJ(Context context, String str, JSONObject jSONObject, InterfaceC19531711My interfaceC19531711My) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            SharedPreferences sharedPreferences = LJIIIIZZ;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Map<String, ?> all = sharedPreferences.getAll();
            if (all != null && !all.isEmpty()) {
                String str2 = "";
                String str3 = "";
                long j = 0;
                for (String str4 : all.keySet()) {
                    if (!TextUtils.isEmpty(str4)) {
                        Intrinsics.checkNotNull(str4);
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str4, "#", 0, false, 6, (Object) null);
                        if (iLastIndexOf$default != -1) {
                            String strSubstring = str4.substring(iLastIndexOf$default + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (TextUtils.equals(strSubstring, str)) {
                                String strSubstring2 = str4.substring(0, iLastIndexOf$default);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(context, strSubstring2);
                                if (appDownloadInfo == null) {
                                    editorEdit.remove(strSubstring2);
                                } else if (C11QG.LIZ(context, jSONObject, appDownloadInfo)) {
                                    editorEdit.remove(strSubstring2);
                                } else if (!DownloadFileUtils.existsAndNotEmpty(new DownloadFile(appDownloadInfo.getSavePath(), appDownloadInfo.getName()))) {
                                    editorEdit.remove(strSubstring2);
                                } else {
                                    long j2 = LJIIIIZZ.getLong(str4, 0L);
                                    if (j2 != 0 && j2 > j) {
                                        str3 = strSubstring2;
                                        j = j2;
                                    }
                                }
                            }
                        }
                    }
                }
                editorEdit.apply();
                if (TextUtils.isEmpty(str3)) {
                    jSONObject2.putOpt("downloadList", new JSONArray());
                    jSONObject2.putOpt("biz_type", str);
                    LJFF(jSONObject2, interfaceC19531711My);
                    return;
                }
                SharedPreferences sharedPreferences2 = LIZLLL;
                String string = sharedPreferences2.getString(C0HJ7.LIZ(str3), "");
                if (TextUtils.isEmpty(string)) {
                    String string2 = sharedPreferences2.getString(str3, "");
                    if (string2 != null) {
                        str2 = string2;
                    }
                    string = str2;
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("raw_data");
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt("status", "latest_finish");
                jSONObject3.putOpt("appad", jSONObjectOptJSONObject);
                jSONArray.put(jSONObject3);
                jSONObject2.putOpt("downloadList", jSONArray);
                jSONObject2.putOpt("biz_type", str);
                LJFF(jSONObject2, interfaceC19531711My);
                return;
            }
            jSONObject2.putOpt("downloadList", new JSONArray());
            jSONObject2.putOpt("biz_type", str);
            LJFF(jSONObject2, interfaceC19531711My);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.downloadopt.localinfo.DownloadLocalInfoManager", "glatfin1ta", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJ(String str, String str2, SharedPreferences.Editor editor, SharedPreferences.Editor editor2, SharedPreferences.Editor editor3, SharedPreferences.Editor editor4) {
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            editor.remove(str).remove(str2);
            editor3.remove(str);
            editor2.remove(str2);
            editor4.remove(str2);
            return;
        }
        editor.remove(str2);
    }
}
