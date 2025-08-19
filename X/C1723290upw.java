package X;

import com.bytedance.im.core.proto.ImActionInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0upw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723290upw {

    @SerializedName("msg_type")
    public final int LIZ;

    @SerializedName("msg_content")
    public final String LIZIZ;

    @SerializedName("msg_ext")
    public final Map<String, String> LIZJ;

    @SerializedName("msg_strategy")
    public final C1723300upx LIZLLL;

    @SerializedName("is_dynamic_msg_data")
    public final int LJ;

    @SerializedName("dynamic_msg_data")
    public final ImActionInfo LJFF;
    public int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1723290upw)) {
            return false;
        }
        C1723290upw c1723290upw = (C1723290upw) obj;
        return this.LIZ == c1723290upw.LIZ && Intrinsics.areEqual(this.LIZIZ, c1723290upw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1723290upw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1723290upw.LIZLLL) && this.LJ == c1723290upw.LJ && Intrinsics.areEqual(this.LJFF, c1723290upw.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C1723300upx c1723300upx = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (c1723300upx == null ? 0 : c1723300upx.hashCode())) * 31) + this.LJ) * 31;
        ImActionInfo imActionInfo = this.LJFF;
        return iHashCode3 + (imActionInfo != null ? imActionInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageInfo(msgType=");
        sb.append(this.LIZ);
        sb.append(", msgContent=");
        sb.append(this.LIZIZ);
        sb.append(", msgExt=");
        sb.append(this.LIZJ);
        sb.append(", msgStrategy=");
        sb.append(this.LIZLLL);
        sb.append(", isDynamicMsgData=");
        sb.append(this.LJ);
        sb.append(", dynamicMsgData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImActionInfo LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZJ;
    }

    public final C1723300upx LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public C1723290upw() {
        this(0, null, null, null, 0, null);
    }

    public final int LIZ() {
        int type;
        if (this.LJI <= 0) {
            BaseContent baseContent = (BaseContent) GsonUtil.LJII(BaseContent.class, this.LIZIZ);
            if (baseContent != null) {
                type = baseContent.getType();
            } else {
                type = 0;
            }
            this.LJI = type;
        }
        return this.LJI;
    }

    public C1723290upw(int i, String str, Map<String, String> map, C1723300upx c1723300upx, int i2, ImActionInfo imActionInfo) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = c1723300upx;
        this.LJ = i2;
        this.LJFF = imActionInfo;
    }
}
