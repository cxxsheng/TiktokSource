package X;

import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0q0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537720q0d {
    public static final /* synthetic */ int LIZ = 0;

    public static C1537710q0c LIZ(String str) {
        boolean z;
        C1537730q0e c1537730q0eLIZ = AnnieConfigSettingKeys.ANNIE_PREFETCH_RES_MODE.LIZ();
        int iLIZ = c1537730q0eLIZ.LIZ();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z || iLIZ == 1) {
            return null;
        }
        Map<String, C1537710q0c> mapLIZIZ = c1537730q0eLIZ.LIZIZ();
        Iterator<T> it = mapLIZIZ.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) next, false, 2, (Object) null)) {
                obj = next;
                break;
            }
        }
        return mapLIZIZ.get(obj);
    }
}
