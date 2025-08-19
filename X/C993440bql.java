package X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993440bql {
    public final C992610bpQ LIZ;
    public final String LIZIZ;
    public final HashMap<String, LinkedList<Map<String, String>>> LIZJ;

    public C993440bql(C992610bpQ dslContext) {
        Intrinsics.checkNotNullParameter(dslContext, "dslContext");
        this.LIZ = dslContext;
        this.LIZIZ = "common";
        this.LIZJ = new HashMap<>();
    }

    public final boolean LIZ(String str, Map<String, String> map) {
        LinkedList<Map<String, String>> linkedList;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && map != null && !map.isEmpty() && (linkedList = this.LIZJ.get(str)) != null) {
            Iterator<Map<String, String>> it = linkedList.iterator();
            while (it.hasNext()) {
                if (it.next().equals(map)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void LIZIZ(String eventName, Map<String, String> unique) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(unique, "unique");
        if (this.LIZJ.get(eventName) == null) {
            this.LIZJ.put(eventName, new LinkedList<>());
        }
        LinkedList<Map<String, String>> linkedList = this.LIZJ.get(eventName);
        if (linkedList != null) {
            linkedList.add(unique);
        }
    }
}
