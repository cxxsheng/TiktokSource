package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1371610lgi {
    public String LIZ;
    public boolean LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;

    public static boolean LIZIZ(float f) {
        return !(f == Float.MIN_VALUE);
    }

    public abstract AbstractC1371620lgj LIZ();

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public AbstractC1371610lgi() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZ = string;
        this.LIZJ = Float.MIN_VALUE;
        this.LIZLLL = Float.MIN_VALUE;
        this.LJ = Float.MIN_VALUE;
        this.LJFF = Float.MIN_VALUE;
        this.LJI = Float.MIN_VALUE;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NleBaseLayer(layerID='");
        sb.append(this.LIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AbstractC1371610lgi) && Intrinsics.areEqual(this.LIZ, ((AbstractC1371610lgi) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
