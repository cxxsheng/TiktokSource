package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.TopToolsEntranceStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b59, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963920b59 {

    @SerializedName("tool_data")
    public final TopToolsEntranceStruct LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963920b59) && Intrinsics.areEqual(this.LIZ, ((C963920b59) obj).LIZ);
    }

    public final int hashCode() {
        TopToolsEntranceStruct topToolsEntranceStruct = this.LIZ;
        if (topToolsEntranceStruct == null) {
            return 0;
        }
        return topToolsEntranceStruct.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeHeaderToolEntranceNodeInfo(toolData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TopToolsEntranceStruct LIZ() {
        return this.LIZ;
    }

    public C963920b59() {
        this(null);
    }

    public C963920b59(TopToolsEntranceStruct topToolsEntranceStruct) {
        this.LIZ = topToolsEntranceStruct;
    }
}
