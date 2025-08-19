package X;

import com.bytedance.ies.popviewmanager.CPopViewManagerTask;
import com.bytedance.ies.popviewmanager.DynamicPopView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.Trigger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.SortedMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12a2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19820712a2 implements C11DC {
    public CallbackRunnable _d_p;
    public final C112J a;
    public final Trigger b;
    public final long c;
    public final int d;
    public final Function1<List<DynamicPopView>, SortedMap<Integer, List<C19820912a4>>> e;
    public final boolean f;
    public volatile CPopViewManagerTask g;
    public volatile boolean h;
    public volatile boolean i;

    @Override // X.C11DC
    public final void PM() {
    }

    @Override // X.C11DC
    public final Trigger getTrigger() {
        return this.b;
    }

    @Override // X.C11DC
    public final List<String> JC() {
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            return cPopViewManagerTask.JC();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C11DC
    public final long Tm() {
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            return cPopViewManagerTask.r.LIZJ;
        }
        return -1L;
    }

    @Override // X.C11DC
    public final List<Pair<C11DT, WeakReference<C112J>>> Xv() {
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            return cPopViewManagerTask.Xv();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C11DC
    public final List<C11DT> Zo() {
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            return cPopViewManagerTask.Zo();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C11DC
    public final C548940LYb fJ() {
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            return cPopViewManagerTask.fJ();
        }
        return null;
    }

    @Override // X.C11DC
    public final boolean isRunning() {
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            return cPopViewManagerTask.isRunning();
        }
        if (!this.i) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PopViewManager.LIZ.getClass();
        if (PopViewManager.LIZIZ().LJJIII) {
            LIZ();
            CPopViewManagerTask cPopViewManagerTask = this.g;
            if (cPopViewManagerTask != null) {
                cPopViewManagerTask.run();
                return;
            }
            return;
        }
        PopViewManager.LIZIZ().LJFF.execute(new Runnable() { // from class: X.12aG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
                CPopViewManagerTask cPopViewManagerTask2 = this.a.g;
                if (cPopViewManagerTask2 != null) {
                    cPopViewManagerTask2.run();
                }
            }
        });
    }

    public final void LIZ() {
        if (!this.h && !this.i) {
            synchronized (this) {
                if (!this.h && !this.i) {
                    List<DynamicPopView> listLJFF = PopViewManagerDelegate.LIZ.LJFF(this.b);
                    C112J c112j = this.a;
                    Trigger trigger = this.b;
                    SortedMap<Integer, List<C19820912a4>> sortedMapInvoke = this.e.invoke(listLJFF);
                    long j = this.c;
                    int i = this.d;
                    boolean z = this.f;
                    C19527511Li.LIZ(AFLambdaS337S0000000_39.get$arr$(269));
                    this.g = new CPopViewManagerTask(c112j, trigger, sortedMapInvoke, j, i, z);
                    this.h = true;
                }
            }
        }
    }

    @Override // X.C11DC
    public final void Hh(String registryId) {
        Intrinsics.checkNotNullParameter(registryId, "registryId");
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            cPopViewManagerTask.Hh(registryId);
        }
    }

    @Override // X.C11DC
    public final void aG(AbstractC19822712aM dismissReason) {
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            cPopViewManagerTask.aG(dismissReason);
        }
    }

    @Override // X.C11DC
    public final void T8(AbstractC19822712aM reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.i) {
            return;
        }
        synchronized (this) {
            this.i = true;
        }
        CPopViewManagerTask cPopViewManagerTask = this.g;
        if (cPopViewManagerTask != null) {
            cPopViewManagerTask.T8(reason);
        }
    }

    public C19820712a2(C112J context, Trigger trigger, long j, int i, Function1 createSortedMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(createSortedMap, "createSortedMap");
        this.a = context;
        this.b = trigger;
        this.c = j;
        this.d = i;
        this.e = createSortedMap;
        this.f = false;
    }
}
