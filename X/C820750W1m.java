package X;

import Y.AConsumerS106S0100000_19;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS89S0110000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820750W1m {
    public static boolean LIZ;

    public static void LIZ(FragmentActivity fragmentActivity, boolean z) {
        String str;
        if (LIZ) {
            return;
        }
        LIZ = true;
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(fragmentActivity);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", privacySettingViewModelLIZ.d);
        pairArr[1] = TuplesKt.to("previous_page", privacySettingViewModelLIZ.e);
        if (!z) {
            str = "open";
        } else {
            str = "off";
        }
        pairArr[2] = TuplesKt.to("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("view_latest_story", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.privacy.not_friend_show.PrivacyNotFriendsSwitchDialogShower", "com.ss.android.ugc.aweme.setting.privacy.not_friend_show.PrivacyNotFriendsSwitchDialogShower", "dealSwitchAction", "(Landroidx/fragment/app/FragmentActivity;Z)V", "0");
        boolean z2 = !z;
        PrivacySettingViewModel.ll1(z2, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger request to ");
        sb.append(z2);
        ALog.i("PrivacyNotFriendsSwitchDialogShower", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(C19270310Kk.LIZIZ.LIZJ().LIZIZ(z2 ? 1 : 0, "not_mate_can_see").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS29S0010000_19(z2, 17), 207), new AConsumerS106S0100000_19((Function1) new ALambdaS89S0110000_19(C0W02.LIZ(fragmentActivity), z2, 6), 207)), "subscribe(...)");
    }
}
