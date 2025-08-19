package X;

import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCY {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final List<NPDynamicSlotInfo> LIZLLL;

    public C0UCY() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UCY) {
            return CheckNpe.checkEqual(((C0UCY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateSlotInfo:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0UCY(int i) {
        this("", false, false, CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0UCY(String id, boolean z, boolean z2, List<? extends NPDynamicSlotInfo> slotInfo) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(slotInfo, "slotInfo");
        this.LIZ = id;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = slotInfo;
    }
}
