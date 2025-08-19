package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963430b4M {

    @SerializedName("bottom_bar_list")
    public final List<PopupDataStruct> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963430b4M) && Intrinsics.areEqual(this.LIZ, ((C963430b4M) obj).LIZ);
    }

    public final int hashCode() {
        List<PopupDataStruct> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFloatBottomBarNodeInfo(bottomBarList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PopupDataStruct> LIZ() {
        return this.LIZ;
    }

    public C963430b4M() {
        this(null);
    }

    public C963430b4M(List<PopupDataStruct> list) {
        this.LIZ = list;
    }
}
