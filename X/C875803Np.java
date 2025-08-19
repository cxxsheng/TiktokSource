package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C875803Np extends AbstractC875903Nq implements InterfaceC875503Nm {
    public static final C875803Np e = new C875803Np();
    public final String b = "playlet";
    public int c;
    public final List<Long> d;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return "playlet_insert_ad_watch_count";
    }

    @Override // X.AbstractC875903Nq
    public final String LJIIIZ() {
        return this.b;
    }

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return new C8151030g();
    }

    public C875803Np() {
        Object objLIZ = C414990G8w.LIZ("playlet_insert_ad_watch_count");
        if (objLIZ != null && (objLIZ instanceof Integer)) {
            this.c = ((Number) objLIZ).intValue();
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Ns
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C875803Np c875803Np = this.a;
                    c875803Np.a.LIZ(Integer.valueOf(c875803Np.c));
                }
            });
        }
        this.d = new ArrayList();
    }

    @Override // X.InterfaceC875503Nm
    public final void LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ((ArrayList) this.d).add(-1L);
    }

    public final void LJIIJJI(long j) {
        if (!this.d.isEmpty()) {
            ((ArrayList) this.d).set(((ArrayList) r2).size() - 1, Long.valueOf(j));
        }
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Long l = (Long) CollectionsKt___CollectionsKt.lastOrNull((List) this.d);
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0 && System.currentTimeMillis() - jLongValue < 1000) {
                int i = this.c + 1;
                this.c = i;
                LJIIJ(Integer.valueOf(i), enterFrom);
                Keva keva = C414990G8w.LIZ;
                C414990G8w.LIZIZ(Integer.valueOf(this.c), this.b, "playlet_insert_ad_watch_count");
            }
        }
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.d);
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC875503Nm
    public final void LJJIII(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Long l = (Long) CollectionsKt___CollectionsKt.lastOrNull((List) this.d);
        if (l != null) {
            long jLongValue = l.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            if (jLongValue > 0 && jCurrentTimeMillis >= 1000) {
                int i = this.c + 1;
                this.c = i;
                LJIIJ(Integer.valueOf(i), enterFrom);
                Keva keva = C414990G8w.LIZ;
                C414990G8w.LIZIZ(Integer.valueOf(this.c), this.b, "playlet_insert_ad_watch_count");
            }
            LJIIJJI(-1L);
            if (aweme.isAd()) {
                LJIIJJI(System.currentTimeMillis());
            }
        }
    }
}
