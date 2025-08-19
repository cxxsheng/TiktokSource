package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583100MnB {
    public final Context LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C583100MnB) && Intrinsics.areEqual(this.LIZ, ((C583100MnB) obj).LIZ);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        if (context == null) {
            return 0;
        }
        return context.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallNetApplierStorageParams(context=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C583100MnB(Context context) {
        this.LIZ = context;
    }
}
