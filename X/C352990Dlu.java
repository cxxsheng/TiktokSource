package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Dlu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352990Dlu {
    public C353100Dm5 LIZ = new C353100Dm5(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    public final Map<String, Boolean> LIZIZ = new LinkedHashMap();
    public final AtomicLong LIZJ = new AtomicLong(0);
    public long LIZLLL;
    public C351390DjK LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        Iterator it = ((LinkedHashMap) this.LIZIZ).keySet().iterator();
        while (it.hasNext()) {
            this.LIZIZ.put(it.next(), Boolean.FALSE);
        }
    }

    public final C353170DmC LIZ() {
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                return new C353170DmC(true, (String) entry.getKey());
            }
        }
        return new C353170DmC(false, "");
    }
}
