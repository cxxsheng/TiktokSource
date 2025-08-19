package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0GIO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GIO {

    @SerializedName("model_id_list")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C0GIO() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C0GIO(List<String> list) {
        this.LIZ = list;
    }

    public C0GIO(List<String> list, AigcRequestMeta aigcRequestMeta) {
        this(list);
    }
}
