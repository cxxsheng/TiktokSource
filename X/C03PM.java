package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03PM, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PM implements C03I9 {
    public Aweme LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public final C03PA LJI;
    public final C03PO LJII;
    public final C03PT LJIIIIZZ;
    public final C879703Pc LJIIIZ;
    public final C03PL LJIIJ;

    @Override // X.C03I9
    public final void LIZLLL(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public C03PM() {
        C03QH c03qh = new C03QH() { // from class: X.0376
        };
        this.LJI = new C03PA(c03qh);
        this.LJII = new C03PO(c03qh);
        this.LJIIIIZZ = new C03PT(c03qh);
        this.LJIIIZ = new C879703Pc(c03qh);
        this.LJIIJ = new C03PL(c03qh);
    }

    public final boolean LJFF(Aweme aweme) {
        String aid;
        final Aweme aweme2;
        Aweme aweme3 = this.LIZ;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.equals(aid, aweme.getAid())) {
            if (this.LIZLLL > 0) {
                this.LJ += System.currentTimeMillis() - this.LIZLLL;
                this.LIZLLL = 0L;
            }
            final long j = this.LJ;
            final long j2 = this.LJFF;
            final String str = this.LIZIZ;
            if (str != null && (aweme2 = this.LIZ) != null) {
                final String str2 = this.LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                SequenceWorkThread.LIZ(new Runnable() { // from class: X.03PN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJI.LJIIIZ(aweme2, Long.valueOf(j), str);
                        this.a.LJII.LJIIIZ(aweme2, Long.valueOf(j2), str);
                        this.a.LJIIIZ.LJIIIZ(aweme2, j, str);
                        this.a.LJIIJ.LJIIIZ(aweme2, str2, str);
                        this.a.LJIIIIZZ.LJIIIZ(aweme2, 1, str);
                    }
                });
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.C03I9
    public final void LIZ(Aweme aweme, String tab) {
        String aid;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme2 = this.LIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, aweme.getAid()) && this.LIZLLL > 0) {
            this.LJ += System.currentTimeMillis() - this.LIZLLL;
            this.LIZLLL = 0L;
        }
    }

    @Override // X.C03I9
    public final void LIZIZ(Aweme aweme, String tab, String str) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJFF(aweme);
        LJI(aweme, tab, str);
    }

    @Override // X.C03I9
    public final void LIZJ(Aweme aweme, String tab, String str) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJFF(aweme)) {
            LJI(aweme, tab, str);
        } else {
            this.LIZLLL = System.currentTimeMillis();
        }
    }

    @Override // X.C03I9
    public final void LJ(final String tab, final Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03PP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ.LJIIIZ(aweme, 0, tab);
            }
        });
        LJFF(aweme);
        LJI(aweme, tab, str);
    }

    public final void LJI(Aweme aweme, String str, String str2) {
        this.LIZIZ = str;
        this.LIZ = aweme;
        this.LIZJ = str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZLLL = jCurrentTimeMillis;
        this.LJ = 0L;
        this.LJFF = jCurrentTimeMillis;
    }
}
