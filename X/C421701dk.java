package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421701dk {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("anchor_list")
    public List<AnchorPublishStruct> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421701dk)) {
            return false;
        }
        C421701dk c421701dk = (C421701dk) obj;
        return this.LIZ == c421701dk.LIZ && Intrinsics.areEqual(this.LIZIZ, c421701dk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c421701dk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c421701dk.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<AnchorPublishStruct> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Extra extra = this.LIZLLL;
        return iHashCode2 + (extra != null ? extra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorListResp(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", anchorList=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnchorPublishStruct> LIZ() {
        return this.LIZJ;
    }

    public final Extra LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C421701dk(int i, String str, List<AnchorPublishStruct> list, Extra extra) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = extra;
    }
}
