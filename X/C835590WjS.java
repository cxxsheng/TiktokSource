package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* renamed from: X.0WjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835590WjS {

    @SerializedName("width")
    public int LIZ;

    @SerializedName("height")
    public int LIZIZ;

    @SerializedName("uri")
    public String LIZJ;

    @SerializedName("url_list")
    public List<String> LIZLLL;

    @SerializedName("border_color")
    public String LJ;

    @SerializedName("border_width")
    public final Float LJFF;

    @SerializedName("corner_radius")
    public List<Float> LJI;

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Float LIZJ() {
        return this.LJFF;
    }

    public final List<Float> LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final List<String> LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public final UrlModel LIZ() {
        UrlModel urlModel = new UrlModel();
        urlModel.setWidth(Integer.valueOf(this.LIZ));
        urlModel.setHeight(Integer.valueOf(this.LIZIZ));
        urlModel.setUri(this.LIZJ);
        urlModel.setUrlList(this.LIZLLL);
        return urlModel;
    }
}
