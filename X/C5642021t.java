package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.021t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5642021t implements Sequence<C365901Nm> {
    public final List<C365901Nm> LIZ = new ArrayList();

    @Override // kotlin.sequences.Sequence
    public final Iterator<C365901Nm> iterator() {
        return ((ArrayList) this.LIZ).iterator();
    }

    public final void LIZ(final String str, final Object obj) {
        ((ArrayList) this.LIZ).add(new Object(str, obj) { // from class: X.01Nm
            public final String LIZ;
            public final Object LIZIZ;

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (!(obj2 instanceof C365901Nm)) {
                    return false;
                }
                C365901Nm c365901Nm = (C365901Nm) obj2;
                return Intrinsics.areEqual(this.LIZ, c365901Nm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c365901Nm.LIZIZ);
            }

            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                Object obj2 = this.LIZIZ;
                return iHashCode + (obj2 == null ? 0 : obj2.hashCode());
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ValueElement(name=");
                sb.append(this.LIZ);
                sb.append(", value=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = str;
                this.LIZIZ = obj;
            }
        });
    }
}
