package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129630fOQ {

    @SerializedName("step_color")
    public final String LIZ;

    @SerializedName("layout_color")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL;

    @SerializedName("img_url")
    public final String LJ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1129630fOQ() {
        this("#C2E0FF", null, "", "", "");
    }

    public C1129630fOQ(String stepColor, String str, String title, String description, String imgUrl) {
        Intrinsics.checkNotNullParameter(stepColor, "stepColor");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        this.LIZ = stepColor;
        this.LIZIZ = str;
        this.LIZJ = title;
        this.LIZLLL = description;
        this.LJ = imgUrl;
    }
}
