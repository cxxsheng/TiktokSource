package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0271, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0271 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("white_list")
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0271)) {
            return false;
        }
        AnonymousClass0271 anonymousClass0271 = (AnonymousClass0271) obj;
        return this.LIZ == anonymousClass0271.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0271.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Object obj = this.LIZIZ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HpDisableTopTabSingleClickList(enable=");
        sb.append(this.LIZ);
        sb.append(", whiteList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0271() {
        this(false, null);
    }

    public AnonymousClass0271(boolean z, Object obj) {
        this.LIZ = z;
        this.LIZIZ = obj;
    }
}
