package X;

import android.animation.AnimatorSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.shoot.gesture.NowCameraGestureLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0w8M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773150w8M {
    public static final int LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final FrameLayout LIZ;
    public final InterfaceC1770860w4f LIZIZ;
    public final float LIZJ;
    public final ImageView LIZLLL;
    public boolean LJ;
    public AnimatorSet LJFF;

    public C1773150w8M(NowCameraGestureLayout parent, InterfaceC1770860w4f interfaceC1770860w4f) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
        this.LIZIZ = interfaceC1770860w4f;
        this.LIZJ = parent.getContext().getResources().getDisplayMetrics().density;
        this.LIZLLL = new ImageView(parent.getContext());
    }
}
