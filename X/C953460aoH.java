package X;

import com.bytedance.android.live.profile.model.CompareOperation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953460aoH<TYPE, BEAN> {
    public final TYPE LIZ;
    public final BEAN LIZIZ;
    public final CompareOperation LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953460aoH)) {
            return false;
        }
        C953460aoH c953460aoH = (C953460aoH) obj;
        return Intrinsics.areEqual(this.LIZ, c953460aoH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c953460aoH.LIZIZ) && this.LIZJ == c953460aoH.LIZJ;
    }

    public final int hashCode() {
        TYPE type = this.LIZ;
        int iHashCode = (type == null ? 0 : type.hashCode()) * 31;
        BEAN bean = this.LIZIZ;
        return ((iHashCode + (bean != null ? bean.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompareItemInfo(type=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", operation=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C953460aoH(TYPE type, BEAN bean, CompareOperation operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.LIZ = type;
        this.LIZIZ = bean;
        this.LIZJ = operation;
    }
}
