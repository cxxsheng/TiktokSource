package X;

import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19778112Js implements BdpDownloadService {
    @Override // com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService
    public final void onAppDestroy(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C12K7 c12k7LIZ = C12K3.LIZ(true);
        Intrinsics.checkNotNullExpressionValue(c12k7LIZ, "get(true)");
        c12k7LIZ.onAppDestroy(appContext.getUniqueId());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService
    public final void onAppPause(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C12K7 c12k7LIZ = C12K3.LIZ(true);
        Intrinsics.checkNotNullExpressionValue(c12k7LIZ, "get(true)");
        c12k7LIZ.onAppPause(appContext.getUniqueId());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService
    public final void onAppResume(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C12K7 c12k7LIZ = C12K3.LIZ(true);
        Intrinsics.checkNotNullExpressionValue(c12k7LIZ, "get(true)");
        c12k7LIZ.onAppResume(appContext.getUniqueId());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService
    public final JSONObject getDownloadTaskStatus(BdpAppContext appContext, DownloadModel model) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(model, "model");
        C12K7 c12k7LIZ = C12K3.LIZ(model.downloadInMainProcess);
        BdpDownloadResponse downloadResponse = null;
        if (c12k7LIZ == null) {
            return null;
        }
        String strLIZ = C19778412Jv.LIZ(model.targetVersion, model.downloadUrl, model.pkgName, model.downloadInMainProcess);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getDownloadStatus(\n     …adInMainProcess\n        )");
        String str = model.downloadUrl;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            BdpDownloadTask bdpDownloadTask = C19777912Jq.LIZ.get(C19778412Jv.LIZIZ(str));
            if (bdpDownloadTask != null) {
                downloadResponse = c12k7LIZ.getDownloadResponse(bdpDownloadTask);
            }
        }
        if (downloadResponse != null) {
            JSONObject jSONObjectPut = new JSONObject().put("status", strLIZ).put("data", new JSONObject().put("progress", downloadResponse.d).put("packageSize", downloadResponse.b).put("downloadedSize", downloadResponse.c));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …rentSize())\n            )");
            return jSONObjectPut;
        }
        return new JSONObject().put("status", strLIZ);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService
    public final void operateDownloadTask(BdpAppContext appContext, DownloadModel model, DownloadCallback callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpDownloadServiceImpl", "operateDownloadTask");
        }
        BdpDownloadTask bdpDownloadTaskLIZ = C19777912Jq.LIZ(model);
        if (bdpDownloadTaskLIZ == null) {
            callback.onFailure(1, "can not get or create a BdpDownloadTask");
            return;
        }
        bdpDownloadTaskLIZ.LIZIZ(appContext);
        C12K7 c12k7LIZ = C12K3.LIZ(model.downloadInMainProcess);
        Intrinsics.checkNotNullExpressionValue(c12k7LIZ, "get(model.downloadInMainProcess)");
        if (TextUtils.equals(model.operation, "pause")) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BdpDownloadServiceImpl", "pause");
            }
            c12k7LIZ.pause(bdpDownloadTaskLIZ);
            callback.onSuccess(null);
            return;
        }
        if (TextUtils.equals(model.operation, "resume")) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BdpDownloadServiceImpl", "resume");
            }
            c12k7LIZ.resume(bdpDownloadTaskLIZ);
            BdpDownloadResponse downloadResponse = c12k7LIZ.getDownloadResponse(bdpDownloadTaskLIZ);
            if (downloadResponse != null && downloadResponse.d > 0) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BdpDownloadServiceImpl", "resume msg to JS");
                }
                callback.onDownloadTaskStateChanged("progress", new JSONObject().put("progress", downloadResponse.d));
            }
            callback.onSuccess(null);
            return;
        }
        if (TextUtils.equals(model.operation, "cancel")) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BdpDownloadServiceImpl", "cancel");
            }
            c12k7LIZ.cancel(bdpDownloadTaskLIZ);
            callback.onSuccess(null);
            return;
        }
        callback.onFailure(2, "param:operation illegal");
        callback.onDownloadTaskStateChanged("error", new JSONObject().put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "js_action error"));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.download.BdpDownloadService
    public final void createDownloadTask(final BdpAppContext appContext, DownloadModel model, final DownloadCallback callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createDownloadTask, model: ");
            sb.append(model);
            BdpLogger.d("BdpDownloadServiceImpl", StringBuilderCache.release(sb));
        }
        final BdpDownloadTask bdpDownloadTaskLIZ = C19777912Jq.LIZ(model);
        if (bdpDownloadTaskLIZ == null) {
            callback.onFailure(1, "can not get or create a BdpDownloadTask");
            return;
        }
        bdpDownloadTaskLIZ.LIZIZ(appContext);
        C12K7 c12k7LIZ = C12K3.LIZ(model.downloadInMainProcess);
        Intrinsics.checkNotNullExpressionValue(c12k7LIZ, "get(model.downloadInMainProcess)");
        if (C19778412Jv.LIZJ(model.targetVersion, model.pkgName)) {
            Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(appContext.getApplicationContext().getPackageManager(), model.pkgName);
            if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "downloadApp", intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appContext.getApplicationContext(), intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BdpDownloadServiceImpl", "本地校验 installed");
            }
            callback.onSuccess(new JSONObject().put("status", "installed"));
            callback.onDownloadTaskStateChanged("install", new JSONObject());
            return;
        }
        String strLIZ = C19778412Jv.LIZ(model.targetVersion, model.downloadUrl, model.pkgName, model.downloadInMainProcess);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getDownloadStatus(\n     …adInMainProcess\n        )");
        C19778812Jz c19778812JzLIZ = C19778812Jz.LIZ(model.downloadUrl);
        Intrinsics.checkNotNullExpressionValue(c19778812JzLIZ, "get(model.downloadUrl)");
        c19778812JzLIZ.LIZ = strLIZ;
        if (TextUtils.equals("finished", strLIZ)) {
            IAppInfo appInfo = appContext.getAppInfo();
            String str = bdpDownloadTaskLIZ.j;
            BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_app_install_start", appInfo);
            if (str == null) {
                str = "";
            }
            builder.kv("product_type", str);
            builder.build().flush();
        }
        callback.onSuccess(new JSONObject().put("status", strLIZ));
        callback.onDownloadTaskStateChanged(strLIZ, new JSONObject());
        c12k7LIZ.LIZ(bdpDownloadTaskLIZ, new C12K0(appContext, bdpDownloadTaskLIZ, callback) { // from class: X.12Jt
            public final BdpAppContext LIZ;
            public final BdpDownloadTask LIZIZ;
            public final DownloadCallback LIZJ;

            @Override // X.C12K0
            public final void LIZLLL(BdpDownloadResponse bdpDownloadResponse) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BdpDownloadListenerWrapper", "download onPrepare");
                }
            }

            @Override // X.C12K0
            public final void LIZ(String str2) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BdpDownloadListenerWrapper", "download onAppInstalled");
                }
                this.LIZJ.onDownloadTaskStateChanged("install", new JSONObject());
                String str3 = this.LIZIZ.c;
                if (!TextUtils.isEmpty(str3)) {
                    C19778812Jz.LIZIZ.remove(str3);
                }
                C19778312Ju.LIZJ(this.LIZ.getAppInfo(), "success", this.LIZIZ.j);
            }

            @Override // X.C12K0
            public final void LIZIZ(BdpDownloadResponse bdpDownloadResponse) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BdpDownloadListenerWrapper", "download onPause");
                }
                C19778812Jz.LIZ(this.LIZIZ.c).LIZ = "paused";
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePutObj(jSONObject, "progress", Integer.valueOf(bdpDownloadResponse.d));
                JsonUtils.safePutObj(jSONObject, "packageSize", Long.valueOf(bdpDownloadResponse.b));
                JsonUtils.safePutObj(jSONObject, "downloadedSize", Long.valueOf(bdpDownloadResponse.c));
                this.LIZJ.onDownloadTaskStateChanged("pause", jSONObject);
            }

            @Override // X.C12K0
            public final void LIZJ(BdpDownloadResponse bdpDownloadResponse) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BdpDownloadListenerWrapper", "download onCanceled");
                }
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePutObj(jSONObject, "packageSize", Long.valueOf(bdpDownloadResponse.b));
                JsonUtils.safePutObj(jSONObject, "downloadedSize", Long.valueOf(bdpDownloadResponse.b));
                this.LIZJ.onDownloadTaskStateChanged("cancel", jSONObject);
                C19778812Jz c19778812JzLIZ2 = C19778812Jz.LIZ(this.LIZIZ.c);
                if (!TextUtils.equals("canceled", c19778812JzLIZ2.LIZ)) {
                    c19778812JzLIZ2.LIZ = "canceled";
                    C19778312Ju.LIZIZ(this.LIZ.getAppInfo(), bdpDownloadResponse, "cancel", -1, "");
                }
            }

            @Override // X.C12K0
            public final void LJFF(BdpDownloadResponse bdpDownloadResponse) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BdpDownloadListenerWrapper", "download onSuccessed(finish)");
                }
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePutObj(jSONObject, "packageSize", Long.valueOf(bdpDownloadResponse.b));
                JsonUtils.safePutObj(jSONObject, "downloadedSize", Long.valueOf(bdpDownloadResponse.c));
                this.LIZJ.onDownloadTaskStateChanged("finish", jSONObject);
                C19778812Jz c19778812JzLIZ2 = C19778812Jz.LIZ(this.LIZIZ.c);
                if (!TextUtils.equals("finished", c19778812JzLIZ2.LIZ)) {
                    c19778812JzLIZ2.LIZ = "finished";
                    String str2 = "";
                    C19778312Ju.LIZIZ(this.LIZ.getAppInfo(), bdpDownloadResponse, "success", -1, "");
                    IAppInfo appInfo2 = this.LIZ.getAppInfo();
                    String str3 = this.LIZIZ.j;
                    BdpAppEvent.Builder builder2 = new BdpAppEvent.Builder("mp_app_install_start", appInfo2);
                    if (str3 != null) {
                        str2 = str3;
                    }
                    builder2.kv("product_type", str2);
                    builder2.build().flush();
                }
            }

            @Override // X.C12K0
            public final void LJIIIIZZ(BdpDownloadResponse bdpDownloadResponse) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download onProgress");
                    sb2.append(bdpDownloadResponse.d);
                    BdpLogger.d("BdpDownloadListenerWrapper", StringBuilderCache.release(sb2));
                }
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePutObj(jSONObject, "progress", Integer.valueOf(bdpDownloadResponse.d));
                JsonUtils.safePutObj(jSONObject, "packageSize", Long.valueOf(bdpDownloadResponse.b));
                JsonUtils.safePutObj(jSONObject, "downloadedSize", Long.valueOf(bdpDownloadResponse.c));
                this.LIZJ.onDownloadTaskStateChanged("progress", jSONObject);
            }

            @Override // X.C12K0
            public final void LJ(BdpDownloadResponse bdpDownloadResponse) {
                JSONObject jSONObject;
                String strOptString;
                BdpDownloadTask bdpDownloadTask;
                String str2;
                BdpDownloadTask bdpDownloadTask2;
                BdpDownloadTask bdpDownloadTask3;
                boolean z = false;
                int i = 1;
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BdpDownloadListenerWrapper", "download onStart");
                }
                C19778812Jz c19778812JzLIZ2 = C19778812Jz.LIZ(this.LIZIZ.c);
                if (!TextUtils.equals("finished", c19778812JzLIZ2.LIZ)) {
                    if (TextUtils.equals("paused", c19778812JzLIZ2.LIZ)) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("BdpDownloadListenerWrapper", "download onResume");
                        }
                    } else {
                        i = 0;
                    }
                    BdpAppEvent.Builder builder2 = new BdpAppEvent.Builder("mp_app_download_start", this.LIZ.getAppInfo());
                    JSONObject jSONObject2 = null;
                    if (bdpDownloadResponse != null && (bdpDownloadTask3 = bdpDownloadResponse.a) != null) {
                        jSONObject = bdpDownloadTask3.h;
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("use_downloader");
                    } else {
                        strOptString = "default";
                    }
                    builder2.kv("use_downloader", strOptString);
                    if (bdpDownloadResponse != null && (bdpDownloadTask2 = bdpDownloadResponse.a) != null) {
                        z = bdpDownloadTask2.i;
                    }
                    builder2.kv("download_in_main_process", Boolean.valueOf(z));
                    builder2.kv("is_continue", Integer.valueOf(i));
                    String str3 = "";
                    if (bdpDownloadResponse != null && (bdpDownloadTask = bdpDownloadResponse.a) != null && (str2 = bdpDownloadTask.j) != null) {
                        str3 = str2;
                    }
                    builder2.kv("product_type", str3);
                    if (bdpDownloadResponse != null) {
                        jSONObject2 = bdpDownloadResponse.e;
                    }
                    builder2.addKVJsonObject(jSONObject2);
                    String strLIZ2 = C19778312Ju.LIZ(bdpDownloadResponse, "location");
                    if (!TextUtils.isEmpty(strLIZ2)) {
                        builder2.kv("location", strLIZ2);
                    }
                    String strLIZ3 = C19778312Ju.LIZ(bdpDownloadResponse, "item_id");
                    if (!TextUtils.isEmpty(strLIZ3)) {
                        builder2.kv("item_id", strLIZ3);
                    }
                    String strLIZ4 = C19778312Ju.LIZ(bdpDownloadResponse, "groupId");
                    if (!TextUtils.isEmpty(strLIZ4)) {
                        builder2.kv("groupId", strLIZ4);
                    }
                    String strLIZ5 = C19778312Ju.LIZ(bdpDownloadResponse, "searchId");
                    if (!TextUtils.isEmpty(strLIZ5)) {
                        builder2.kv("searchId", strLIZ5);
                    }
                    String strLIZ6 = C19778312Ju.LIZ(bdpDownloadResponse, "pageEnterFrom");
                    if (!TextUtils.isEmpty(strLIZ6)) {
                        builder2.kv("pageEnterFrom", strLIZ6);
                    }
                    String strLIZ7 = C19778312Ju.LIZ(bdpDownloadResponse, "daoliuClick");
                    if (!TextUtils.isEmpty(strLIZ7)) {
                        builder2.kv("daoliuClick", strLIZ7);
                    }
                    String strLIZ8 = C19778312Ju.LIZ(bdpDownloadResponse, "isAlert");
                    if (!TextUtils.isEmpty(strLIZ8)) {
                        builder2.kv("isAlert", strLIZ8);
                    }
                    String strLIZ9 = C19778312Ju.LIZ(bdpDownloadResponse, "daoliuGroupId");
                    if (!TextUtils.isEmpty(strLIZ9)) {
                        builder2.kv("daoliuGroupId", strLIZ9);
                    }
                    String strLIZ10 = C19778312Ju.LIZ(bdpDownloadResponse, "enter_micro_pattern");
                    if (!TextUtils.isEmpty(strLIZ10)) {
                        builder2.kv("enter_micro_pattern", strLIZ10);
                    }
                    builder2.build().flush();
                    c19778812JzLIZ2.LIZ = "start";
                }
                JSONObject jSONObject3 = new JSONObject();
                JsonUtils.safePutObj(jSONObject3, "packageSize", Long.valueOf(bdpDownloadResponse.b));
                JsonUtils.safePutObj(jSONObject3, "downloadedSize", Long.valueOf(bdpDownloadResponse.c));
                this.LIZJ.onDownloadTaskStateChanged("start", jSONObject3);
            }

            {
                this.LIZ = appContext;
                this.LIZIZ = bdpDownloadTaskLIZ;
                this.LIZJ = callback;
            }

            @Override // X.C12K0
            public final void LJI(String str2, String str3, String str4) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("BdpDownloadListenerWrapper", "download onAppInstallError");
                }
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePutObj(jSONObject, BgAudioManagerClient.API_CALLBACK_ERRMSG, str4);
                this.LIZJ.onDownloadTaskStateChanged("error", jSONObject);
                C19778312Ju.LIZJ(this.LIZ.getAppInfo(), "fail", this.LIZIZ.j);
            }

            @Override // X.C12K0
            public final void LJII(BdpDownloadResponse bdpDownloadResponse, int i, String str2) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download onFailed:");
                    sb2.append(i);
                    sb2.append(" ");
                    sb2.append(str2);
                    BdpLogger.d("BdpDownloadListenerWrapper", StringBuilderCache.release(sb2));
                }
                JSONObject jSONObject = new JSONObject();
                JsonUtils.safePutObj(jSONObject, "errCode", Integer.valueOf(i));
                JsonUtils.safePutObj(jSONObject, BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
                JsonUtils.safePutObj(jSONObject, "packageSize", Long.valueOf(bdpDownloadResponse.b));
                JsonUtils.safePutObj(jSONObject, "downloadedSize", Long.valueOf(bdpDownloadResponse.b));
                this.LIZJ.onDownloadTaskStateChanged("fail", jSONObject);
                C19778812Jz c19778812JzLIZ2 = C19778812Jz.LIZ(this.LIZIZ.c);
                if (!TextUtils.equals("failed", c19778812JzLIZ2.LIZ)) {
                    c19778812JzLIZ2.LIZ = "failed";
                    C19778312Ju.LIZIZ(this.LIZ.getAppInfo(), bdpDownloadResponse, "fail", i, str2);
                }
            }
        });
        c12k7LIZ.download(bdpDownloadTaskLIZ);
    }
}
