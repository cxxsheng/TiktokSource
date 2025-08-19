package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.03R9, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03R9 {
    public final C885103Re LIZ = new PacKTiming() { // from class: X.03Re
        public final int LIZIZ = 5;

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
}
