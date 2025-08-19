package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0cgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025330cgC {

    @SerializedName("bottom_slide_dismiss")
    public final int LIZ;

    @SerializedName("top_slide_change")
    public final int LIZIZ;

    @SerializedName("text_with_number")
    public final String LIZJ;

    @SerializedName("text_without_number")
    public final String LIZLLL;

    @SerializedName("default_text")
    public final String LJ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1025330cgC() {
        this(1, UserPublishActiveness.INVALID_VALUE, null, null, null);
    }

    public C1025330cgC(int i, int i2, String str, String str2, String str3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
