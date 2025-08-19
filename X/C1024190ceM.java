package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0ceM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024190ceM {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Function0<Integer> LIZLLL;

    public final int LIZ(Object thisRef, KProperty<?> property) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Function0<Integer> function0 = this.LIZLLL;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = 0;
        }
        return C435101fu.LIZ(this.LIZIZ, this.LIZJ).getInt(this.LIZ, iIntValue);
    }

    public final void LIZIZ(Object thisRef, KProperty<?> property, int i) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        C435101fu.LIZ(this.LIZIZ, this.LIZJ).storeInt(this.LIZ, i);
    }

    public C1024190ceM(int i, String key, String repoName, boolean z) {
        repoName = (i & 2) != 0 ? "" : repoName;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = key;
        this.LIZIZ = repoName;
        this.LIZJ = z;
        this.LIZLLL = null;
    }
}
