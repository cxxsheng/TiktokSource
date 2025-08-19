package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826190xVu {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Function1<FrameLayout, InterfaceC1826600xWZ> LIZLLL;
    public final Function5<ViewGroup, View, View, Long, Interpolator, InterfaceC1826520xWR> LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1826190xVu) {
            return CheckNpe.checkEqual(((C1826190xVu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ADVEditorEffectViewImpl$ADVEffectDependency:%s,%s,%s,%s,%s", LIZ());
    }

    public C1826190xVu(Function1 provideErrorRetryView, Function5 provideTransitionView) {
        Intrinsics.checkNotNullParameter(provideErrorRetryView, "provideErrorRetryView");
        Intrinsics.checkNotNullParameter(provideTransitionView, "provideTransitionView");
        this.LIZ = -14737633;
        this.LIZIZ = R.drawable.__res_0x7f08034c;
        this.LIZJ = R.drawable.__res_0x7f08034a;
        this.LIZLLL = provideErrorRetryView;
        this.LJ = provideTransitionView;
    }
}
