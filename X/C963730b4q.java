package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963730b4q {

    @SerializedName("popup_list")
    public final List<PopupDataStruct> LIZ;

    @SerializedName("skip_update_pop_view")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963730b4q)) {
            return false;
        }
        C963730b4q c963730b4q = (C963730b4q) obj;
        return Intrinsics.areEqual(this.LIZ, c963730b4q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963730b4q.LIZIZ);
    }

    public final int hashCode() {
        List<PopupDataStruct> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFloatPopupNodeInfo(popupList=");
        sb.append(this.LIZ);
        sb.append(", skipUpdatePopView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PopupDataStruct> LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C963730b4q() {
        this(null, null);
    }

    public C963730b4q(List<PopupDataStruct> list, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = bool;
    }
}
