package X;

import com.bytedance.android.formatapi.typer.TyperScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278741E1d {
    public final String LIZ;
    public final TyperScene LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2278741E1d) {
            return CheckNpe.checkEqual(((C2278741E1d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TyperConfig:%s,%s,%s", LIZ());
    }

    public C2278741E1d(String id, TyperScene scene) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = id;
        this.LIZIZ = scene;
        this.LIZJ = false;
    }
}
