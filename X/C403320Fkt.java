package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403320Fkt {

    @SerializedName("activity_main_switch")
    public boolean LIZ;

    @SerializedName("activity_id")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C403320Fkt)) {
            return false;
        }
        C403320Fkt c403320Fkt = (C403320Fkt) obj;
        return this.LIZ == c403320Fkt.LIZ && Intrinsics.areEqual(this.LIZIZ, c403320Fkt.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LearningActivityConfigs(activityMainSwitch=");
        sb.append(this.LIZ);
        sb.append(", activityId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C403320Fkt() {
        this(false, "");
    }

    public C403320Fkt(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
