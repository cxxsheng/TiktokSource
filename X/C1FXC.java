package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.bubble.FixBubbleLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FXC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FXC implements C1FX8 {
    public final C1FXA a;
    public FixBubbleLayout b;

    @Override // X.C1FX8
    public final FixBubbleLayout LIZJ() {
        return this.b;
    }

    public C1FXC(C1FXG popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.a = popupWindow;
    }

    public final void LIZ(View view) {
        FixBubbleLayout fixBubbleLayout = new FixBubbleLayout(this.a.getActivity());
        this.b = fixBubbleLayout;
        Intrinsics.checkNotNull(fixBubbleLayout);
        fixBubbleLayout.setBackgroundColor(0);
        FixBubbleLayout fixBubbleLayout2 = this.b;
        Intrinsics.checkNotNull(fixBubbleLayout2);
        fixBubbleLayout2.addView(view);
        FixBubbleLayout fixBubbleLayout3 = this.b;
        Intrinsics.checkNotNull(fixBubbleLayout3);
        fixBubbleLayout3.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        FixBubbleLayout fixBubbleLayout4 = this.b;
        Intrinsics.checkNotNull(fixBubbleLayout4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fixBubbleLayout4, marginLayoutParams);
        FixBubbleLayout fixBubbleLayout5 = this.b;
        Intrinsics.checkNotNull(fixBubbleLayout5);
        fixBubbleLayout5.setVisibility(8);
        if (this.a.LIZ().getBgColor() != 0) {
            FixBubbleLayout fixBubbleLayout6 = this.b;
            Intrinsics.checkNotNull(fixBubbleLayout6);
            fixBubbleLayout6.setBgColor(this.a.LIZ().getBgColor());
        }
        FixBubbleLayout fixBubbleLayout7 = this.b;
        Intrinsics.checkNotNull(fixBubbleLayout7);
        fixBubbleLayout7.setNeedPath(this.a.LIZ().LJ());
        FixBubbleLayout fixBubbleLayout8 = this.b;
        Intrinsics.checkNotNull(fixBubbleLayout8);
        fixBubbleLayout8.setNeedPressFade(this.a.LIZ().LIZLLL());
        this.a.setContentView(this.b);
    }
}
