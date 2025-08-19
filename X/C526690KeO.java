package X;

import O.O;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.media.IUploadMediaFileAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526690KeO implements IUploadMediaFileAbility {
    public SparseArray<AvatarUri> LIZ;
    public List<String> LIZIZ;
    public AtomicInteger LIZJ;
    public AtomicInteger LIZLLL;
    public List<WeakHandler.IHandler> LJ;
    public JSONObject LJFF;
    public IECSendJsEventCallBack LJIIL;
    public ECBaseBridgeMethod.IReturn LJIILIIL;
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public final ArrayList<String> LJIIJ = new ArrayList<>();
    public final ArrayList<String> LJIIJJI = new ArrayList<>();
    public long LJIILJJIL = 0;

    public final void LIZIZ() {
        ArrayList<String> arrayList = this.LJIIJJI;
        if (arrayList != null && !arrayList.isEmpty()) {
            try {
                final BDVideoUploader bDVideoUploader = new BDVideoUploader();
                bDVideoUploader.setUploadDomain("vas-lf-x.snssdk.com");
                bDVideoUploader.setTopAccessKey(this.LJIIIZ);
                bDVideoUploader.setTopSecretKey(this.LJIIIIZZ);
                bDVideoUploader.setTopSessionToken(this.LJII);
                bDVideoUploader.setSpaceName(this.LJI);
                C531750KmY c531750KmY = C531750KmY.LIZ;
                String str = this.LJIIJJI.get(0);
                c531750KmY.getClass();
                bDVideoUploader.setPathName(C531750KmY.LIZJ(str));
                bDVideoUploader.setServerParameter("&region=CN&appid=1128");
                bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0KeQ
                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final String getStringFromExtern(int i) {
                        return null;
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final void onUploadVideoStage(int i, long j) {
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final int videoUploadCheckNetState(int i, int i2) {
                        return 0;
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final void onLog(int i, int i2, String str2) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C526690KeO c526690KeO = this.LIZIZ;
                        if (jCurrentTimeMillis - c526690KeO.LJIILJJIL > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                            c526690KeO.LJIILJJIL = jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("upload video,onLog,what:");
                            sb.append(i);
                            sb.append(",code:");
                            sb.append(i2);
                            sb.append(",info:");
                            sb.append(str2);
                            ALog.i("HostUploadMediaFileAbility", StringBuilderCache.release(sb));
                        }
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        if (i == 1) {
                            ALog.i("HostUploadMediaFileAbility", "upload video,onNotify,MsgIsUpdateProgress");
                            try {
                                jSONObject.put("type", 1);
                                jSONObject.put("progress", bDVideoInfo.mProgress);
                                jSONObject.put("statusCode", 0);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.HostUploadMediaFileAbility$1", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            this.LIZIZ.LJIIL.sendJsEvent("H5_uploadFile", jSONObject);
                            return;
                        }
                        if (i == 0) {
                            ALog.i("HostUploadMediaFileAbility", "upload video,onNotify,MsgIsComplete");
                            try {
                                jSONObject.put("type", 1);
                                jSONObject.put("statusCode", 1);
                                jSONObject.put("vid", bDVideoInfo.mVideoId);
                                ArrayList<String> arrayList2 = this.LIZIZ.LJIIJJI;
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    jSONObject.put("local_path", this.LIZIZ.LJIIJJI.get(0));
                                }
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.HostUploadMediaFileAbility$1", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            this.LIZIZ.LJIIL.sendJsEvent("H5_uploadFile", jSONObject);
                            bDVideoUploader.close();
                            return;
                        }
                        if (i == 2) {
                            ALog.i("HostUploadMediaFileAbility", O.C("upload video,onNotify,MsgIsFail", bDVideoInfo.mErrorMsg));
                            try {
                                jSONObject.put("type", 1);
                                jSONObject.put("statusCode", 2);
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.med.HostUploadMediaFileAbility$1", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                            this.LIZIZ.LJIIL.sendJsEvent("H5_uploadFile", jSONObject);
                            bDVideoUploader.close();
                        }
                    }
                });
                bDVideoUploader.start();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos8", "upvi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMediaFileAbility
    public final void updateSendJsEventEmitter(IECSendJsEventCallBack iECSendJsEventCallBack) {
        this.LJIIL = iECSendJsEventCallBack;
    }

    public C526690KeO(IECSendJsEventCallBack iECSendJsEventCallBack) {
        this.LJIIL = iECSendJsEventCallBack;
    }

    public final void LIZ(List<String> list) {
        if (C619602Nb.LIZ(list)) {
            return;
        }
        this.LIZJ = new AtomicInteger(0);
        this.LIZLLL = new AtomicInteger(0);
        this.LIZIZ = list;
        this.LIZ = new SparseArray<>();
        int size = this.LIZIZ.size();
        this.LJ = new ArrayList();
        for (final int i = 0; i < size; i++) {
            ((ArrayList) this.LJ).add(new WeakHandler.IHandler() { // from class: X.0KeP
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                public final void handleMsg(Message message) throws JSONException {
                    C526690KeO c526690KeO = this.a;
                    int i2 = i;
                    if (c526690KeO.LIZ != null && c526690KeO.LIZLLL != null && c526690KeO.LIZJ != null && c526690KeO.LIZIZ != null) {
                        String str = c526690KeO.LJIIJ.get(i2);
                        JSONObject jSONObject = new JSONObject();
                        if (message.obj instanceof AvatarUri) {
                            try {
                                jSONObject.put("type", 0);
                                jSONObject.put("uri", ((AvatarUri) message.obj).getUri());
                                jSONObject.put("url", ((AvatarUri) message.obj).getUrlList().get(0));
                                jSONObject.put("local_path", str);
                                jSONObject.put("statusCode", 1);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos8", "lam12ihan2", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            ALog.i("HostUploadMediaFileAbility", "uploadImage success");
                        } else {
                            try {
                                jSONObject.put("type", 0);
                                jSONObject.put("local_path", str);
                                jSONObject.put("statusCode", 2);
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos8", "lam12ihan2", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            ALog.i("HostUploadMediaFileAbility", "uploadImage fail," + message.obj.toString());
                            if (message.obj instanceof ApiServerException) {
                                ALog.i("HostUploadMediaFileAbility", "uploadImage fail, errorCode:" + ((ApiException) message.obj).getErrorCode() + ",errorMes" + ((ApiServerException) message.obj).getErrorMsg());
                            }
                            if ((message.obj instanceof IOException) && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                                ALog.i("HostUploadMediaFileAbility", "uploadImage fail,network is unavailable");
                            }
                        }
                        c526690KeO.LJIIL.sendJsEvent("H5_uploadFile", jSONObject);
                    }
                }
            });
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 < arrayList.size()) {
                String str = (String) arrayList.get(i2);
                if (StringUtils.isEmpty(str)) {
                    this.LIZ.put(i2, new AvatarUri());
                    this.LIZLLL.incrementAndGet();
                } else {
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos8", "mulupima", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str)) == null) {
                        this.LIZ.put(i2, new AvatarUri());
                        this.LIZLLL.incrementAndGet();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C531060KlR.LIZJ(null));
                        sb.append("?uid=");
                        sb.append(AccountProxyService.userService().getCurUserId());
                        String strRelease = StringBuilderCache.release(sb);
                        if (!TextUtils.isEmpty("")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append("&source=");
                            sb2.append("");
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        C531750KmY.LIZ.getClass();
                        String strLIZJ = C531750KmY.LIZJ(str);
                        try {
                            WeakHandler weakHandler = new WeakHandler((WeakHandler.IHandler) ((ArrayList) this.LJ).get(i2));
                            QmiHandler.setName2(weakHandler, "HostUploadMediaFileAbility_multiUploadImages");
                            C531060KlR.LJ(4194304, weakHandler, strRelease, C531060KlR.LIZIZ(new BdFile(strLIZJ), str, 0));
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos8", "mulupima", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMediaFileAbility
    public final void upload(JSONObject jSONObject, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        this.LJIILIIL = iReturn;
        this.LJIIJ.clear();
        this.LJIIJJI.clear();
        try {
            jSONObject.optString("type");
            String strOptString = jSONObject.optString("url");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.LJIIJ.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
            }
            jSONObject.optString("auth_token");
            jSONObject.optString("access_key");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("auth_info");
            this.LJFF = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject != null) {
                this.LJI = jSONObjectOptJSONObject.optString("space_name");
                this.LJII = this.LJFF.optString("session_token");
                this.LJIIIIZZ = this.LJFF.optString("secret_access_key");
                this.LJIIIZ = this.LJFF.optString("access_key_id");
            }
            if (!"".equals(strOptString)) {
                this.LJIIJJI.add(strOptString);
            }
            LIZIZ();
            LIZ(this.LJIIJ);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("statusCode", 1);
            this.LJIILIIL.onRawSuccess(jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos8", "up", "java/lang/Exception", ProfileManager.VERSION);
            this.LJIILIIL.onFailed(-1, e.getMessage());
        }
    }
}
