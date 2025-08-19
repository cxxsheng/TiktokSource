package X;

import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VAL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VAL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BaseAccountFlowFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        fragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", fragment.getSuggestMethod()), TuplesKt.to("is_integrated_verify_panel", "0"), TuplesKt.to("is_auto_send_sms", "0")));
        AccountMobHelper.LIZ(fragment, c793650Uy0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.QrSmsLoginMobHelper", "com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.QrSmsLoginMobHelper", "mobQrSmsLoginNotify", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;)V", "0");
    }
}
