package X;

import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedArraySet;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.1B8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204161B8h implements IDispatcher {
    public final RenamedArrayMap<KClass<?>, RenamedArraySet<InterfaceC2204201B8l<?>>> a = new RenamedArrayMap<>();

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher
    public final <I extends InterfaceC534800KrT> void M70(I event, IDispatcher.EventType eventType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        RenamedArraySet<InterfaceC2204201B8l<?>> renamedArraySet = this.a.get(Reflection.getOrCreateKotlinClass(event.getClass()));
        if (renamedArraySet != null && !renamedArraySet.isEmpty()) {
            Iterator<InterfaceC2204201B8l<?>> it = renamedArraySet.iterator();
            while (it.hasNext()) {
                InterfaceC2204201B8l<?> next = it.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.dispatcher.C2CardEventConsumer<I of com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.dispatcher.C2CardEventDispatcher.dispatch>");
                next.onEvent(event);
            }
        }
    }
}
