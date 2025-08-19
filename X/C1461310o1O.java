package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.Reason;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.State;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.Type;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o1O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461310o1O {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGravity LIZJ;
    public final C1459130nxs LIZLLL;
    public final C1457080nuZ LJ;
    public final int LJFF;
    public final Function1<View, Unit> LJI;
    public final Function0<Unit> LJII;
    public final C1461300o1N LJIIIIZZ;

    public final void LIZ(AbstractC1456330ntM message) {
        List listListOf;
        State state;
        State state2;
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimLooper add Message ");
        sb.append(message.hashCode());
        FloatWindowDebugLog.LIZIZ("AnimLooper", StringBuilderCache.release(sb));
        C1461300o1N c1461300o1N = this.LJIIIIZZ;
        C1461320o1P c1461320o1P = new C1461320o1P(this.LIZ, message, this.LIZIZ, this.LIZJ, this.LJFF, this.LIZLLL, this.LJI);
        c1461300o1N.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC1461350o1S> it = c1461300o1N.LIZJ.iterator();
        while (it.hasNext()) {
            AbstractC1461350o1S next = it.next();
            if (next.LIZLLL() == Type.STAY_EXTRA && next.LIZ == State.INIT) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC1461350o1S abstractC1461350o1S = (AbstractC1461350o1S) it2.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AnimTaskQueue remove task ");
            sb2.append(abstractC1461350o1S.LIZLLL());
            FloatWindowDebugLog.LIZIZ("AnimTaskQueue", StringBuilderCache.release(sb2));
            InterfaceC1461410o1Y listener = c1461300o1N.LIZ;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) abstractC1461350o1S.LIZJ).remove(listener);
        }
        c1461300o1N.LIZJ.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
        if (c1461320o1P.LJFF.LJ == 0) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1461350o1S[]{c1461320o1P.LIZ(), C1461320o1P.LIZJ(Math.max(100L, c1461320o1P.LJFF.LIZLLL), Type.STAY_MIN), c1461320o1P.LIZIZ()});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1461350o1S[]{c1461320o1P.LIZ(), C1461320o1P.LIZJ(Math.max(100L, c1461320o1P.LJFF.LIZLLL), Type.STAY_MIN), C1461320o1P.LIZJ(Math.max(100L, c1461320o1P.LJFF.LJ), Type.STAY_EXTRA), c1461320o1P.LIZIZ()});
        }
        Iterator it3 = listListOf.iterator();
        while (true) {
            state = null;
            AbstractC1461350o1S last = null;
            if (!it3.hasNext()) {
                break;
            }
            AbstractC1461350o1S abstractC1461350o1S2 = (AbstractC1461350o1S) it3.next();
            if (!c1461300o1N.LIZJ.isEmpty()) {
                last = c1461300o1N.LIZJ.getLast();
            }
            if (last != null && last.LIZLLL() == Type.OUT && abstractC1461350o1S2.LIZLLL() == Type.IN && last.LIZ == State.INIT) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("AnimTaskQueue remove pre task ");
                sb3.append(last.LIZLLL());
                FloatWindowDebugLog.LIZIZ("AnimTaskQueue", StringBuilderCache.release(sb3));
                c1461300o1N.LIZJ.remove(last);
                InterfaceC1461410o1Y listener2 = c1461300o1N.LIZ;
                Intrinsics.checkNotNullParameter(listener2, "listener");
                ((ArrayList) last.LIZJ).remove(listener2);
                C1461340o1R c1461340o1R = new C1461340o1R(last, abstractC1461350o1S2, c1461300o1N.LIZIZ);
                c1461340o1R.LIZ(c1461300o1N.LIZ);
                c1461300o1N.LIZJ.add(c1461340o1R);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("AnimTaskQueue add task ");
                sb4.append(Type.SWITCH);
                FloatWindowDebugLog.LIZIZ("AnimTaskQueue", StringBuilderCache.release(sb4));
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("AnimTaskQueue add task ");
                sb5.append(abstractC1461350o1S2.LIZLLL());
                FloatWindowDebugLog.LIZIZ("AnimTaskQueue", StringBuilderCache.release(sb5));
                abstractC1461350o1S2.LIZ(c1461300o1N.LIZ);
                c1461300o1N.LIZJ.add(abstractC1461350o1S2);
            }
        }
        AbstractC1461350o1S abstractC1461350o1SPeek = this.LJIIIIZZ.LIZJ.peek();
        if (abstractC1461350o1SPeek != null) {
            state2 = abstractC1461350o1SPeek.LIZ;
        } else {
            state2 = null;
        }
        if (state2 == State.INIT) {
            if (abstractC1461350o1SPeek.LIZLLL() == Type.IN) {
                FloatWindowDebugLog.LIZIZ("AnimLooper", "AnimLooper state INIT and type IN , call start");
                abstractC1461350o1SPeek.LIZJ();
                return;
            }
        } else {
            if (abstractC1461350o1SPeek != null) {
            }
            if (state == State.EXECUTING || abstractC1461350o1SPeek.LIZLLL() != Type.STAY_EXTRA) {
            }
            FloatWindowDebugLog.LIZIZ("AnimLooper", "AnimLooper state STAY_EXTRA and type EXECUTING，call cancel");
            abstractC1461350o1SPeek.LIZIZ(Reason.INTERVAL);
            return;
        }
        state = abstractC1461350o1SPeek.LIZ;
        if (state == State.EXECUTING) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0o1Q] */
    public C1461310o1O(Context context, ViewGroup container, ViewGravity gravity, C1459130nxs duration, C1457080nuZ dataContext, int i, Function1<? super View, Unit> checkSafeBorder, Function0<Unit> onEmpty) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(checkSafeBorder, "checkSafeBorder");
        Intrinsics.checkNotNullParameter(onEmpty, "onEmpty");
        this.LIZ = context;
        this.LIZIZ = container;
        this.LIZJ = gravity;
        this.LIZLLL = duration;
        this.LJ = dataContext;
        this.LJFF = i;
        this.LJI = checkSafeBorder;
        this.LJII = onEmpty;
        this.LJIIIIZZ = new C1461300o1N(new InterfaceC1461410o1Y() { // from class: X.0o1Q
            @Override // X.InterfaceC1461410o1Y
            public final void LIZIZ(AbstractC1461350o1S task) {
                Intrinsics.checkNotNullParameter(task, "task");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(task.LIZLLL());
                sb.append(" start");
                FloatWindowDebugLog.LIZIZ("AnimLooper", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1461410o1Y
            public final void LIZ(AbstractC1461350o1S task) {
                Intrinsics.checkNotNullParameter(task, "task");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(task.LIZLLL());
                sb.append(" end");
                FloatWindowDebugLog.LIZIZ("AnimLooper", StringBuilderCache.release(sb));
                if (task.LIZLLL() == Type.IN) {
                    InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1 = this.LIZ.LJ.il1();
                    interfaceC1162204ZtIl1.setValue(Long.valueOf(interfaceC1162204ZtIl1.getValue().longValue() + 1));
                }
                this.LIZ.LJIIIIZZ.LIZJ.poll();
                if (this.LIZ.LJIIIIZZ.LIZJ.isEmpty()) {
                    this.LIZ.LJII.invoke();
                    return;
                }
                AbstractC1461350o1S abstractC1461350o1SPeek = this.LIZ.LJIIIIZZ.LIZJ.peek();
                if (abstractC1461350o1SPeek == null) {
                    return;
                }
                abstractC1461350o1SPeek.LIZJ();
            }
        }, duration);
    }
}
