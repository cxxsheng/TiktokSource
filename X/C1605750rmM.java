package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605750rmM {
    public final List<C1605760rmN> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1605750rmM) && Intrinsics.areEqual(this.LIZ, ((C1605750rmM) obj).LIZ);
    }

    public final int hashCode() {
        List<C1605760rmN> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mp4ProbeInfo(layers=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1605750rmM(List<C1605760rmN> list) {
        this.LIZ = list;
    }

    public final C1605760rmN LIZ(String layerName) {
        Intrinsics.checkNotNullParameter(layerName, "layerName");
        List<C1605760rmN> list = this.LIZ;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C1605760rmN) next).LIZ(), layerName)) {
                obj = next;
                break;
            }
        }
        return (C1605760rmN) obj;
    }
}
