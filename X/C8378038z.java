package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.038z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8378038z {
    public static final Map<String, Map<String, String>> LIZ = new LinkedHashMap();
    public static Map<String, Map<String, String>> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(AnonymousClass0390 anonymousClass0390) {
        if (anonymousClass0390.LIZ()) {
            for (C8377038y c8377038y : anonymousClass0390.LIZIZ()) {
                List<String> listLIZ = c8377038y.LIZ();
                if (listLIZ != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        LIZ.put(it.next(), c8377038y.LIZJ());
                    }
                }
            }
        }
    }
}
