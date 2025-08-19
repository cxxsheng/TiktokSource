package X;

import com.bytedance.android.ec.window.base.repository.vo.DividerLineType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0O28, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O28 {

    @SerializedName("line_type")
    public int LIZ = DividerLineType.DASHED_LINE.getType();

    @SerializedName("line_color")
    public String LIZIZ = "";

    @SerializedName("special_line_color")
    public String LIZJ = "";

    @SerializedName("line_width")
    public Double LIZLLL;

    @SerializedName("line_style")
    public final List<Double> LJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<Double> LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final Double LIZLLL() {
        return this.LIZLLL;
    }
}
