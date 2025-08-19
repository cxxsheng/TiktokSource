package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SYW, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SYW implements InterfaceC726950SWs {
    public final C0SYV a;
    public FixBubbleLayout b;
    public View c;

    @Override // X.InterfaceC726950SWs
    public final FixBubbleLayout LIZJ() {
        return this.b;
    }

    public C0SYW(AbstractC735750Smo popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.a = popupWindow;
    }

    public final void LIZ(View view) {
        FixBubbleLayout fixBubbleLayout = new FixBubbleLayout(this.a.getActivity());
        this.b = fixBubbleLayout;
        Intrinsics.checkNotNull(fixBubbleLayout);
        fixBubbleLayout.setBackgroundColor(0);
        this.c = view;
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
