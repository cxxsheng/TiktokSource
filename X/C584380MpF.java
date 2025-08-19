package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584380MpF {
    public static final C584380MpF LIZLLL;

    @SerializedName("disperse_duration")
    public final Long LIZ;

    @SerializedName("page_name")
    public final ArrayList<String> LIZIZ;

    @SerializedName("pre_create_type")
    public final Map<String, Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584380MpF)) {
            return false;
        }
        C584380MpF c584380MpF = (C584380MpF) obj;
        return Intrinsics.areEqual(this.LIZ, c584380MpF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584380MpF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584380MpF.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Map<String, Integer> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallPreCreateHolderConfig(disperseDuration=");
        sb.append(this.LIZ);
        sb.append(", pageName=");
        sb.append(this.LIZIZ);
        sb.append(", preCreateType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZJ() {
        return this.LIZJ;
    }

    public C584380MpF() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        IHybridHostABService hostAB;
        Object value;
        C584380MpF c584380MpF = new C584380MpF(null, null, null);
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_pre_create_holder", c584380MpF)) != 0) {
            c584380MpF = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("mall_pre_create_holder");
        sb.append(", Value: ");
        sb.append(c584380MpF);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        LIZLLL = c584380MpF;
    }

    public final boolean LIZ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ArrayList<String> arrayList = this.LIZIZ;
        if (arrayList != null) {
            return arrayList.contains(page);
        }
        return false;
    }

    public C584380MpF(Long l, ArrayList<String> arrayList, Map<String, Integer> map) {
        this.LIZ = l;
        this.LIZIZ = arrayList;
        this.LIZJ = map;
    }
}
