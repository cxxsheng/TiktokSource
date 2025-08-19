package X;

import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC486350IvW {
    public final List<C486300IvR> LIZ = new ArrayList();
    public final C486310IvS LIZIZ;

    public abstract boolean LIZIZ(C486300IvR c486300IvR);

    public AbstractC486350IvW(C486310IvS c486310IvS) {
        this.LIZIZ = c486310IvS;
    }

    public void LIZJ(C486300IvR c486300IvR) {
        if (c486300IvR.LIZIZ.has("__inner_handled")) {
            c486300IvR.LIZIZ.remove("__inner_handled");
        }
    }

    public final void LIZ(C486300IvR c486300IvR) {
        if (((ArrayList) this.LIZ).contains(c486300IvR)) {
            return;
        }
        ((ArrayList) this.LIZ).add(c486300IvR);
        C486310IvS c486310IvS = this.LIZIZ;
        if (c486310IvS != null) {
            c486310IvS.LIZLLL(c486300IvR);
        }
    }

    public final void LJFF(C486300IvR c486300IvR) {
        if (!((ArrayList) this.LIZ).contains(c486300IvR)) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.LIZ;
        arrayList.set(arrayList.indexOf(c486300IvR), c486300IvR);
        C486310IvS c486310IvS = this.LIZIZ;
        if (c486310IvS != null) {
            c486310IvS.LIZLLL(c486300IvR);
        }
    }

    public final boolean LJ(C486300IvR c486300IvR) {
        C486310IvS c486310IvS = this.LIZIZ;
        if (c486310IvS != null) {
            c486310IvS.getClass();
            SharedPreferences sharedPreferencesLIZ = C486310IvS.LIZ();
            if (sharedPreferencesLIZ != null && c486300IvR != null) {
                sharedPreferencesLIZ.edit().remove(C486390Iva.LIZ(c486310IvS.LIZ, c486300IvR)).apply();
            }
        }
        return ((ArrayList) this.LIZ).remove(c486300IvR);
    }

    public static void LIZLLL(JSONObject jSONObject, String str, Object obj) throws JSONException {
        try {
            jSONObject.put(str, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.rem3.abs92", "pukval2", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("AbsEventDelegate", "49411_build json put exp", e);
        }
    }
}
