package X;

import android.animation.AnimatorSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.services.camera.IMomentCamera;
import com.ss.android.ugc.closefriends.camera.shoot.gesture.MomentCameraGestureLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0w8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773110w8I {
    public static final int LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final FrameLayout LIZ;
    public final float LIZIZ;
    public final ImageView LIZJ;
    public boolean LIZLLL;
    public IMomentCamera LJ;
    public AnimatorSet LJFF;

    public C1773110w8I(MomentCameraGestureLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
        this.LIZIZ = parent.getContext().getResources().getDisplayMetrics().density;
        this.LIZJ = new ImageView(parent.getContext());
    }
}
