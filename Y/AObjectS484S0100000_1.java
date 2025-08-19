package Y;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AObjectS484S0100000_1 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$5(AObjectS484S0100000_1 aObjectS484S0100000_1) {
        ((Disposable) aObjectS484S0100000_1.l0).dispose();
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS484S0100000_1 aObjectS484S0100000_1) {
        return Boolean.valueOf(TextUtils.equals(((FeedParam) aObjectS484S0100000_1.l0).getEventType(), "homepage_video_hotsoon"));
    }

    public static final Object invoke$0(AObjectS484S0100000_1 aObjectS484S0100000_1) {
        try {
            if (TextUtils.equals(((FeedParam) aObjectS484S0100000_1.l0).getUid(), String.valueOf(AccountProxyService.userService().getCurUserId()))) {
                return "personal_homepage";
            }
            return "other_homepage";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det", "lam7sflpenvie13", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "other_homepage";
        }
    }

    public static final Object invoke$1(AObjectS484S0100000_1 aObjectS484S0100000_1) {
        ((View) aObjectS484S0100000_1.l0).animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        return 0;
    }

    public static final Object invoke$2(AObjectS484S0100000_1 aObjectS484S0100000_1) {
        ((View) aObjectS484S0100000_1.l0).animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        return 0;
    }

    public static final Object invoke$3(AObjectS484S0100000_1 aObjectS484S0100000_1) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
        View view = (View) aObjectS484S0100000_1.l0;
        Intrinsics.checkNotNullParameter(view, "view");
        float f = (-UnitUtils.dp2px(1000.0d)) * 0.001f;
        int iDp2px = UnitUtils.dp2px(36.0d);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.width = iDp2px;
                marginLayoutParams.height = iDp2px;
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        view.setPadding(-UnitUtils.dp2px(6.0d), -UnitUtils.dp2px(25.0d), -UnitUtils.dp2px(0.0d), 0);
        view.setTranslationY((-3) * f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3z6_res_0x7f0ac27b);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTranslationY(2.8f * f);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setTranslationX((-0.5f) * f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setTranslationY(3 * f);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setScaleX(0.65f);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setScaleY(0.65f);
                }
            }
        }
        return null;
    }

    public AObjectS484S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
