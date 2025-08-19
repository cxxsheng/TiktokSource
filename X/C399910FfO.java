package X;

import com.bytedance.android.livehostapi.business.depend.miniapp.ReviewStatus;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0FfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399910FfO {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("anchorJsonStr")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    @SerializedName("icon")
    public final String LJ;

    @SerializedName("id")
    public final String LJFF;

    @SerializedName("isIntroducingStamp")
    public boolean LJI;

    @SerializedName("uploadedSnapshotUrl")
    public String LJII;

    @SerializedName("uploadedSnapshotPath")
    public String LJIIIIZZ;

    @SerializedName("isSensitiveTitle")
    public Boolean LJIIIZ;

    @SerializedName("uploadedMiniappCoverUrl")
    public String LJIIJ;

    @SerializedName("uploadedMiniappCoverPath")
    public String LJIIJJI;

    @SerializedName("canModifyMiniappCover")
    public boolean LJIIL;

    @SerializedName("oldCoverMiniappImageUri")
    public String LJIILIIL;

    @SerializedName("hadUserChosenCover")
    public boolean LJIILJJIL;

    @SerializedName("coverReviewStatus")
    public ReviewStatus LJIILL;

    public C399910FfO(int i) {
        this(i, "", "", "", "", "");
    }

    public C399910FfO(int i, String str) {
        this(i, str, "", "", "", "");
    }

    public C399910FfO(int i, String str, String str2) {
        this(i, str, str2, "", "", "");
    }

    public C399910FfO(int i, String str, String str2, String str3) {
        this(i, str, str2, str3, "", "");
    }

    public C399910FfO(int i, String str, String str2, String str3, String str4) {
        this(i, str, str2, str3, str4, "");
    }

    public C399910FfO(int i, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = Boolean.FALSE;
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = true;
        this.LJIILIIL = "";
        this.LJIILL = ReviewStatus.REVIEW_PASS;
        JSONObject jSONObject = new JSONObject(str);
        jSONObject.optString("snapShotUrl");
        jSONObject.optString("schema");
        jSONObject.optString(MiPushMessage.KEY_EXTRA);
    }
}
