package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import com.bytedance.ies.bullet.core.device.UIUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0oAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467250oAy {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public View LJ;
    public boolean LJFF;
    public Pair<? extends LittleWindowPos, Integer> LJI;
    public int LJII;

    public final void LIZ() {
        View view = this.LJ;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i = this.LIZIZ;
        layoutParams2.leftMargin = i;
        layoutParams2.rightMargin = i;
        if (this.LJFF) {
            layoutParams2.topMargin = i;
            layoutParams2.bottomMargin = i;
        } else {
            layoutParams2.bottomMargin = this.LJII + this.LIZLLL + this.LIZ;
            if (this.LJI.getFirst() == LittleWindowPos.TOP) {
                layoutParams2.topMargin = Math.max(this.LIZJ, this.LJI.getSecond().intValue()) + this.LIZ;
            } else {
                layoutParams2.topMargin = this.LIZJ + this.LIZ;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
    }

    public C1467250oAy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UIUtils uIUtils = UIUtils.INSTANCE;
        this.LIZ = MathKt__MathJVMKt.roundToInt(uIUtils.dip2Px(context, 8.0f));
        this.LIZIZ = MathKt__MathJVMKt.roundToInt(uIUtils.dip2Px(context, 12.0f));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(uIUtils.dip2Px(context, 22.0f));
        this.LIZJ = MathKt__MathJVMKt.roundToInt(uIUtils.dip2Px(context, 124.0f));
        this.LIZLLL = iRoundToInt;
        this.LJI = TuplesKt.to(LittleWindowPos.TOP, 0);
    }
}
