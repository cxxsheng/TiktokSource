package X;

import Y.ACallableS389S0100000_1;
import android.content.Context;
import bolts.Task;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203901B7h {
    public final C2Feed LIZ;
    public final Context LIZIZ;
    public final LinkedHashMap<Integer, AbsCard> LIZJ;
    public final LinkedHashMap<Integer, AbsCard> LIZLLL;

    public final void LIZ(AbsCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        C1B7U.LIZ.getClass();
        int iLIZ = C1B7U.LIZ(card);
        card.setC2Feed(this.LIZ);
        this.LIZJ.put(Integer.valueOf(iLIZ), card);
        card.onCardAdded();
    }

    public final AbsCard LIZIZ(int i) {
        AbsCard c1b9w = this.LIZLLL.get(Integer.valueOf(i));
        if (c1b9w == null && (c1b9w = this.LIZJ.get(Integer.valueOf(i))) == null) {
            c1b9w = new C1B9W(this.LIZIZ, false);
        }
        if (Intrinsics.areEqual(c1b9w.getClass(), C1B9W.class)) {
            Task.callInBackground(new ACallableS389S0100000_1(this, 1));
        }
        return c1b9w;
    }

    public final int LIZJ(C2Model c2Model) {
        for (Map.Entry<Integer, AbsCard> entry : this.LIZLLL.entrySet()) {
            if (entry.getValue().isMeetCondition(c2Model)) {
                return entry.getKey().intValue();
            }
        }
        for (Map.Entry<Integer, AbsCard> entry2 : this.LIZJ.entrySet()) {
            if (entry2.getValue().isMeetCondition(c2Model)) {
                return entry2.getKey().intValue();
            }
        }
        return -1;
    }

    public C2203901B7h(Context context, C2Feed feed) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = feed;
        this.LIZIZ = context;
        this.LIZJ = new LinkedHashMap<>();
        this.LIZLLL = new LinkedHashMap<>();
    }
}
