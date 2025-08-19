package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785160UkJ {

    @SerializedName("deep_link_schema_config")
    public final ArrayList<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C785160UkJ) && Intrinsics.areEqual(this.LIZ, ((C785160UkJ) obj).LIZ);
    }

    public final int hashCode() {
        ArrayList<String> arrayList = this.LIZ;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeepLinkSchemaConfig(deeplinkSchemaConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> LIZ() {
        return this.LIZ;
    }

    public C785160UkJ() {
        this(CollectionsKt__CollectionsKt.arrayListOf("snssdk35", "snssdk143", "snssdk32", "snssdk1112", "snssdk6589"));
    }

    public C785160UkJ(ArrayList<String> arrayList) {
        this.LIZ = arrayList;
    }
}
