package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.window.shop.repository.dto.SubDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608920Nnj {

    @SubDTO
    public final transient WindowV2ProductItemDTO LIZ;

    @SerializedName("replay_struct")
    public final C608940Nnl LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608920Nnj)) {
            return false;
        }
        C608920Nnj c608920Nnj = (C608920Nnj) obj;
        return Intrinsics.areEqual(this.LIZ, c608920Nnj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608920Nnj.LIZIZ);
    }

    public final int hashCode() {
        WindowV2ProductItemDTO windowV2ProductItemDTO = this.LIZ;
        int iHashCode = (windowV2ProductItemDTO == null ? 0 : windowV2ProductItemDTO.hashCode()) * 31;
        C608940Nnl c608940Nnl = this.LIZIZ;
        return iHashCode + (c608940Nnl != null ? c608940Nnl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHotLiveTopSellingProductDTO(productDTO=");
        sb.append(this.LIZ);
        sb.append(", replayStruct=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C608940Nnl LIZ() {
        return this.LIZIZ;
    }

    public C608920Nnj() {
        this(null, null);
    }

    public C608920Nnj(WindowV2ProductItemDTO windowV2ProductItemDTO, C608940Nnl c608940Nnl) {
        this.LIZ = windowV2ProductItemDTO;
        this.LIZIZ = c608940Nnl;
    }
}
