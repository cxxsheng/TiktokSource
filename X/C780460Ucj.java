package X;

import com.bytedance.aweme.smart_client_api.SmartClientPackageBuffer;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ucj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780460Ucj {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final List<SmartClientPackageBuffer> LIZLLL;
    public final JSONObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780460Ucj)) {
            return false;
        }
        C780460Ucj c780460Ucj = (C780460Ucj) obj;
        return Intrinsics.areEqual(this.LIZ, c780460Ucj.LIZ) && this.LIZIZ == c780460Ucj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c780460Ucj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c780460Ucj.LIZLLL) && Intrinsics.areEqual(this.LJ, c780460Ucj.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<SmartClientPackageBuffer> list = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskResult(taskToken=");
        sb.append(this.LIZ);
        sb.append(", resultCode=");
        sb.append(this.LIZIZ);
        sb.append(", resultJson=");
        sb.append(this.LIZJ);
        sb.append(", bufferList=");
        sb.append(this.LIZLLL);
        sb.append(", businessInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780460Ucj() {
        this(null, -1, null, null, null);
    }

    public C780460Ucj(String str, int i, String str2, List<SmartClientPackageBuffer> list, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = list;
        this.LJ = jSONObject;
    }
}
