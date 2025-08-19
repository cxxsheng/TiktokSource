package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F70, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F70 {
    public final C389010F6y LIZ;
    public final C0F72 LIZIZ;
    public final boolean LIZJ;
    public final Map<Object, AbstractC389240F7v<? extends C0FK7>> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0F70() {
        this(null, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F70)) {
            return false;
        }
        C0F70 c0f70 = (C0F70) obj;
        return Intrinsics.areEqual(this.LIZ, c0f70.LIZ) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZIZ, c0f70.LIZIZ) && this.LIZJ == c0f70.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0f70.LIZLLL);
    }

    public final int hashCode() {
        C389010F6y c389010F6y = this.LIZ;
        int iHashCode = (c389010F6y == null ? 0 : c389010F6y.hashCode()) * 31 * 31 * 31;
        C0F72 c0f72 = this.LIZIZ;
        return ((((iHashCode + (c0f72 != null ? c0f72.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransitionData(fade=");
        sb.append(this.LIZ);
        sb.append(", slide=");
        sb.append((Object) null);
        sb.append(", changeSize=");
        sb.append((Object) null);
        sb.append(", scale=");
        sb.append(this.LIZIZ);
        sb.append(", hold=");
        sb.append(this.LIZJ);
        sb.append(", effectsMap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0F70(C389010F6y c389010F6y, C0F72 c0f72, boolean z, Map map) {
        this.LIZ = c389010F6y;
        this.LIZIZ = c0f72;
        this.LIZJ = z;
        this.LIZLLL = map;
    }

    public /* synthetic */ C0F70(C389010F6y c389010F6y, C0F72 c0f72, boolean z, Map map, int i) {
        this((i & 1) != 0 ? null : c389010F6y, (i & 8) != 0 ? null : c0f72, (i & 16) != 0 ? false : z, (i & 32) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }
}
