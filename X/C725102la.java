package X;

import android.text.TextUtils;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.model.RuleModel;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.02la, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C725102la {
    public final HashMap<Object, C1GIA> LIZ = new HashMap<>();
    public final HashMap<Object, C725502le> LIZIZ = new HashMap<>();
    public final ArrayList<C1GIC> LIZJ = new ArrayList<>();
    public final ArrayList<C1GI9> LIZLLL = new ArrayList<>();
    public final ArrayList<RuleModel> LJ = new ArrayList<>();
    public final ArrayList<C725502le> LJFF = new ArrayList<>();
    public final HashMap<String, C1GIB> LJI = new HashMap<>();

    public final C1GIA LIZ(Object obj) {
        C1GIA c1gia = this.LIZ.get(obj);
        if (c1gia == null) {
            C725602lf c725602lf = new C725602lf(obj);
            this.LIZ.put(obj, c725602lf);
            return c725602lf;
        }
        return c1gia;
    }

    public final C1GIC LIZIZ(String str) {
        Iterator<C1GIC> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            C1GIC next = it.next();
            if (TextUtils.equals(next.LIZJ, str)) {
                return next;
            }
        }
        C1GIC c1gic = new C1GIC(str);
        this.LIZJ.add(c1gic);
        return c1gic;
    }

    public final List<Object> LIZJ(Map<String, Object> map, C02AP c02ap, boolean z, Map<String, Func> map2) {
        JsonElement jsonElement;
        C1GI8 c1gi8 = new C1GI8(map, c02ap, z);
        Iterator<C725502le> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(c1gi8);
        }
        Iterator<C1GIC> it2 = this.LIZJ.iterator();
        while (it2.hasNext()) {
            it2.next().LIZJ(c1gi8);
        }
        c1gi8.LIZLLL = true;
        Iterator<C1GI9> it3 = this.LIZLLL.iterator();
        while (it3.hasNext()) {
            it3.next().LIZJ(c1gi8);
        }
        if (this.LJ.size() > 0) {
            C722102l6 c722102l6LIZ = C718102kS.LIZ(this.LJ, z, map, map2);
            c02ap.LIZ.putAll(c722102l6LIZ.LJII);
            if (c722102l6LIZ.LIZLLL == 0) {
                Iterator<C722402l9> it4 = c722102l6LIZ.LJIIIZ.iterator();
                while (it4.hasNext()) {
                    C722402l9 next = it4.next();
                    if (next.LIZ == 0 && (jsonElement = next.LJ) != null) {
                        String string = jsonElement.toString();
                        C725502le c725502le = this.LIZIZ.get(string);
                        if (c725502le == null) {
                            c725502le = new C725502le(jsonElement);
                            this.LIZIZ.put(string, c725502le);
                        }
                        c725502le.LIZJ(c1gi8);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            if (c1gi8.LJ.size() > 0) {
                arrayList.add(c1gi8.LJ.first().LIZJ);
            }
        } else {
            Iterator<C725502le> it5 = c1gi8.LJ.iterator();
            while (it5.hasNext()) {
                arrayList.add(it5.next().LIZJ);
            }
        }
        return arrayList;
    }
}
