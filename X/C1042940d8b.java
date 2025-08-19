package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042940d8b {
    public final Map<Class<? extends InterfaceC1042890d8W>, C1042950d8c> LIZ = new LinkedHashMap();

    public final void LIZIZ(AbstractC1042870d8U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1042950d8c c1042950d8c = (C1042950d8c) ((LinkedHashMap) this.LIZ).get(event.getClass());
        if (c1042950d8c != null) {
            c1042950d8c.LIZ = event;
            c1042950d8c.LIZIZ = false;
        }
    }

    public final <T extends InterfaceC1042890d8W> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ;
        Object c1042950d8c = linkedHashMap.get(clazz);
        if (c1042950d8c == null) {
            c1042950d8c = new C1042950d8c(C1042850d8S.LIZ(clazz));
            linkedHashMap.put(clazz, c1042950d8c);
        }
        C1042950d8c c1042950d8c2 = (C1042950d8c) c1042950d8c;
        if (!c1042950d8c2.LIZIZ) {
            c1042950d8c2.LIZIZ = true;
            T t2 = (T) c1042950d8c2.LIZ;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.comment.adapter.base.EventPool.obtain");
            return t2;
        }
        AbstractC1042870d8U abstractC1042870d8ULIZ = C1042850d8S.LIZ(clazz);
        Intrinsics.checkNotNull(abstractC1042870d8ULIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.comment.adapter.base.EventPool.obtain");
        return abstractC1042870d8ULIZ;
    }
}
