package X;

import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0OXK, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXK {
    public static final /* synthetic */ int LJII = 0;
    public Map<String, String> LIZ;
    public Map<String, String> LIZIZ;
    public JSONObject LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public boolean LJI;

    public final String LIZ() {
        if (!ControllerCenter.LIZLLL(null, null).LJJI()) {
            return "1001";
        }
        String str = this.LIZLLL;
        if (str != null) {
            return str;
        }
        String strLIZJ = C0OTZ.LIZJ(this.LIZIZ);
        this.LIZLLL = strLIZJ;
        return strLIZJ;
    }
}
