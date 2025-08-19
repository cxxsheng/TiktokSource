package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288140BAz {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("sug_type")
    public String LIZ = "";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ = "";

    @SerializedName("pos")
    public List<C0B6Q> LIZJ;

    @SerializedName("word_record")
    public C0BB0 LIZLLL;
    public boolean LJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C0B6Q> LIZJ() {
        return this.LIZJ;
    }

    public final void LJFF() {
        this.LIZ = "history";
    }

    public final boolean LIZLLL() {
        return TextUtils.equals(this.LIZ, "history");
    }

    public final Map<String, String> LIZIZ() {
        String strLIZJ;
        String string;
        String strLIZ;
        String strLIZLLL;
        HashMap map = new HashMap();
        C0BB0 c0bb0 = this.LIZLLL;
        String str = "";
        if (c0bb0 == null || (strLIZJ = c0bb0.LIZJ()) == null) {
            strLIZJ = "";
        }
        map.put("words_content", strLIZJ);
        C0BB0 c0bb02 = this.LIZLLL;
        if (c0bb02 == null || (string = Integer.valueOf(c0bb02.LIZIZ()).toString()) == null) {
            string = "";
        }
        map.put("words_position", string);
        C0BB0 c0bb03 = this.LIZLLL;
        if (c0bb03 == null || (strLIZ = c0bb03.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("group_id", strLIZ);
        C0BB0 c0bb04 = this.LIZLLL;
        if (c0bb04 != null && (strLIZLLL = c0bb04.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        map.put("wordSource", str);
        return map;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
