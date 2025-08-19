package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.saas.impl.SendSmsCodeApiCallErrorHandlerProxy$showDialog$1;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0V2I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V2I extends AbsApiCall<CommonRequestResponse> implements C0V2S {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbsApiCall<CommonRequestResponse> c;
    public final C794160Uyp d;
    public final Map<String, String> e;
    public final DIContainer f;
    public final ICommonRequestApi g;
    public final C0V2P h;

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0V2I.class, "hostEnvDependCollection", "getHostEnvDependCollection()Lcom/ss/android/ugc/aweme/account/saas/depend/IHostDependCollection;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    public final void onResponse(BaseApiResponse baseApiResponse) throws UnsupportedEncodingException {
        C0VP9 c0vp9;
        InterfaceC794120Uyl interfaceC794120UylLJIILL;
        boolean z;
        final CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
        if (commonRequestResponse != null) {
            if (commonRequestResponse.success) {
                this.c.onResponse(commonRequestResponse);
                return;
            }
            String str = null;
            if (commonRequestResponse != null && Integer.valueOf(commonRequestResponse.error) != null && (c0vp9 = (C0VP9) this.h.getValue(this, i[0])) != null && (interfaceC794120UylLJIILL = c0vp9.LJIILL()) != null && interfaceC794120UylLJIILL.LIZ(commonRequestResponse.error)) {
                C0V2F c0v2f = commonRequestResponse.mErrorCodeTask;
                if (c0v2f != null) {
                    str = c0v2f.LIZJ;
                }
                if (Intrinsics.areEqual(str, "voice_dialog") && this.d.LIZ.length() > 0) {
                    ICommonRequestApi iCommonRequestApi = this.g;
                    if (iCommonRequestApi == null) {
                        return;
                    }
                    Map<String, String> map = this.e;
                    C794160Uyp c794160Uyp = this.d;
                    Intrinsics.checkNotNullParameter(c794160Uyp, "<this>");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (c794160Uyp.LIZ.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        String strEncryptWithXor = StringUtils.encryptWithXor(c794160Uyp.LIZ);
                        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
                        linkedHashMap.put("mobile", strEncryptWithXor);
                    }
                    String strEncryptWithXor2 = StringUtils.encryptWithXor(String.valueOf(c794160Uyp.LIZJ));
                    Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
                    linkedHashMap.put("type", strEncryptWithXor2);
                    String strEncryptWithXor3 = StringUtils.encryptWithXor(String.valueOf(c794160Uyp.LIZLLL));
                    Intrinsics.checkNotNullExpressionValue(strEncryptWithXor3, "encryptWithXor(...)");
                    linkedHashMap.put("unbind_exist", strEncryptWithXor3);
                    linkedHashMap.put("mix_mode", ProfileManager.VERSION);
                    String str2 = c794160Uyp.LJIIIZ;
                    if (str2 != null && str2.length() != 0) {
                        String strEncryptWithXor4 = StringUtils.encryptWithXor(c794160Uyp.LJIIIZ);
                        Intrinsics.checkNotNullExpressionValue(strEncryptWithXor4, "encryptWithXor(...)");
                        linkedHashMap.put("old_mobile", strEncryptWithXor4);
                    }
                    String str3 = c794160Uyp.LIZIZ;
                    if (str3 != null) {
                        linkedHashMap.put("captcha", str3);
                    }
                    iCommonRequestApi.LIZ("/passport/mobile/send_voice_code/", map, linkedHashMap, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V2K
                        @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                        public final void onResponse(BaseApiResponse baseApiResponse2) {
                            if (baseApiResponse2 != null) {
                                List<Integer> list = baseApiResponse2.rawErrorCodeList;
                                if (list != null) {
                                    list.add(Integer.valueOf(commonRequestResponse.error));
                                }
                                if (baseApiResponse2.success) {
                                    C0V2I c0v2i = this;
                                    c0v2i.getClass();
                                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new SendSmsCodeApiCallErrorHandlerProxy$showDialog$1(c0v2i, null), 2, null);
                                }
                            }
                            this.c.onResponse(baseApiResponse2);
                        }
                    });
                    return;
                }
            }
        }
        this.c.onResponse(commonRequestResponse);
    }

    public C0V2I(C0V2J origin, C794160Uyp params, Map map, DIContainer dIContainer) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = origin;
        this.d = params;
        this.e = map;
        this.f = dIContainer;
        this.g = BDAccountDelegate.getCommonRequestProxy();
        this.h = new C0V2P(this);
    }
}
