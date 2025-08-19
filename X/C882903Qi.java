package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C882903Qi extends C880503Pk {
    public boolean LIZ = true;
    public final C885203Rf LIZIZ = new PacKTiming() { // from class: X.03Rf
        public final int LIZIZ = 4;

        @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
        public final int LIZ() {
            return this.LIZIZ;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
        public final void LIZLLL(String str) {
            Iterator it = ((HashSet) this.LIZ.getValue()).iterator();
            while (it.hasNext()) {
                C03RW.LIZ((String) it.next());
            }
        }
    };

    @Override // X.C880503Pk, X.C03I9
    public final void LIZLLL(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PacKTiming.LIZJ(this.LIZIZ);
    }

    @Override // X.C03I9
    public final void LJ(String tab, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.LIZ) {
            this.LIZ = false;
        } else {
            PacKTiming.LIZJ(this.LIZIZ);
        }
    }
}
