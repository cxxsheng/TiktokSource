package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799570VIa extends C0V73 {
    public static final /* synthetic */ int LJFF = 0;
    public final int LIZIZ;
    public final String LIZJ;
    public final Scene LIZLLL;
    public boolean LJ;

    /* JADX WARN: Removed duplicated region for block: B:85:0x0159  */
    @Override // X.C0V73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C799570VIa.LIZ():boolean");
    }

    public final void LJFF(boolean z) {
        FragmentActivity activity = this.LIZ.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity");
        DYBindMobileActivity dYBindMobileActivity = (DYBindMobileActivity) activity;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("enter_from", this.LIZ.getEnterFrom());
        if (this.LIZ instanceof OneKeyBindFragment) {
            c793650Uy0.LIZLLL("bind_type", "oneclick_bind");
        } else {
            c793650Uy0.LIZLLL("bind_type", "sms_bind");
        }
        c793650Uy0.LIZLLL("platform", C0VHK.LIZ(C0VIQ.LIZIZ(this.LIZ.getEnterFrom())));
        c793650Uy0.LIZ(1057, "error_code");
        c793650Uy0.LIZLLL("fail_info", "");
        c793650Uy0.LIZLLL("is_trust", "0");
        if (!z) {
            c793650Uy0.LIZLLL("click_button", this.LIZ.getString(R.string.__res_0x7f11196e));
        } else {
            c793650Uy0.LIZLLL("click_button", this.LIZ.getString(R.string.__res_0x7f111d15));
        }
        c793650Uy0.LIZLLL("platform", "");
        c793650Uy0.LIZLLL("oauth_client_key", dYBindMobileActivity.t4().getString("_bytedance_params_client_key"));
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_conflict_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.errorhandler.ToastOrDialogErrorHandler", "com.ss.android.ugc.aweme.account.business.network.errorhandler.ToastOrDialogErrorHandler", "clickDialogMob", "(Z)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C799570VIa(BaseAccountFlowFragment fragment, int i, String str, Scene scene) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = scene;
    }
}
