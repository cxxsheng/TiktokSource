package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0DqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355730DqK {

    @SerializedName("sku_session_id")
    public final String LIZ;

    @SerializedName("combo_num")
    public final String LIZIZ;

    @SerializedName("selected_ids")
    public final List<String> LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C355730DqK() {
        this(null, null, null);
    }

    public C355730DqK(String str, String str2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
