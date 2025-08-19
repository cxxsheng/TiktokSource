package X;

import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.register.InfiniActivityEventListenerList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0GmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429640GmF {
    public final Map<Class<? extends InterfaceC429660GmH>, InterfaceC429620GmD<InterfaceC429660GmH>> LIZ;

    public C429640GmF() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C429640GmF(Object obj) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.LIZ.put(it.next(), new InfiniActivityEventListenerList());
        }
    }
}
