package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.window.shop.repository.dto.SubDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608900Nnh {

    @SubDTO
    public final transient WindowV2ProductItemDTO LIZ;

    @SerializedName("live_sell_num")
    public final Long LIZIZ;

    @SerializedName("buy_scheme")
    public final String LIZJ;

    @SerializedName("replay_struct")
    public final C608940Nnl LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608900Nnh)) {
            return false;
        }
        C608900Nnh c608900Nnh = (C608900Nnh) obj;
        return Intrinsics.areEqual(this.LIZ, c608900Nnh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608900Nnh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c608900Nnh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c608900Nnh.LIZLLL);
    }

    public final int hashCode() {
        WindowV2ProductItemDTO windowV2ProductItemDTO = this.LIZ;
        int iHashCode = (windowV2ProductItemDTO == null ? 0 : windowV2ProductItemDTO.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C608940Nnl c608940Nnl = this.LIZLLL;
        return iHashCode3 + (c608940Nnl != null ? c608940Nnl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHotLiveRecommendProductDTO(productDTO=");
        sb.append(this.LIZ);
        sb.append(", liveSellNum=");
        sb.append(this.LIZIZ);
        sb.append(", buySchema=");
        sb.append(this.LIZJ);
        sb.append(", replayStruct=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final C608940Nnl LIZIZ() {
        return this.LIZLLL;
    }

    public C608900Nnh() {
        this(null, null, null, null);
    }

    public C608900Nnh(WindowV2ProductItemDTO windowV2ProductItemDTO, Long l, String str, C608940Nnl c608940Nnl) {
        this.LIZ = windowV2ProductItemDTO;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = c608940Nnl;
    }
}
