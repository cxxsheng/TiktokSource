package X;

import android.text.TextUtils;
import com.bytedance.bmf_mods_lite_api.exception.BmfException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1F3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2304751F3e {
    public int[] LIZJ;
    public final Map<String, String> LIZ = new HashMap();
    public String LIZIZ = "";
    public int LIZLLL = 1;

    public final C2304761F3f LIZ() throws BmfException {
        if (((HashMap) this.LIZ).containsKey("host") && ((HashMap) this.LIZ).containsKey("accessKey") && !TextUtils.isEmpty((CharSequence) ((HashMap) this.LIZ).get("host")) && !TextUtils.isEmpty((CharSequence) ((HashMap) this.LIZ).get("accessKey"))) {
            int[] iArr = this.LIZJ;
            if (iArr != null && iArr.length != 0) {
                String str = this.LIZIZ;
                if (str != null && !str.isEmpty()) {
                    C2304761F3f c2304761F3f = new C2304761F3f(this.LIZ);
                    c2304761F3f.LIZIZ = this.LIZIZ;
                    c2304761F3f.LIZJ = this.LIZJ;
                    c2304761F3f.LIZLLL = this.LIZLLL;
                    return c2304761F3f;
                }
                throw new BmfException(-100020, "modelNamePrefix is null");
            }
            throw new BmfException(-100020, "groupIds is null");
        }
        throw new BmfException(-100020, "host or accessKey is null");
    }
}
