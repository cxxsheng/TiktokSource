package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QTQ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QTQ {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public final long LJ;

    public C0QTQ(long j, String dateStr, String descContent, String countStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(descContent, "descContent");
        Intrinsics.checkNotNullParameter(countStr, "countStr");
        this.LIZ = dateStr;
        this.LIZIZ = descContent;
        this.LIZJ = countStr;
        this.LIZLLL = false;
        this.LJ = j;
    }
}
