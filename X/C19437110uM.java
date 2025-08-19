package X;

import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19437110uM {
    public final TextView LIZ;
    public final User LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public final boolean LJI = true;
    public int LJII;

    public C19437110uM(DmtGradientDrawableTextView dmtGradientDrawableTextView, User user) {
        this.LIZ = dmtGradientDrawableTextView;
        this.LIZIZ = user;
        float f = 19;
        this.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
