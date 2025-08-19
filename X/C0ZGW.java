package X;

import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZGW, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZGW {
    public final WeakReference<View> LIZ;
    public final WeakReference<View> LIZIZ;
    public final WeakReference<View> LIZJ;
    public final WeakReference<View> LIZLLL;
    public int LJ;
    public float LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public C0ZGW(View mLlItemContainer, View mUserLine, DmtTextView mLlUseToShoot, View mCutImageView) {
        Intrinsics.checkNotNullParameter(mLlItemContainer, "mLlItemContainer");
        Intrinsics.checkNotNullParameter(mUserLine, "mUserLine");
        Intrinsics.checkNotNullParameter(mLlUseToShoot, "mLlUseToShoot");
        Intrinsics.checkNotNullParameter(mCutImageView, "mCutImageView");
        this.LIZ = new WeakReference<>(mLlItemContainer);
        this.LIZIZ = new WeakReference<>(mUserLine);
        this.LIZJ = new WeakReference<>(mLlUseToShoot);
        this.LIZLLL = new WeakReference<>(mCutImageView);
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(887));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 994));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 993));
    }
}
