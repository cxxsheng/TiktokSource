package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0EUO, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUO extends C0EU1 {
    public final C0EUO LIZ = null;
    public final Map<String, C0ETN> LIZIZ = new LinkedHashMap();
    public final List<Pair<List<String>, C0ETN>> LIZJ = new ArrayList();

    public final <S extends C0ETN> C0ETN LIZ(String str, KClass<S> kClass) {
        C0EUO c0euo = this.LIZ;
        if (c0euo == null) {
            c0euo = this;
        }
        C0ETN c0etn = (C0ETN) ((LinkedHashMap) c0euo.LIZIZ).get(str);
        if (c0etn != null) {
            return c0etn;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            List list = (List) pair.getFirst();
            C0ETN c0etn2 = (C0ETN) pair.getSecond();
            if (AnonymousClass0251.LIZ(arrayList, list) && kClass.isInstance(c0etn2)) {
                return c0etn2;
            }
        }
        return null;
    }
}
