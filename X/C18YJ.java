package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18YJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18YJ {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18YJ) {
            return CheckNpe.checkEqual(((C18YJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdModuleInfo$TitleInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C18YJ(String text, String textColor, int i, boolean z, float f, float f2, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        this.LIZ = text;
        this.LIZIZ = textColor;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = i2;
    }
}
