package X;

import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764390Tru {
    public final int LIZ;
    public final InfiniPackMode LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C764390Tru) {
            return CheckNpe.checkEqual(((C764390Tru) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniWindowsPreviewApi$ProgressUpdateData:%s,%s,%s,%s,%s", LIZ());
    }

    public C764390Tru(int i, InfiniPackMode packMode, float f, float f2, String scene) {
        Intrinsics.checkNotNullParameter(packMode, "packMode");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = i;
        this.LIZIZ = packMode;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = scene;
    }
}
