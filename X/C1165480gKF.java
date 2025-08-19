package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import java.util.List;

/* renamed from: X.0gKF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165480gKF {

    @SerializedName("sug_list")
    public List<? extends SearchSugEntity> LIZ;

    @SerializedName("list_title")
    public String LIZIZ = "";

    @SerializedName("list_type")
    public String LIZJ = "";

    @SerializedName("extra_info")
    public C1165500gKH LIZLLL;

    public final C1165500gKH LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final List<SearchSugEntity> LIZLLL() {
        return this.LIZ;
    }
}
