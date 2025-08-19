package X;

import com.bytedance.bdp.app.miniapp.business.security.Policy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Objects;

/* renamed from: X.0Ida, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475230Ida {
    public final HashSet<String> LIZ;
    public final EnumMap<Policy.ImgTask, Double> LIZIZ;

    public C475230Ida() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C475230Ida) {
            return CheckNpe.checkEqual(((C475230Ida) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Policy$ImageCheckConfig:%s,%s", LIZ());
    }

    public C475230Ida(Object obj) {
        HashSet<String> hashSet = new HashSet<>();
        EnumMap<Policy.ImgTask, Double> enumMap = new EnumMap<>(Policy.ImgTask.class);
        this.LIZ = hashSet;
        this.LIZIZ = enumMap;
    }
}
