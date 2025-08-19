package X;

import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345541Gkv {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final ILiveRoomInfo LJFF;
    public final JSONObject LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C2345541Gkv() {
        this((String) null, false, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (C622280OMd) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2345541Gkv)) {
            return false;
        }
        C2345541Gkv c2345541Gkv = (C2345541Gkv) obj;
        return Intrinsics.areEqual(this.LIZ, c2345541Gkv.LIZ) && this.LIZIZ == c2345541Gkv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2345541Gkv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2345541Gkv.LIZLLL) && Intrinsics.areEqual(this.LJ, c2345541Gkv.LJ) && Intrinsics.areEqual(this.LJFF, c2345541Gkv.LJFF) && Intrinsics.areEqual(this.LJI, c2345541Gkv.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ILiveRoomInfo iLiveRoomInfo = this.LJFF;
        int iHashCode5 = (iHashCode4 + (iLiveRoomInfo == null ? 0 : iLiveRoomInfo.hashCode())) * 31;
        JSONObject jSONObject = this.LJI;
        return iHashCode5 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaParams(promotionId=");
        sb.append(this.LIZ);
        sb.append(", isPromotionId=");
        sb.append(this.LIZIZ);
        sb.append(", passthroughParams=");
        sb.append(this.LIZJ);
        sb.append(", relatedInfo=");
        sb.append(this.LIZLLL);
        sb.append(", sourceBtmToken=");
        sb.append(this.LJ);
        sb.append(", liveRoomInfo=");
        sb.append(this.LJFF);
        sb.append(", eventParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2345541Gkv(String str, boolean z, String str2, String str3, String str4, ILiveRoomInfo iLiveRoomInfo, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = iLiveRoomInfo;
        this.LJI = jSONObject;
    }
}
