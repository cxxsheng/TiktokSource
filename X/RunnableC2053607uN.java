package X;

import com.ss.android.ugc.aweme.closefriends.relation.event.CloseFriendsEventCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.07uN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2053607uN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function1<C117P, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC2053607uN(Function1<? super C117P, Unit> function1) {
        this.a = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Set setEntrySet = ((LinkedHashMap) CloseFriendsEventCenter.LIZIZ).entrySet();
        Function1<C117P, Unit> function1 = this.a;
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            function1.invoke(((Map.Entry) it.next()).getKey());
        }
    }
}
