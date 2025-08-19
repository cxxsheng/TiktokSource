package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQ6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQ6 {

    @SerializedName("id")
    public final Long LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("user_avatar")
    public final ECUrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AQ6)) {
            return false;
        }
        C0AQ6 c0aq6 = (C0AQ6) obj;
        return Intrinsics.areEqual(this.LIZ, c0aq6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aq6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0aq6.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopInnerFlowProductCommentDTO(id=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", userAvatar=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZJ;
    }

    public C0AQ6() {
        this(0L, "", null);
    }

    public C0AQ6(Long l, String str, ECUrlModel eCUrlModel) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = eCUrlModel;
    }
}
