package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import java.util.ArrayList;

/* renamed from: X.106G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C106G {

    @SerializedName("type")
    public Integer LIZ = -1;

    @SerializedName("has_more")
    public boolean LIZIZ;

    @SerializedName("name")
    public String LIZJ;

    @SerializedName("schema_url")
    public String LIZLLL;

    @SerializedName("cells")
    public ArrayList<AnchorCell> LJ;

    public final ArrayList<AnchorCell> LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }
}
