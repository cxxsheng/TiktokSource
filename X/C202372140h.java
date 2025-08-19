package X;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202372140h {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public C202372140h(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = str;
        this.LIZJ = C202371140g.LIZ();
        this.LIZLLL = SystemClock.uptimeMillis();
    }
}
