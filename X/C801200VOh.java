package X;

import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.account.TTAccountInit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0VOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C801200VOh {
    public String LIZ;
    public String LIZIZ;
    public Map<String, String> LIZJ;
    public List<C0VTE> LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final int LJII;

    public C801200VOh() {
    }

    public final C801210VOi LIZLLL() {
        this.LIZIZ = FetchV3Method.METHOD_GET;
        return LIZIZ();
    }

    public final C801210VOi LJII() {
        this.LIZIZ = "post";
        return LIZIZ();
    }

    public final void LIZJ() {
        if (this.LIZJ == null) {
            this.LIZJ = new HashMap();
        }
        if (TTAccountInit.getConfig().LIZLLL()) {
            this.LIZJ.put("multi_login", ProfileManager.VERSION);
        }
    }

    public final C801210VOi LIZIZ() {
        if (TextUtils.isEmpty(this.LIZIZ)) {
            this.LIZIZ = FetchV3Method.METHOD_GET;
        }
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        Map<String, String> map = this.LIZJ;
        List<C0VTE> list = this.LIZLLL;
        return new C801210VOi(str, str2, this.LJ, this.LJFF, list, map, this.LJII, this.LJI);
    }

    public C801200VOh(C801210VOi c801210VOi) {
        this.LIZ = c801210VOi.LIZ;
        this.LIZIZ = c801210VOi.LIZIZ;
        this.LIZJ = c801210VOi.LIZJ;
        this.LIZLLL = c801210VOi.LIZLLL;
        this.LJ = c801210VOi.LJFF;
        this.LJFF = c801210VOi.LJI;
        this.LJI = c801210VOi.LJII;
        this.LJII = c801210VOi.LJIIIIZZ;
    }

    public final void LIZ(String str) {
        if (!TextUtils.isEmpty("x-tt-passport-auth-state") && !TextUtils.isEmpty(str)) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new ArrayList();
            }
            this.LIZLLL.add(new C0VTE("x-tt-passport-auth-state", str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(Map map) {
        if (this.LIZJ == null) {
            this.LIZJ = map;
        } else {
            if (map == null) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                this.LIZJ.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public final void LJ(String str, String str2) {
        if (this.LIZJ == null) {
            this.LIZJ = new HashMap();
        }
        this.LIZJ.put(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(Map map, Map map2) {
        if (this.LIZJ == null) {
            this.LIZJ = new HashMap();
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            this.LIZJ.put(entry.getKey(), entry.getValue());
        }
        if (map2 != null && !map2.isEmpty()) {
            for (String str : map2.keySet()) {
                if (!TextUtils.isEmpty(str) && map2.get(str) != null) {
                    this.LIZJ.put(str, map2.get(str));
                }
            }
        }
    }
}
