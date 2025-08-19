package X;

import com.bytedance.android.live.broadcastgame.opengame.network.model.CardImage;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465900o8n {

    @SerializedName("CardImage")
    public final CardImage LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("btn_title")
    public final String LIZLLL;

    @SerializedName("fade_color")
    public final String LJ;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1465900o8n) {
            return CheckNpe.checkEqual(((C1465900o8n) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameCard:%s,%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final CardImage LIZLLL() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C1465900o8n(CardImage image, String description, String title, String btnTitle, String fadeColor) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(btnTitle, "btnTitle");
        Intrinsics.checkNotNullParameter(fadeColor, "fadeColor");
        this.LIZ = image;
        this.LIZIZ = description;
        this.LIZJ = title;
        this.LIZLLL = btnTitle;
        this.LJ = fadeColor;
    }
}
