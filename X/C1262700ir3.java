package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ir3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262700ir3 {
    public final int LIZ;
    public final File LIZIZ;
    public final String LIZJ;
    public final File LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1262700ir3) {
            return CheckNpe.checkEqual(((C1262700ir3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploaderInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1262700ir3(int i, File file, String str, File file2) {
        this(i, file, str, file2, "");
    }

    public C1262700ir3(int i, File file, String extraJson, File dir, String scene) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(extraJson, "extraJson");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = i;
        this.LIZIZ = file;
        this.LIZJ = extraJson;
        this.LIZLLL = dir;
        this.LJ = scene;
    }
}
