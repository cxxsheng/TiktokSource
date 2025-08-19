package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0i8Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235030i8Q {
    public final C1235040i8R LIZ = new C1235040i8R();
    public final C1235060i8T LIZIZ = new Object() { // from class: X.0i8T
    };

    public final C2059807vN LIZ(C1235020i8P c1235020i8P) {
        C5748025v c5748025v;
        LinkedHashSet linkedHashSet;
        Map<String, String> mapLIZ;
        Map<String, C5748025v> map;
        getClass();
        C1235040i8R c1235040i8R = this.LIZ;
        c1235040i8R.getClass();
        String strLIZLLL = c1235020i8P.LIZLLL();
        String strLIZJ = c1235020i8P.LIZJ();
        Map<String, ? extends Map<String, C5748025v>> map2 = c1235040i8R.LIZ;
        List<String> listLIZIZ = null;
        if (map2 != null && (map = map2.get(strLIZLLL)) != null) {
            c5748025v = map.get(strLIZJ);
        } else {
            c5748025v = null;
        }
        String strLJ = c1235020i8P.LJ();
        if (strLJ != null && !TextUtils.isEmpty(strLJ)) {
            linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(strLJ);
        } else {
            linkedHashSet = null;
        }
        if (c5748025v != null && (mapLIZ = c5748025v.LIZ()) != null && (!mapLIZ.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("event_type", c1235020i8P.LIZLLL());
            linkedHashMap.put("event_name", c1235020i8P.LIZJ());
            linkedHashMap.put("event_params", c1235020i8P.LJFF());
            for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                try {
                    String key = entry.getKey();
                    if (SecRulerAdapter.LIZJ.LIZ(entry.getValue(), linkedHashMap)) {
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet();
                        }
                        linkedHashSet.add(key);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.lab.RulerParser", "loo2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        if (linkedHashSet == null) {
            return null;
        }
        if (c5748025v != null) {
            listLIZIZ = c5748025v.LIZIZ();
        }
        return new C2059807vN(listLIZIZ, linkedHashSet);
    }
}
