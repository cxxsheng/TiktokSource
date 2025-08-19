package X;

import com.bytedance.android.ec.window.base.SyncType;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nlj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607680Nlj {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("products")
    public final List<WindowV2ProductItemDTO> LIZIZ;

    @SerializedName("type")
    public final SyncType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607680Nlj)) {
            return false;
        }
        C607680Nlj c607680Nlj = (C607680Nlj) obj;
        return Intrinsics.areEqual(this.LIZ, c607680Nlj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607680Nlj.LIZIZ) && this.LIZJ == c607680Nlj.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<WindowV2ProductItemDTO> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        SyncType syncType = this.LIZJ;
        return iHashCode2 + (syncType != null ? syncType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowProductSyncDTO(title=");
        sb.append(this.LIZ);
        sb.append(", products=");
        sb.append(this.LIZIZ);
        sb.append(", syncType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<WindowV2ProductItemDTO> LIZ() {
        return this.LIZIZ;
    }

    public final SyncType LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C607680Nlj() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C607680Nlj(String str, List<? extends WindowV2ProductItemDTO> list, SyncType syncType) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = syncType;
    }
}
