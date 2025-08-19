package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.18nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21433118nW {
    public Map<String, Object> LJIIIIZZ;
    public String LJIIJ;
    public JSONObject LJIIJJI;
    public int LJIIL;
    public JSONObject LJIILIIL;
    public C21432618nR LJIILJJIL;
    public final Map<String, String> LIZ = new ConcurrentHashMap();
    public volatile boolean LIZIZ = true;
    public volatile boolean LIZJ = false;
    public volatile int LIZLLL = 1;
    public volatile int LJ = 1;
    public final C21434418nj LJFF = new C21434418nj();
    public final C21434418nj LJI = new C21434418nj();
    public final C21434418nj LJII = new C21434418nj();
    public volatile int LJIIIZ = 0;

    public final String LIZ() {
        return (String) ((ConcurrentHashMap) this.LIZ).get("ad_from");
    }

    public final synchronized void LJ() {
        this.LJIIIZ = 0;
    }

    public final String LIZJ() {
        String str = (String) ((ConcurrentHashMap) this.LIZ).get("creator_id");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return (String) ((ConcurrentHashMap) this.LIZ).get("ad_rit");
    }

    public final String LIZIZ() throws NumberFormatException {
        String strLIZJ = LIZJ();
        if (TextUtils.isEmpty(strLIZJ)) {
            return "";
        }
        try {
            new StringBuilder();
            String strC = O.C(strLIZJ, "000");
            Long.parseLong(strC);
            return strC;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mo.RewardOnceMoreAdParams", "getCreatorId", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return strLIZJ;
        }
    }

    public final void LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((ConcurrentHashMap) this.LIZ).put("reward_info", str);
    }
}
