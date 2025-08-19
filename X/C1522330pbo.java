package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522330pbo {
    public IDLXBridgeMethod.Access LIZ;
    public final Set<String> LIZIZ;
    public final Set<String> LIZJ;

    public C1522330pbo() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1522330pbo) {
            return CheckNpe.checkEqual(((C1522330pbo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionRule:%s,%s,%s", LIZ());
    }

    public C1522330pbo(IDLXBridgeMethod.Access access, int i) {
        LinkedHashSet includedMethods;
        access = (i & 1) != 0 ? IDLXBridgeMethod.Access.PUBLIC : access;
        if ((i & 2) != 0) {
            includedMethods = new LinkedHashSet();
        } else {
            includedMethods = null;
        }
        LinkedHashSet excludedMethods = (i & 4) != 0 ? new LinkedHashSet() : null;
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(includedMethods, "includedMethods");
        Intrinsics.checkNotNullParameter(excludedMethods, "excludedMethods");
        this.LIZ = access;
        this.LIZIZ = includedMethods;
        this.LIZJ = excludedMethods;
    }
}
