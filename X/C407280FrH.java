package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407280FrH {

    @SerializedName("conversation_short_id")
    public Long LIZ;

    @SerializedName("conversation_type")
    public Integer LIZIZ;

    @SerializedName("upsert_setting_biz_ext_req")
    public List<C1858430yLu> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407280FrH)) {
            return false;
        }
        C407280FrH c407280FrH = (C407280FrH) obj;
        return Intrinsics.areEqual(this.LIZ, c407280FrH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407280FrH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407280FrH.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<C1858430yLu> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpsertSettingsExtRequestBody(shortId=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", upsertSettingBizExt=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407280FrH() {
        this(null, null, null);
    }

    public C407280FrH(Long l, Integer num, List<C1858430yLu> list) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = list;
    }
}
