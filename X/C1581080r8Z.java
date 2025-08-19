package X;

import android.text.Spannable;
import com.bytedance.android.live.base.model.message.IText;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0r8Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581080r8Z {

    @SerializedName("action_type")
    public int LIZ;

    @SerializedName("association_display_text")
    public IText LIZIZ;

    @SerializedName("schema_url")
    public String LIZJ;

    @SerializedName("extra_map")
    public Map<String, String> LIZLLL;
    public transient Spannable LJ;
    public boolean LJFF;
    public String LJI;
    public long LJII;
    public boolean LJIIIIZZ;

    public final String LIZ() {
        String str;
        Map<String, String> map = this.LIZLLL;
        if (map == null || (str = map.get("result_type")) == null) {
            return "";
        }
        return str;
    }
}
