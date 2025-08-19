package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0V2J, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V2J extends AbsApiCall<CommonRequestResponse> implements C0V2S {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final DIContainer c;
    public final AbsApiCall<CommonRequestResponse> d;
    public final C0V2O e;

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.c;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0V2J.class, "hostDependCollection", "getHostDependCollection()Lcom/ss/android/ugc/aweme/account/saas/depend/IHostDependCollection;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    public final void onResponse(BaseApiResponse baseApiResponse) {
        C0VP9 c0vp9;
        InterfaceC794120Uyl interfaceC794120UylLJIILL;
        if (baseApiResponse != null) {
            if (baseApiResponse.success) {
                this.d.onResponse(baseApiResponse);
                return;
            }
            if (baseApiResponse != null) {
                if (baseApiResponse.mErrorCodeTask != null) {
                    this.d.onResponse(baseApiResponse);
                    return;
                }
                if (baseApiResponse != null && Integer.valueOf(baseApiResponse.error) != null && (c0vp9 = (C0VP9) this.e.getValue(this, f[0])) != null && (interfaceC794120UylLJIILL = c0vp9.LJIILL()) != null && interfaceC794120UylLJIILL.LIZ(baseApiResponse.error)) {
                    int i = baseApiResponse.error;
                    if (i != 2129) {
                        if (i == 4029) {
                            C0V2F c0v2f = new C0V2F(4029);
                            c0v2f.LIZJ = "check_phone_state";
                            c0v2f.LIZLLL = baseApiResponse.errorMsg;
                            baseApiResponse.mErrorCodeTask = c0v2f;
                        }
                    } else {
                        C0V2F c0v2f2 = new C0V2F(2129);
                        c0v2f2.LIZJ = "forbid_creating_sub_accounts";
                        c0v2f2.LIZLLL = baseApiResponse.errorMsg;
                        baseApiResponse.mErrorCodeTask = c0v2f2;
                    }
                    this.d.onResponse(baseApiResponse);
                    return;
                }
            }
        }
        this.d.onResponse(baseApiResponse);
    }

    public C0V2J(DIContainer dIContainer, AbsApiCall<CommonRequestResponse> origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.c = dIContainer;
        this.d = origin;
        this.e = new C0V2O(this);
    }
}
