package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.070r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18354070r {
    public String LJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJFF = "";

    public final Map<String, String> LIZ() {
        HashMap map = new HashMap();
        if (this.LIZ.length() > 0) {
            map.put("enter_from_merge", this.LIZ);
        }
        if (this.LIZIZ.length() > 0) {
            map.put("enter_method", this.LIZIZ);
        }
        if (!TextUtils.isEmpty(this.LJ)) {
            String str = this.LJ;
            if (str == null) {
                str = "";
            }
            map.put("video_id", str);
        }
        if (!TextUtils.isEmpty(this.LIZJ)) {
            map.put("request_id", this.LIZJ);
        }
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            map.put("log_pb", this.LIZLLL);
        }
        map.put("is_vs", ProfileManager.VERSION);
        map.put("action_type", "click");
        if (this.LJFF.length() > 0) {
            map.put("search_params", this.LJFF);
        }
        return map;
    }
}
