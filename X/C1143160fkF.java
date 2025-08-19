package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143160fkF {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("button_text")
    public final String LIZJ;

    @SerializedName("next_button_text")
    public final String LIZLLL;

    @SerializedName("popup_style")
    public final int LJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1143160fkF(String title, String text, String buttonText, String nextButtonText, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(nextButtonText, "nextButtonText");
        this.LIZ = title;
        this.LIZIZ = text;
        this.LIZJ = buttonText;
        this.LIZLLL = nextButtonText;
        this.LJ = i;
    }
}
