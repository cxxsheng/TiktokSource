package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.window.shop.repository.dto.SubDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608910Nni {

    @SubDTO
    public final transient WindowV2ProductItemDTO LIZ;

    @SerializedName("replay_struct")
    public final C608940Nnl LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608910Nni)) {
            return false;
        }
        C608910Nni c608910Nni = (C608910Nni) obj;
        return Intrinsics.areEqual(this.LIZ, c608910Nni.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608910Nni.LIZIZ);
    }

    public final int hashCode() {
        WindowV2ProductItemDTO windowV2ProductItemDTO = this.LIZ;
        int iHashCode = (windowV2ProductItemDTO == null ? 0 : windowV2ProductItemDTO.hashCode()) * 31;
        C608940Nnl c608940Nnl = this.LIZIZ;
        return iHashCode + (c608940Nnl != null ? c608940Nnl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHotLiveSamePriceProductDTO(productDTO=");
        sb.append(this.LIZ);
        sb.append(", replayStruct=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C608940Nnl LIZ() {
        return this.LIZIZ;
    }

    public C608910Nni() {
        this(null, null);
    }

    public C608910Nni(WindowV2ProductItemDTO windowV2ProductItemDTO, C608940Nnl c608940Nnl) {
        this.LIZ = windowV2ProductItemDTO;
        this.LIZIZ = c608940Nnl;
    }
}
