package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1I6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381951I6c implements InterfaceC19364210ib {
    public static final int LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 29, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final Context LIZ;
    public final InterfaceC19352610gj LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final int LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;

    @Override // X.InterfaceC19364210ib
    public final int LIZ() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    public final int LIZIZ() {
        return ((Number) this.LJIILL.getValue()).intValue();
    }

    public final int LIZJ() {
        return ((Number) this.LJIILLIIL.getValue()).intValue();
    }

    public final int LIZLLL() {
        return ((Number) this.LJII.getValue()).intValue();
    }

    public final int LJ() {
        return ((Number) this.LJIIJ.getValue()).intValue();
    }

    public final int LJFF() {
        return ((Number) this.LJIILJJIL.getValue()).intValue();
    }

    public final int LJI() {
        return ((Number) this.LJIILIIL.getValue()).intValue();
    }

    public final int LJII() {
        return ((Number) this.LJI.getValue()).intValue();
    }

    @Override // X.InterfaceC19364210ib
    public final int getCardHeight() {
        return ((Number) this.LJ.getValue()).intValue();
    }

    @Override // X.InterfaceC19364210ib
    public final int getCardWidth() {
        return ((Number) this.LIZLLL.getValue()).intValue();
    }

    public final boolean LJIIIIZZ() {
        if (LJ() < LIZLLL() * 0.7d) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ(String str) {
        RelationLog.i("NewFriendSingleUserCardViewUI", str);
    }

    public C2381951I6c(Context context, InterfaceC19352610gj helper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ = context;
        this.LIZIZ = helper;
        this.LIZJ = false;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 120));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 118));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 119));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 125));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 117));
        this.LJIIIIZZ = UIUtils.getScreenWidth(context);
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 122));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 140));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 142));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 141));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 124));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 123));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 115));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, 116));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS883S0100000_52(this, BuildConfig.VERSION_CODE));
    }
}
