package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01HM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HM {

    @SerializedName("rules")
    public final Map<String, List<String>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("textnet1", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"饮食", "ACGN"})), TuplesKt.to("textnet3", CollectionsKt__CollectionsJVMKt.listOf("其他自媒体")));

    public final Map<String, List<String>> LIZ() {
        return this.LIZ;
    }
}
