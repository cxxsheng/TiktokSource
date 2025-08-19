package X;

import com.bytedance.android.ec.core.buynow.FieldsAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0DjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351350DjG {

    @SerializedName("map")
    @JsonAdapter(FieldsAdapter.class)
    public final Map<String, List<Map<String, Object>>> LIZ;

    public final Map<String, List<Map<String, Object>>> LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C351350DjG(Map<String, ? extends List<? extends Map<String, ? extends Object>>> map) {
        this.LIZ = map;
    }
}
