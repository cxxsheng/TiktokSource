package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644350P9a {
    public final Map<Class<? extends InterfaceC644360P9b>, List<InterfaceC644360P9b>> LIZ;

    public final <T extends InterfaceC644360P9b> List<T> LIZ(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Object obj = ((LinkedHashMap) this.LIZ).get(c);
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public C644350P9a(List<? extends InterfaceC644360P9b> actionListenerList) {
        Intrinsics.checkNotNullParameter(actionListenerList, "actionListenerList");
        this.LIZ = new LinkedHashMap();
        for (InterfaceC644360P9b interfaceC644360P9b : actionListenerList) {
            Iterator it = ArrayIteratorKt.iterator(interfaceC644360P9b.getClass().getInterfaces());
            while (it.hasNext()) {
                Class<? extends InterfaceC644360P9b> cls = (Class) it.next();
                if (InterfaceC644360P9b.class.isAssignableFrom(cls) && !Intrinsics.areEqual(InterfaceC644360P9b.class, cls)) {
                    List<InterfaceC644360P9b> arrayList = this.LIZ.get(cls);
                    arrayList = arrayList == null ? new ArrayList<>() : arrayList;
                    arrayList.add(interfaceC644360P9b);
                    Map<Class<? extends InterfaceC644360P9b>, List<InterfaceC644360P9b>> map = this.LIZ;
                    Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.comment.listener.action.CommentActionListener>");
                    map.put(cls, arrayList);
                }
            }
        }
    }
}
