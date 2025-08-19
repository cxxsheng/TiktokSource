package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.07j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1984007j9 {

    @SerializedName("panel_cover_name")
    public String LIZ = "";

    @SerializedName("panel_filters")
    public List<String> LIZIZ = new ArrayList();

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelCoverStrategy(panelCoverName=");
        sb.append(this.LIZ);
        sb.append(", filters=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
