package com.bytedance.android.live.broadcast.viewmodel;

import X.C1417100ms5;
import X.C1606420rnR;
import X.C2532609pR;
import X.C951570alE;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.network.LiveClient;
import com.google.gson.annotations.SerializedName;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PreviewCompanionCertificationContext extends PreviewDataContext {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE e = C1606420rnR.LIZ(this, new C1417100ms5() { // from class: X.0ms6

        @SerializedName("is_adult")
        public boolean LJI;

        @SerializedName("use_manual_verify")
        public boolean LJII;

        @SerializedName("prompts_type")
        public int LJIIIIZZ;

        @SerializedName("cert_status")
        public int LJIIIZ;

        @SerializedName("phone")
        public String LJIIJ;

        @SerializedName("need_verify_type")
        public int LJIIJJI;

        @SerializedName("verify_status")
        public int LJIIL;
    }, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE f = C1606420rnR.LIZ(this, new C2532609pR(), AFLambdaS390S0000000_32.get$arr$(332));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewCompanionCertificationContext.class, "auditCertificationInfo", "getAuditCertificationInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewCompanionCertificationContext.class, "certificationCheck", "getCertificationCheck()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final Disposable al1() {
        Disposable disposableSubscribe = ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationCheck().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 309), 167), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 310), 167));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final Disposable bl1() {
        Disposable disposableSubscribe = ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationStatusForAll().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 311), 167), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 312), 167));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final void cl1(Throwable th) {
        if (th != null) {
            JSONObject jSONObject = new JSONObject();
            if (th instanceof ApiServerException) {
                BaseMonitor.LJIILJJIL(jSONObject, "error_code", String.valueOf(((ApiException) th).getErrorCode()));
            }
            BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.toString());
            ALogger.stacktrace(6, "NewStartLiveFragmentTag", th.getStackTrace());
        }
    }
}
