package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963660b4j {

    @SerializedName("pendant_list")
    public final List<ClickThroughDialogDataStruct> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963660b4j) && Intrinsics.areEqual(this.LIZ, ((C963660b4j) obj).LIZ);
    }

    public final int hashCode() {
        List<ClickThroughDialogDataStruct> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFloatPendantNodeInfo(pendantList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ClickThroughDialogDataStruct> LIZ() {
        return this.LIZ;
    }

    public C963660b4j() {
        this(null);
    }

    public C963660b4j(List<ClickThroughDialogDataStruct> list) {
        this.LIZ = list;
    }
}
