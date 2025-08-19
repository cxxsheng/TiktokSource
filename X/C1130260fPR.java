package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fPR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130260fPR {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("task_type")
    public final String LIZIZ;

    @SerializedName("feed_redirect")
    public final C1130270fPS LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1130260fPR)) {
            return false;
        }
        C1130260fPR c1130260fPR = (C1130260fPR) obj;
        return Intrinsics.areEqual(this.LIZ, c1130260fPR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1130260fPR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1130260fPR.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1130270fPS c1130270fPS = this.LIZJ;
        return iHashCode2 + (c1130270fPS != null ? c1130270fPS.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskExtendAreaInfo(type=");
        sb.append(this.LIZ);
        sb.append(", taskType=");
        sb.append(this.LIZIZ);
        sb.append(", taskRedirect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1130270fPS LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1130260fPR() {
        this(null, null, null);
    }

    public C1130260fPR(String str, String str2, C1130270fPS c1130270fPS) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1130270fPS;
    }
}
