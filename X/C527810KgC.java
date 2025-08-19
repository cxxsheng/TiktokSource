package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527810KgC {
    public final boolean LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;

    public C527810KgC(boolean z, List<String> equalsWords, List<String> containsWords) {
        Intrinsics.checkNotNullParameter(equalsWords, "equalsWords");
        Intrinsics.checkNotNullParameter(containsWords, "containsWords");
        this.LIZ = z;
        this.LIZIZ = equalsWords;
        this.LIZJ = containsWords;
    }
}
