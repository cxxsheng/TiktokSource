package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485740oen {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1485740oen) {
            return CheckNpe.checkEqual(((C1485740oen) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevLoginGuideConfig:%s,%s", LIZ());
    }

    public C1485740oen(String prompt, String imageUrl) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.LIZ = prompt;
        this.LIZIZ = imageUrl;
    }
}
