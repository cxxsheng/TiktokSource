package X;

import android.content.Context;
import android.content.ContextWrapper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369010lcW {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Function1<? super Context, ? extends ContextWrapper> LJ;

    public C1369010lcW(int i, int i2) {
        boolean z;
        int i3;
        AFLambdaS387S0000000_29 themeWrapperProvider;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        i = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            i3 = 28;
        } else {
            i3 = 0;
        }
        int i4 = (i2 & 8) != 0 ? 28 : 0;
        if ((i2 & 16) != 0) {
            themeWrapperProvider = AFLambdaS387S0000000_29.get$arr$(92);
        } else {
            themeWrapperProvider = null;
        }
        Intrinsics.checkNotNullParameter(themeWrapperProvider, "themeWrapperProvider");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = themeWrapperProvider;
    }
}
