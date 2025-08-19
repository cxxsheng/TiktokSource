package X;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0XVA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XVA extends C0XZ1 {
    public DuxTextView e;

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.TITLE;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        return LJIILJJIL();
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        DuxTextView duxTextView = new DuxTextView(fragmentActivityLIZJ, null, 0);
        TextViewCompat.setTextAppearance(duxTextView, R.style.font_size_34);
        duxTextView.setMaxLines(1);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.TextPrimary));
        duxTextView.setTypeface(Typeface.DEFAULT_BOLD);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setGravity(17);
        this.e = duxTextView;
        ViewCompat.setAccessibilityDelegate(duxTextView, new AccessibilityDelegateCompat() { // from class: X.0rTv
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClickable(false);
                info.setFocusable(false);
                info.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            }
        });
        DuxTextView duxTextView2 = this.e;
        if (duxTextView2 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            duxTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
        }
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        ViewGroup.LayoutParams layoutParams;
        DuxTextView duxTextView = this.e;
        if (duxTextView != null && (layoutParams = duxTextView.getLayoutParams()) != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ProfileLargeFontModeUtil.LIZ.getClass();
            layoutParams.width = RangesKt___RangesKt.coerceAtMost(ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) - ((((iRoundToInt + ProfileLargeFontModeUtil.LJIJJLI(32)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + ProfileLargeFontModeUtil.LJIJJLI(32)) * 2), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DuxTextView duxTextView2 = this.e;
            if (duxTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams);
            }
        }
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        if (C0XVB.LIZ[event.ordinal()] == 1 && user != null && (duxTextView = this.e) != null) {
            duxTextView.setText(UserNameUtils.LIZIZ(user, ""));
        }
    }
}
