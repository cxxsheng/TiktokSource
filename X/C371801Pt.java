package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C371801Pt {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("channel")
    public final String LIZ;

    @SerializedName("enter_from_merges")
    public final List<String> LIZIZ;

    @SerializedName("enter_methods")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C371801Pt)) {
            return false;
        }
        C371801Pt c371801Pt = (C371801Pt) obj;
        return Intrinsics.areEqual(this.LIZ, c371801Pt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c371801Pt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c371801Pt.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PangleFeedArgsConfig(channelId=");
        sb.append(this.LIZ);
        sb.append(", enterFromMerges=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethods=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C371801Pt(String str, List<String> list, List<String> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
