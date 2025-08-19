package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hVH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210760hVH {

    @SerializedName("anchorType")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("openUrl")
    public String LIZJ;

    @SerializedName("iconUri")
    public String LIZLLL;

    @SerializedName("titleTag")
    public String LJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJFF;

    @SerializedName("anchorId")
    public String LJI;

    @SerializedName("TitleV1")
    public String LJII;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1210760hVH) {
            return CheckNpe.checkEqual(((C1210760hVH) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAiShareAnchorInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C1210760hVH(int i, String title, String openUrl, String iconUri, String titleTag, String content, String anchorId, String titleV1) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(iconUri, "iconUri");
        Intrinsics.checkNotNullParameter(titleTag, "titleTag");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(titleV1, "titleV1");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = openUrl;
        this.LIZLLL = iconUri;
        this.LJ = titleTag;
        this.LJFF = content;
        this.LJI = anchorId;
        this.LJII = titleV1;
    }
}
