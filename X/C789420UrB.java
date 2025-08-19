package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789420UrB {

    @SerializedName("click_type")
    public final Integer LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C789420UrB)) {
            return false;
        }
        C789420UrB c789420UrB = (C789420UrB) obj;
        return Intrinsics.areEqual(this.LIZ, c789420UrB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c789420UrB.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickAction(clickType=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C789420UrB() {
        this(null, null);
    }

    public C789420UrB(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
