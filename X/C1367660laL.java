package X;

import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterSeparateApplicationBtnFunction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0laL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367660laL {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final CharSequence LIZLLL;
    public final InfiniFilterSeparateApplicationBtnFunction LJ;
    public final boolean LJFF;

    public C1367660laL() {
        this(63);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1367660laL(int i) {
        String str;
        if ((i & 8) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(false, 0, 0, str, (i & 16) != 0 ? InfiniFilterSeparateApplicationBtnFunction.TO_SEPARATE_APPLICATION_PAGE : null, false);
    }

    public C1367660laL(boolean z, int i, int i2, CharSequence btnText, InfiniFilterSeparateApplicationBtnFunction function, boolean z2) {
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = btnText;
        this.LJ = function;
        this.LJFF = z2;
    }
}
