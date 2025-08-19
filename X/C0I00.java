package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.sys.suggestion.model.DonateType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I00, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I00 {
    public final boolean LIZ;
    public final SysSuggestionService.SuggestionType LIZIZ;
    public final DonateType LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public Map<String, String> LJII;

    public C0I00() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0I00)) {
            return false;
        }
        C0I00 c0i00 = (C0I00) obj;
        return this.LIZ == c0i00.LIZ && this.LIZIZ == c0i00.LIZIZ && this.LIZJ == c0i00.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0i00.LIZLLL) && Intrinsics.areEqual(this.LJ, c0i00.LJ) && this.LJFF == c0i00.LJFF && Intrinsics.areEqual(this.LJI, c0i00.LJI) && Intrinsics.areEqual(this.LJII, c0i00.LJII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((((((r0 * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DonationResult(result=");
        sb.append(this.LIZ);
        sb.append(", suggestionType=");
        sb.append(this.LIZIZ);
        sb.append(", donateType=");
        sb.append(this.LIZJ);
        sb.append(", business=");
        sb.append(this.LIZLLL);
        sb.append(", donationId=");
        sb.append((Object) this.LJ);
        sb.append(", resultCode=");
        sb.append(this.LJFF);
        sb.append(", resultMsg=");
        sb.append(this.LJI);
        sb.append(", extraParams=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0I00(boolean z, SysSuggestionService.SuggestionType suggestionType, DonateType donateType, String business, String str, int i, String resultMsg, Map map, int i2) {
        donateType = (i2 & 4) != 0 ? DonateType.UNKNOWN : donateType;
        business = (i2 & 8) != 0 ? "" : business;
        str = (i2 & 16) != 0 ? null : str;
        i = (i2 & 32) != 0 ? 0 : i;
        resultMsg = (i2 & 64) != 0 ? "success" : resultMsg;
        map = (i2 & 128) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(suggestionType, "suggestionType");
        Intrinsics.checkNotNullParameter(donateType, "donateType");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        this.LIZ = z;
        this.LIZIZ = suggestionType;
        this.LIZJ = donateType;
        this.LIZLLL = business;
        this.LJ = str;
        this.LJFF = i;
        this.LJI = resultMsg;
        this.LJII = map;
    }
}
