package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.PlogMsgUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746610vRY {

    @SerializedName("type")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("range")
    public final List<Integer> LIZJ;

    @SerializedName("is_stream")
    public final Boolean LIZLLL;
    public PlogItemBaseContent LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1746610vRY)) {
            return false;
        }
        C1746610vRY c1746610vRY = (C1746610vRY) obj;
        return Intrinsics.areEqual(this.LIZ, c1746610vRY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1746610vRY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1746610vRY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1746610vRY.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlogStreamElement(type=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", range=");
        sb.append(this.LIZJ);
        sb.append(", isStream=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Boolean LJ() {
        return this.LIZLLL;
    }

    public C1746610vRY() {
        this(null, null, null, Boolean.FALSE);
    }

    public final void LIZLLL() {
        Lazy lazy = PlogMsgUtils.LIZ;
        this.LJ = PlogMsgUtils.LIZIZ(this.LIZ, this.LIZIZ);
    }

    public final PlogItemBaseContent LIZIZ() {
        if (this.LJ == null) {
            Lazy lazy = PlogMsgUtils.LIZ;
            this.LJ = PlogMsgUtils.LIZIZ(this.LIZ, this.LIZIZ);
        }
        return this.LJ;
    }

    public C1746610vRY(String str, String str2, List<Integer> list, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = bool;
    }
}
