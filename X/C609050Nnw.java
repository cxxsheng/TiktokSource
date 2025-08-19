package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Nnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609050Nnw extends WindowV2ProductItemDTO {

    @SerializedName("dynamic_render_data_group")
    public final Map<String, String> LJJJZ;

    @SerializedName("dynamic_event_data_group")
    public final Map<String, List<C0O02>> LJJL;

    public final Map<String, List<C0O02>> LJJJJ() {
        return this.LJJL;
    }

    public final Map<String, String> LJJJJI() {
        return this.LJJJZ;
    }

    public C609050Nnw() {
        super("", null, null, "", "", "", 0, "", CollectionsKt__CollectionsKt.emptyList(), false, 0L, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null);
    }
}
