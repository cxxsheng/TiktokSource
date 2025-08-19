package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21654119i4 {
    public int LIZ;
    public int LIZIZ;
    public JSONArray LIZJ;
    public JSONArray LIZLLL;
    public final List<AbstractC21667619kF> LJ = new ArrayList();

    public final boolean LIZ(C21651719hg c21651719hg, String str, JSONObject jSONObject) {
        Set<String> set;
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            AbstractC21667619kF abstractC21667619kF = (AbstractC21667619kF) it.next();
            abstractC21667619kF.getClass();
            if (!TextUtils.isEmpty(str) && (((set = abstractC21667619kF.LIZIZ) != null && set.contains(str)) || (jSONObject != null && abstractC21667619kF.LIZIZ(str, jSONObject)))) {
                return abstractC21667619kF.LIZJ(c21651719hg);
            }
        }
        return false;
    }

    public final boolean LIZIZ(InterfaceC21672719l4 interfaceC21672719l4, String str, JSONObject jSONObject) {
        Set<String> set;
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            AbstractC21667619kF abstractC21667619kF = (AbstractC21667619kF) it.next();
            abstractC21667619kF.getClass();
            if (!TextUtils.isEmpty(str) && (((set = abstractC21667619kF.LIZIZ) != null && set.contains(str)) || (jSONObject != null && abstractC21667619kF.LIZIZ(str, jSONObject)))) {
                if (abstractC21667619kF instanceof C21670619kj) {
                    return false;
                }
                return abstractC21667619kF.LIZJ(interfaceC21672719l4);
            }
        }
        return false;
    }
}
