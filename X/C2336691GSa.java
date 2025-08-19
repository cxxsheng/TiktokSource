package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.poi.virgo.TaskStatusAction;
import com.ss.android.ugc.aweme.poi.virgo.model.Scheduled;
import com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl;
import com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336691GSa extends C2336701GSb {
    public final String LJFF;
    public final Scheduled LJI;
    public final C1GSY LJII;
    public final C20300514Oq LJIIIIZZ;
    public final C20300514Oq LJIIIZ;
    public final int LJIIJ;
    public final long LJIIJJI;
    public final long LJIIL;
    public final C20300514Oq LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;
    public final Map<String, Object> LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final long LIZ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final long LIZJ() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final Map<String, Object> extra() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final int priority() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final boolean sticky() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final C20300514Oq LIZIZ() {
        C20300514Oq c20300514Oq = this.LJIIIZ;
        if (c20300514Oq == null) {
            return C2336741GSf.LIZIZ;
        }
        return c20300514Oq;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final C20300514Oq LIZLLL() {
        C20300514Oq c20300514Oq = this.LJIILIIL;
        if (c20300514Oq == null) {
            return C2336741GSf.LIZIZ;
        }
        return c20300514Oq;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final C20300514Oq LJFF() {
        C20300514Oq c20300514Oq = this.LJIIIIZZ;
        if (c20300514Oq == null) {
            return C2336741GSf.LIZIZ;
        }
        return c20300514Oq;
    }

    @Override // com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC2336721GSd
    public final Scheduled LJIIIIZZ() {
        Scheduled scheduled = this.LJI;
        if (scheduled == null) {
            return Scheduled.SYNC_MAIN;
        }
        return scheduled;
    }

    @Override // X.InterfaceC2336721GSd
    public final String key() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("virgo_");
        sb.append(this.LJFF);
        sb.append('_');
        sb.append(this.LJII.key());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2336721GSd
    public final InterfaceC2336751GSg LJI(final Map<String, ? extends Object> map) {
        return new InterfaceC2336751GSg() { // from class: X.1GSZ
            @Override // X.InterfaceC2336751GSg
            public final void run() {
                C1GSY c1gsy = this.LIZ.LJII;
                Map<String, Object> map2 = map;
                c1gsy.getClass();
                new C1GSX(c1gsy, map2).run();
            }
        };
    }

    @Override // X.C2336701GSb, com.ss.android.ugc.aweme.virgo.tasker.tasks.AbsSimpleTask, X.InterfaceC513320Jxv
    public final void LJ(TaskStatusAction action, Map<String, Object> map) {
        Object obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == TaskStatusAction.DISCARD) {
            Object obj2 = null;
            if (map != null) {
                obj = map.get("discard_tag");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                obj2 = obj;
            }
            if (!Intrinsics.areEqual(obj2, "discard_by_remove_api")) {
                boolean zAreEqual = Intrinsics.areEqual(obj2, "discard_by_invalid_section");
                final C2336691GSa c2336691GSa = new C2336691GSa(this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL);
                if (!TaskManagerImpl.LIZIZ(c2336691GSa)) {
                    TaskManagerImpl.LIZLLL(key());
                    TaskManagerImpl.LIZIZ(c2336691GSa);
                }
                if (!zAreEqual) {
                    c2336691GSa.LJ = this.LJ;
                    ThreadUtils.LIZIZ(new Runnable(c2336691GSa) { // from class: X.1GSk
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ AbsSimpleTask a;

                        {
                            this.a = c2336691GSa;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.a.LIZ.getValue() != this.status().getValue()) {
                                this.a.LIZ.setValue(this.status().getValue());
                                this.a.LIZIZ = this.LJII();
                            }
                        }
                    });
                }
            }
        }
        super.LJ(action, map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2336691GSa(String strategyId, Scheduled scheduled, C1GSY unitTask, C20300514Oq c20300514Oq, C20300514Oq c20300514Oq2, int i, long j, long j2, C20300514Oq c20300514Oq3, int i2, boolean z, Map<String, Object> map) {
        super(unitTask, i2);
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(unitTask, "unitTask");
        this.LJFF = strategyId;
        this.LJI = scheduled;
        this.LJII = unitTask;
        this.LJIIIIZZ = c20300514Oq;
        this.LJIIIZ = c20300514Oq2;
        this.LJIIJ = i;
        this.LJIIJJI = j;
        this.LJIIL = j2;
        this.LJIILIIL = c20300514Oq3;
        this.LJIILJJIL = i2;
        this.LJIILL = z;
        this.LJIILLIIL = map;
    }
}
