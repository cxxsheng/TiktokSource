package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103230ehq {

    @SerializedName("popup_list")
    public final List<C2016107oK> LIZ;

    @SerializedName("extra_config")
    public final C390401Wx LIZIZ;

    @SerializedName("dynamic_dialog_priority")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103230ehq)) {
            return false;
        }
        C1103230ehq c1103230ehq = (C1103230ehq) obj;
        return Intrinsics.areEqual(this.LIZ, c1103230ehq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103230ehq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1103230ehq.LIZJ);
    }

    public final int hashCode() {
        List<C2016107oK> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C390401Wx c390401Wx = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c390401Wx == null ? 0 : c390401Wx.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntelligentPopupModel(popupList=");
        sb.append(this.LIZ);
        sb.append(", extraConfig=");
        sb.append(this.LIZIZ);
        sb.append(", dynamicDialogPriority=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final C390401Wx LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C2016107oK> LIZJ() {
        return this.LIZ;
    }

    public C1103230ehq() {
        this(null, null, null);
    }

    public C1103230ehq(List<C2016107oK> list, C390401Wx c390401Wx, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = c390401Wx;
        this.LIZJ = bool;
    }
}
