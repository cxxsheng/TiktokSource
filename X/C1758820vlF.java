package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0vlF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758820vlF {
    public List<String> LIZ;
    public volatile List<String> LIZIZ;

    public final void LIZIZ() {
        if (this.LIZIZ != null) {
            ((ArrayList) this.LIZIZ).clear();
        }
        List<String> list = this.LIZ;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        HashMap<String, C1221010hlo> map = C1354080lER.LIZ;
        C1221010hlo c1221010hlo = map.get("rec_user");
        if (c1221010hlo == null) {
            c1221010hlo = new C1221010hlo(applicationContext.getApplicationContext(), "rec_user");
            map.put("rec_user", c1221010hlo);
        }
        c1221010hlo.LJIIIIZZ("to_report_rec_user_ids", "");
    }

    public final void LIZLLL() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        HashMap<String, C1221010hlo> map = C1354080lER.LIZ;
        C1221010hlo c1221010hlo = map.get("rec_user");
        if (c1221010hlo == null) {
            c1221010hlo = new C1221010hlo(applicationContext.getApplicationContext(), "rec_user");
            map.put("rec_user", c1221010hlo);
        }
        c1221010hlo.LJIIIIZZ("to_report_rec_user_ids", LIZJ());
    }

    public final String LIZJ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        HashMap<String, C1221010hlo> map = C1354080lER.LIZ;
        C1221010hlo c1221010hlo = map.get("rec_user");
        if (c1221010hlo == null) {
            c1221010hlo = new C1221010hlo(applicationContext.getApplicationContext(), "rec_user");
            map.put("rec_user", c1221010hlo);
        }
        String strLIZJ = c1221010hlo.LIZJ("to_report_rec_user_ids", "");
        if (this.LIZIZ != null && ((ArrayList) this.LIZIZ).size() != 0) {
            StringBuilder sb = new StringBuilder();
            if (!strLIZJ.isEmpty()) {
                sb.append(strLIZJ);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            Context applicationContext2 = appContextManager.getApplicationContext();
            C1221010hlo c1221010hlo2 = map.get("rec_user");
            if (c1221010hlo2 == null) {
                c1221010hlo2 = new C1221010hlo(applicationContext2.getApplicationContext(), "rec_user");
                map.put("rec_user", c1221010hlo2);
            }
            if (!c1221010hlo2.LIZJ("to_report_rec_user_ids", "").isEmpty()) {
                Context applicationContext3 = appContextManager.getApplicationContext();
                C1221010hlo c1221010hlo3 = map.get("rec_user");
                if (c1221010hlo3 == null) {
                    c1221010hlo3 = new C1221010hlo(applicationContext3.getApplicationContext(), "rec_user");
                    map.put("rec_user", c1221010hlo3);
                }
                for (Object obj : Arrays.asList(c1221010hlo3.LIZJ("to_report_rec_user_ids", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP))) {
                    if (((ArrayList) this.LIZIZ).contains(obj)) {
                        ((ArrayList) this.LIZIZ).remove(obj);
                    }
                }
            }
            ArrayList arrayList = new ArrayList(this.LIZIZ);
            for (int i = 0; i < arrayList.size(); i++) {
                sb.append((String) arrayList.get(i));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            String string = sb.toString();
            if (string.endsWith(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                return string.substring(0, string.length() - 1);
            }
            return string;
        }
        return strLIZJ;
    }

    public final void LIZ(int i, String str) {
        if (this.LIZ == null) {
            this.LIZ = new ArrayList();
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new ArrayList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (!this.LIZ.contains(strRelease)) {
            this.LIZIZ.add(strRelease);
            this.LIZ.add(strRelease);
        }
    }
}
