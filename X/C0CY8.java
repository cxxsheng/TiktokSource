package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CY8, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CY8 extends C0CY7 {

    @SerializedName("component_id")
    public String LIZIZ;

    @SerializedName("trigger_time")
    public Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CY8)) {
            return false;
        }
        C0CY8 c0cy8 = (C0CY8) obj;
        return Intrinsics.areEqual(this.LIZIZ, c0cy8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cy8.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonSnackbarConfig(componentId=");
        sb.append(this.LIZIZ);
        sb.append(", triggerTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C0CY8() {
        this(null, 0);
    }

    public C0CY8(String str, Integer num) {
        super(0);
        this.LIZIZ = str;
        this.LIZJ = num;
    }
}
