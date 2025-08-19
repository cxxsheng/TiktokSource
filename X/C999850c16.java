package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c16, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999850c16 {
    public final C0PL7 LIZ;
    public final List<String> LIZIZ;
    public final long LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C999850c16() {
        this((C0PL8) null, (List) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C999850c16)) {
            return false;
        }
        C999850c16 c999850c16 = (C999850c16) obj;
        return Intrinsics.areEqual(this.LIZ, c999850c16.LIZ) && Intrinsics.areEqual(this.LIZIZ, c999850c16.LIZIZ) && this.LIZJ == c999850c16.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[event: ");
        sb.append(this.LIZ);
        sb.append(", scene: ");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C999850c16(String eventName, String targetScene) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(targetScene, "targetScene");
        List targetScene2 = CollectionsKt__CollectionsJVMKt.listOf(targetScene);
        Intrinsics.checkNotNullParameter(targetScene2, "targetScene");
        this(new C0PL8(eventName), targetScene2, 4);
    }

    public C999850c16(C0PL7 event, List<String> targetScene, long j) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(targetScene, "targetScene");
        this.LIZ = event;
        this.LIZIZ = targetScene;
        this.LIZJ = j;
    }

    public /* synthetic */ C999850c16(C0PL8 c0pl8, List list, int i) {
        this((C0PL7) ((i & 1) != 0 ? new C0PL8("none") : c0pl8), (List<String>) ((i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list), 0L);
    }
}
