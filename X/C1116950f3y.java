package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116950f3y {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final Function0<String> LIZLLL;
    public final String LJ;
    public final float LJFF;
    public final float LJI;
    public final boolean LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1116950f3y(int i, int i2, long j, Function0 function0, String str, float f, int i3) {
        float f2;
        float f3 = f;
        String str2 = str;
        long j2 = j;
        Function0 function02 = function0;
        int i4 = i2;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        i4 = (i3 & 2) != 0 ? 0 : i4;
        j2 = (i3 & 4) != 0 ? 0L : j2;
        function02 = (i3 & 8) != 0 ? null : function02;
        str2 = (i3 & 16) != 0 ? "" : str2;
        if ((i3 & 32) != 0) {
            f2 = 0.45f;
        } else {
            f2 = 0.0f;
        }
        this(i5, i4, j2, function02, str2, f2, (i3 & 64) != 0 ? 0.67f : f3, false);
    }

    public C1116950f3y(int i, int i2, long j, Function0<String> function0, String subTag, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = function0;
        this.LJ = subTag;
        this.LJFF = f;
        this.LJI = f2;
        this.LJII = z;
    }
}
