package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Hpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457390Hpu {
    public final HashMap<String, String> LIZ = new HashMap<>();
    public final List<Collection<String>> LIZIZ = new ArrayList();

    public final synchronized String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.LIZ.get(str);
    }

    public final synchronized boolean LIZJ(String... strArr) {
        if (strArr.length < 2) {
            return false;
        }
        return LIZIZ(Arrays.asList(strArr));
    }

    public final synchronized boolean LIZIZ(List<String> list) {
        if (list != null) {
            if (list.size() >= 2 && !((ArrayList) this.LIZIZ).isEmpty()) {
                Iterator it = ((ArrayList) this.LIZIZ).iterator();
                while (it.hasNext()) {
                    Collection collection = (Collection) it.next();
                    if (collection != null && collection.size() >= 2 && collection.containsAll(list)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }
}
