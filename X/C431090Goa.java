package X;

import com.ss.android.ugc.aweme.album.als.eventDispatch.ActivityEventListenerList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Goa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431090Goa {
    public final Map<Class<? extends InterfaceC676910Qa6>, InterfaceC431100Gob<InterfaceC676910Qa6>> LIZ;

    public C431090Goa() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C431090Goa(Object obj) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.LIZ.put(it.next(), new ActivityEventListenerList());
        }
    }
}
