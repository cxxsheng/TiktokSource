package X;

import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.KeyboardOperationType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gGC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162970gGC {
    public final KeyboardOperationType LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1162970gGC) {
            return CheckNpe.checkEqual(((C1162970gGC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KeyboardEvent:%s,%s", LIZ());
    }

    public /* synthetic */ C1162970gGC(KeyboardOperationType keyboardOperationType) {
        this(keyboardOperationType, "jsb");
    }

    public C1162970gGC(KeyboardOperationType type, String scene) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = type;
        this.LIZIZ = scene;
    }
}
