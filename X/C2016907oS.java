package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2016907oS {

    @SerializedName("highlight_placeholder_text")
    public final String LIZ;

    @SerializedName("follow_up_copilot_question")
    public final String LIZIZ;

    @SerializedName("follow_up_copilot_options")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2016907oS)) {
            return false;
        }
        C2016907oS c2016907oS = (C2016907oS) obj;
        return Intrinsics.areEqual(this.LIZ, c2016907oS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2016907oS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2016907oS.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputBoxInfo(highlightPlaceholderText=");
        sb.append(this.LIZ);
        sb.append(", followUpCopilotQuestion=");
        sb.append(this.LIZIZ);
        sb.append(", followUpCopilotOptions=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C2016907oS() {
        this(null, null, null);
    }

    public C2016907oS(String str, String str2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
