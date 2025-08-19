package com.bytedance.android.anniex.base.depend;

import android.content.Context;
import androidx.core.view.ViewCompat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class ApplicationDepend {
    public String LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 28));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 27));

    public Context LIZ() {
        return null;
    }

    public int LIZJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return 1;
    }

    public int LIZLLL() {
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public int LJ() {
        return -1;
    }

    public String LJFF() {
        return "NOT_IMPLEMENT";
    }

    public boolean LJI() {
        return false;
    }

    public void LJII() {
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public boolean LJIIIZ() {
        return false;
    }

    public final int LIZIZ() {
        return ((Number) this.LIZIZ.getValue()).intValue();
    }
}
