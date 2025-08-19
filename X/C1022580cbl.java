package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022580cbl {

    @SerializedName("homepage_notification")
    public final C1022550cbi LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1022580cbl) && Intrinsics.areEqual(this.LIZ, ((C1022580cbl) obj).LIZ);
    }

    public final int hashCode() {
        C1022550cbi c1022550cbi = this.LIZ;
        if (c1022550cbi == null) {
            return 0;
        }
        return c1022550cbi.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ABConfig(messageTab=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1022550cbi LIZ() {
        return this.LIZ;
    }

    public C1022580cbl(C1022550cbi c1022550cbi) {
        this.LIZ = c1022550cbi;
    }
}
