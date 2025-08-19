package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ryL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1613180ryL extends AbstractC1612870rxq {
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WithNameTab(name='");
        sb.append(this.LIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.room.navi.userinfo_p.flipper.business.TabType.WithNameTab");
        if (Intrinsics.areEqual(this.LIZ, ((C1613180ryL) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C1613180ryL(String name, String desc) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = name;
    }
}
