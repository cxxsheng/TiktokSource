package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.C1457290nuu;
import X.C1457330nuy;
import X.C1457340nuz;
import X.C1457350nv0;
import X.C1457360nv1;
import X.C1457370nv2;
import X.C1621630sBy;
import X.C1630920sQx;
import X.C1637570sbg;
import X.C1746306lu;
import X.C941030aUE;
import X.C945080aal;
import Y.AFunctionS463S0100000_30;
import android.app.ProgressDialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.browser.api.UploadApi;
import com.bytedance.android.live.browser.jsbridge.newmethods.UploadScreenMethod;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class UploadScreenMethod extends BaseStatefulMethod<JSONObject, C1457330nuy> {
    public Disposable a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(260));
    public ProgressDialog c;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJIIIIZZ(C1457340nuz c1457340nuz) {
        finishWithResult(new C1457330nuy(1, 1, "失败", c1457340nuz));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) throws Throwable {
        boolean z;
        Single<C941030aUE<UploadResult>> singleUpload;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString(Scene.SCENE_SERVICE);
        C1457340nuz c1457340nuz = new C1457340nuz();
        final String filePath = C1746306lu.LIZ;
        if (filePath != null && filePath.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LJIIIIZZ(c1457340nuz);
            ALogger.e("UploadScreenMethod", "path is null");
            return;
        }
        if (!Intrinsics.areEqual(strOptString, "show")) {
            if (!Intrinsics.areEqual(strOptString, "upload")) {
                return;
            }
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            File file = new File(filePath);
            if (!file.exists()) {
                LJIIIIZZ(new C1457340nuz());
                ALogger.e("UploadScreenMethod", "upload error,file is not exist");
                return;
            }
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
            if (this.c == null) {
                ProgressDialog progressDialog = new ProgressDialog(getCallContext().getContext());
                this.c = progressDialog;
                progressDialog.setMessage(C1621630sBy.LJJIII(R.string.__res_0x7f11a517));
                ProgressDialog progressDialog2 = this.c;
                if (progressDialog2 != null) {
                    progressDialog2.setCancelable(false);
                }
            }
            ProgressDialog progressDialog3 = this.c;
            if (progressDialog3 != null && !progressDialog3.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(progressDialog3);
            }
            boolean zOptBoolean = params.optBoolean("use_fe_url", false);
            String strOptString2 = params.optString("url");
            Intrinsics.checkNotNull(strOptString2);
            if (zOptBoolean && new SSettingKey<Boolean>() { // from class: X.0Oqf
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                singleUpload = ((UploadApi) LiveClient.get().getService(UploadApi.class)).upload(strOptString2, multipartTypedOutput);
                Intrinsics.checkNotNull(singleUpload);
            } else {
                singleUpload = ((UploadApi) LiveClient.get().getService(UploadApi.class)).upload(multipartTypedOutput);
                Intrinsics.checkNotNull(singleUpload);
            }
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((C1630920sQx) singleUpload.compose(new C945080aal()).as(new C1457350nv0())).LIZ(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(172), 20)).subscribe(new SingleObserver<C941030aUE<UploadResult>>() { // from class: X.0nux
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.a = d;
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.LJIIIIZZ(new C1457340nuz());
                    ALogger.e("UploadScreenMethod", "upload error", e);
                    ProgressDialog progressDialog4 = this.a.c;
                    if (progressDialog4 != null) {
                        progressDialog4.dismiss();
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C941030aUE<UploadResult> c941030aUE) {
                    String strLIZ;
                    C941030aUE<UploadResult> response = c941030aUE;
                    Intrinsics.checkNotNullParameter(response, "response");
                    UploadScreenMethod uploadScreenMethod = this.a;
                    UploadResult uploadResult = response.data;
                    String strLIZ2 = null;
                    if (uploadResult != null) {
                        strLIZ = uploadResult.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    String filepath = filePath;
                    uploadScreenMethod.getClass();
                    Intrinsics.checkNotNullParameter(filepath, "filepath");
                    C1457340nuz c1457340nuz2 = new C1457340nuz();
                    if (strLIZ != null && strLIZ.length() != 0) {
                        c1457340nuz2.LIZIZ(strLIZ);
                        c1457340nuz2.LIZ(filepath);
                        uploadScreenMethod.finishWithResult(new C1457330nuy(1, 0, "成功", c1457340nuz2));
                    } else {
                        uploadScreenMethod.LJIIIIZZ(c1457340nuz2);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("upload success,uri is ");
                    UploadResult uploadResult2 = response.data;
                    if (uploadResult2 != null) {
                        strLIZ2 = uploadResult2.LIZ();
                    }
                    sb.append(strLIZ2);
                    ALogger.i("UploadScreenMethod", StringBuilderCache.release(sb));
                    ProgressDialog progressDialog4 = this.a.c;
                    if (progressDialog4 != null) {
                        progressDialog4.dismiss();
                    }
                }
            });
            return;
        }
        try {
            C1457290nuu.LIZIZ.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context.getContext()).getCanonicalPath());
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.upl34", "inv1", "java/io/IOException", ProfileManager.VERSION);
            ALogger.e("UploadScreenMethod", e);
        }
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1457360nv1 c1457360nv1LIZ = C1457370nv2.LIZ(context2, filePath);
        if (c1457360nv1LIZ.LIZ) {
            C1457340nuz c1457340nuz2 = new C1457340nuz();
            Object value = this.b.getValue();
            String str = c1457360nv1LIZ.LIZIZ;
            value.getClass();
            c1457340nuz2.LIZ(C1457290nuu.LIZ(str));
            finishWithResult(new C1457330nuy(1, 0, "成功", c1457340nuz2));
            ALogger.i("UploadScreenMethod", "show finish success");
            return;
        }
        LJIIIIZZ(c1457340nuz);
    }
}
