package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralButtonColorStyle;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralButtonType;

/* renamed from: X.0Uj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784430Uj8 {

    @SerializedName("button_text")
    public String LIZ;

    @SerializedName("button_schema")
    public String LIZJ;

    @SerializedName("user")
    public User LJ;

    @SerializedName("button_type")
    public int LIZIZ = GeneralButtonType.TYPE_NORMAL.getType();

    @SerializedName("button_color_style")
    public int LIZLLL = GeneralButtonColorStyle.RED.getStyle();

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }
}
