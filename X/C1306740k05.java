package X;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k05, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306740k05 {
    public static final void LIZ(SupportSeekBarFrameLayout rootView, TeenCustomizedUISeekBar seekBar) {
        int iDp2px;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Rect rect = new Rect();
        FragmentActivity fragmentActivityLJIIJ = UiExtKt.LJIIJ(rootView.getContext());
        if (fragmentActivityLJIIJ == null) {
            return;
        }
        C1304740jwr c1304740jwrLIZ = C1300320jpj.LIZ(fragmentActivityLJIIJ);
        View view = c1304740jwrLIZ.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
        }
        int i = rect.bottom;
        int i2 = C1306730k04.LIZ[c1304740jwrLIZ.d.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                iDp2px = UnitUtils.dp2px(0);
            } else {
                iDp2px = UnitUtils.dp2px(16);
            }
        } else {
            iDp2px = UnitUtils.dp2px(30);
        }
        rect.top = i - UnitUtils.dp2px(30);
        rect.bottom = i + iDp2px;
        rootView.setDelegate(new C835560WjP(rect, seekBar));
    }
}
