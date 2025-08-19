package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417970GKi {
    public final List<AigcMedia> LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417970GKi)) {
            return false;
        }
        C417970GKi c417970GKi = (C417970GKi) obj;
        return Intrinsics.areEqual(this.LIZ, c417970GKi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c417970GKi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c417970GKi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c417970GKi.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiServerEffectMsgResult(resourcesList=");
        sb.append(this.LIZ);
        sb.append(", extraJSONObject=");
        sb.append(this.LIZIZ);
        sb.append(", effectExtra=");
        sb.append(this.LIZJ);
        sb.append(", aipOutPut=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417970GKi(String str, String str2, JSONObject jSONObject, List resourcesList) {
        Intrinsics.checkNotNullParameter(resourcesList, "resourcesList");
        this.LIZ = resourcesList;
        this.LIZIZ = jSONObject;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
