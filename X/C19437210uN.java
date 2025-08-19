package X;

import android.util.TypedValue;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10uN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19437210uN {
    public final String LIZ;
    public final LifecycleOwner LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final int LJ = 1;
    public int LJFF;

    public C19437210uN(LifecycleOwner lifecycleOwner, String str) {
        this.LIZ = str;
        this.LIZIZ = lifecycleOwner;
        float f = 19;
        this.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
