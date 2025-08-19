package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21663419jZ {
    public int LIZ;
    public String LIZLLL;
    public String LJ;
    public String LJI;
    public long LIZIZ = 60000;
    public final Set<String> LIZJ = new HashSet();
    public int LJFF = 0;

    public final boolean LIZJ() {
        if (this.LJFF == 1 && !TextUtils.isEmpty(this.LIZLLL) && !TextUtils.isEmpty(this.LJ) && !((HashSet) this.LIZJ).isEmpty() && this.LIZIZ > 0 && !TextUtils.isEmpty(LIZIZ())) {
            return true;
        }
        return false;
    }

    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", this.LIZ);
            jSONObject.put("interval", this.LIZIZ);
            jSONObject.put("forward_report_path", this.LJ);
            jSONObject.put("forward_report_host", this.LIZLLL);
            jSONObject.put("forward_open", this.LJFF);
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((HashSet) this.LIZJ).iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put("events", jSONArray);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.for1.EventForward", "getConfigJson", "java/lang/Throwable", ProfileManager.VERSION);
            C21668519kO.LJIJJ().LJIILL("put json object for event forward failed", th, new Object[0]);
            return jSONObject;
        }
    }

    public final String LIZIZ() {
        String str;
        String str2;
        if (this.LJFF == 0 || TextUtils.isEmpty(this.LIZLLL)) {
            return null;
        }
        if (TextUtils.isEmpty(this.LJI)) {
            if (this.LIZLLL.startsWith("https://") && !this.LIZLLL.endsWith("/")) {
                str = this.LIZLLL;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                this.LJI = null;
                return null;
            }
            if (!TextUtils.isEmpty(this.LJ) && this.LJ.startsWith("/") && this.LJ.endsWith("/")) {
                str2 = this.LJ;
            } else {
                str2 = "/service/2/app_log/";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            this.LJI = StringBuilderCache.release(sb);
        }
        return this.LJI;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C21663419jZ) {
            C21663419jZ c21663419jZ = (C21663419jZ) obj;
            if (c21663419jZ.LIZ == this.LIZ && c21663419jZ.LIZIZ == this.LIZIZ && TextUtils.equals(c21663419jZ.LIZLLL, this.LIZLLL) && TextUtils.equals(c21663419jZ.LJ, this.LJ) && c21663419jZ.LJFF == this.LJFF && c21663419jZ.LIZJ.containsAll(this.LIZJ) && this.LIZJ.containsAll(c21663419jZ.LIZJ)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }
}
