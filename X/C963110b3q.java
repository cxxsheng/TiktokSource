package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963110b3q {

    @SerializedName("popup_list")
    public final List<PopupStruct> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963110b3q) && Intrinsics.areEqual(this.LIZ, ((C963110b3q) obj).LIZ);
    }

    public final int hashCode() {
        List<PopupStruct> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentivePopupData(popupList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PopupStruct> LIZ() {
        return this.LIZ;
    }

    public C963110b3q() {
        this(null);
    }

    public C963110b3q(List<PopupStruct> list) {
        this.LIZ = list;
    }
}
