package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvEffect;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Gbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423220Gbt {

    @SerializedName("template_id")
    public final long LIZ;

    @SerializedName("template_type")
    public final int LIZIZ;

    @SerializedName("ulike_info")
    public final TemplateResponseItem LIZJ;

    @SerializedName("url_prefix")
    public final List<String> LIZLLL;

    @SerializedName("mv_data")
    public final MvEffect LJ;

    public final TemplateResponseItem LIZ() {
        return this.LIZJ;
    }

    public final MvEffect LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LIZLLL;
    }

    public C423220Gbt() {
        this(-1L, -1, null, new ArrayList(), null);
    }

    public C423220Gbt(long j, int i, TemplateResponseItem templateResponseItem, List<String> list, MvEffect mvEffect) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = templateResponseItem;
        this.LIZLLL = list;
        this.LJ = mvEffect;
    }
}
