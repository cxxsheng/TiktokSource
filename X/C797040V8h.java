package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797040V8h {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, BaseAccountLoginFragment baseAccountLoginFragment) {
        Bundle bundle;
        if (fragmentActivity == null) {
            return;
        }
        if (!C797210V8y.LIZIZ.LIZ()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f118b1a), null, null, 0, true, null, false, 204, null);
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(fragmentActivity)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, "请检查网络连接后重试", null, null, 0, false, null, false, 252, null);
            return;
        }
        if (baseAccountLoginFragment == null || (bundle = baseAccountLoginFragment.getArguments()) == null) {
            bundle = new Bundle();
            if (baseAccountLoginFragment == null) {
                return;
            }
        }
        bundle.putString("platform", "google");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        String strLIZJ = C0VHK.LIZJ("google");
        baseAccountLoginFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", strLIZJ), TuplesKt.to("platform", strLIZJ), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
        bundle.putBoolean("open_page_without_animation", false);
        bundle.putInt("next_page_need_to_jump", Step.THIRD_PARTY_LOGIN.getValue());
        baseAccountLoginFragment.notifyResult(bundle, 1);
    }
}
