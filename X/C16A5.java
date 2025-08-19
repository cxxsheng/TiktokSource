package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16A5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16A5 implements AnonymousClass1688 {
    public static final C16A5 LJFF;
    public final C16AJ LIZ;
    public final C16A4 LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final C16AW LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16A5) {
            return CheckNpe.checkEqual(((C16A5) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GoodsViewState:%s,%s,%s,%s,%s", LIZIZ());
    }

    static {
        C16AJ c16ajLIZ = C16AJ.LIZ(C16AJ.LJI, null, 63);
        C16A4 c16a4 = C16A4.LJFF;
        LJFF = new C16A5(c16ajLIZ, C16AH.LIZ(), "", false);
    }

    public static C16A5 LIZ(C16A5 c16a5) {
        C16AJ base = c16a5.LIZ;
        C16A4 videoState = c16a5.LIZIZ;
        String suffix = c16a5.LIZJ;
        boolean z = c16a5.LIZLLL;
        C16AW style = c16a5.LJ;
        c16a5.getClass();
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(style, "style");
        return new C16A5(base, videoState, suffix, z, style);
    }

    public /* synthetic */ C16A5(C16AJ c16aj, C16A4 c16a4, String str, boolean z) {
        this(c16aj, c16a4, str, z, new C16AW() { // from class: X.16Ac
        });
    }

    public C16A5(C16AJ base, C16A4 videoState, String suffix, boolean z, C16AW style) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = base;
        this.LIZIZ = videoState;
        this.LIZJ = suffix;
        this.LIZLLL = z;
        this.LJ = style;
    }
}
