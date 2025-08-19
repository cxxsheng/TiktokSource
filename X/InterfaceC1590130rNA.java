package X;

import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils.PriorityMessageStrategy;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0rNA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1590130rNA {
    AbstractC1587520rIx<?> LIZIZ(Function1<? super AbstractC1587520rIx<?>, Boolean> function1);

    AbstractC1587520rIx<?> LIZJ(PriorityMessageStrategy priorityMessageStrategy, boolean z);

    void LIZLLL(int i, AbstractC1587520rIx<?> abstractC1587520rIx, Function2<? super AbstractC1587520rIx<?>, ? super List<? extends AbstractC1587520rIx<?>>, Unit> function2);

    List<AbstractC1587520rIx<?>> LJ(Function1<? super AbstractC1587520rIx<?>, Boolean> function1);

    List<AbstractC1587520rIx<?>> LJFF(Function1<? super AbstractC1587520rIx<?>, Boolean> function1);

    void clear();

    int size();
}
