package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0qQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554000qQt {

    @SerializedName("gecko_channel")
    public final List<String> LIZ;

    @SerializedName("second_page_gecko_channel")
    public final List<String> LIZIZ;

    @SerializedName("lynx_scheme")
    public final String LIZJ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C1554000qQt() {
        this(null, null, null);
    }

    public C1554000qQt(List<String> list) {
        this(list, null, null);
    }

    public C1554000qQt(List<String> list, List<String> list2) {
        this(list, list2, null);
    }

    public C1554000qQt(List<String> list, List<String> list2, String str) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = str;
    }
}
