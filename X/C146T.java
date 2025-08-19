package X;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.146T, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C146T implements InterfaceC202552147f {
    public final /* synthetic */ C202522146b LIZ;

    @Override // X.InterfaceC202552147f
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC202552147f
    public final void LJFF() {
    }

    @Override // X.InterfaceC202552147f
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC202552147f
    public final List<Aweme> getAwemeList() {
        return this.LIZ.f.b;
    }

    @Override // X.InterfaceC202552147f
    public final Aweme getCurrentAweme() {
        return this.LIZ.C;
    }

    @Override // X.InterfaceC202552147f
    public final IPlayerManager getPlayerManager() {
        return C20167913ow.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC202552147f
    public final Integer LIZJ() {
        return Integer.valueOf(this.LIZ.z);
    }

    @Override // X.InterfaceC202552147f
    public final int LIZLLL() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
        if (feedShareCommandViewModel != null) {
            return feedShareCommandViewModel.cl1();
        }
        return 0;
    }

    public C146T(C202522146b c202522146b) {
        this.LIZ = c202522146b;
    }

    @Override // X.InterfaceC202552147f
    public final void LJ(String str) {
        this.LIZ.H = str;
    }

    @Override // X.InterfaceC202552147f
    public final Aweme LIZ(Integer num) {
        List<Aweme> list;
        if (num != null && num.intValue() >= 0 && (list = this.LIZ.f.b) != null && !list.isEmpty() && num.intValue() < ((ArrayList) this.LIZ.f.b).size()) {
            return (Aweme) ((ArrayList) this.LIZ.f.b).get(num.intValue());
        }
        return null;
    }

    @Override // X.InterfaceC202552147f
    public final void LJII(final Integer num) {
        num.intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playAwemeOnIndex position: ");
        sb.append(num);
        sb.append(" currentPosition = ");
        sb.append(this.LIZ.z);
        C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        this.LIZ.LJIILIIL().setBackground(ContextCompat.getDrawable(this.LIZ.c, R.drawable.__res_0x7f081f16));
        C202522146b c202522146b = this.LIZ;
        if (c202522146b.w) {
            c202522146b.LJIJJLI(c202522146b.z, num.intValue());
            return;
        }
        HandlerC202524146d handlerC202524146dLJIIJJI = c202522146b.LJIIJJI();
        final C202522146b c202522146b2 = this.LIZ;
        handlerC202524146dLJIIJJI.postDelayed(new Runnable() { // from class: X.146U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C202522146b c202522146b3 = c202522146b2;
                c202522146b3.LJIJJLI(c202522146b3.z, num.intValue());
            }
        }, 800L);
    }

    @Override // X.InterfaceC202552147f
    public final void onPlayStatusChange(boolean z) {
        C202522146b c202522146b = this.LIZ;
        if (c202522146b.D) {
            if (z) {
                Aweme aweme = c202522146b.C;
                if (aweme != null) {
                    C20167913ow.LIZ.LJIIJ(aweme.getVideo());
                    c202522146b.LJFF().setVisibility(8);
                    c202522146b.LJ().setVisibility(0);
                    c202522146b.LJJ();
                    c202522146b.E = false;
                    return;
                }
                return;
            }
            if (c202522146b.C == null) {
                return;
            }
            C20167913ow.LIZ.LJI();
            c202522146b.LJFF().setVisibility(0);
            c202522146b.LJ().setVisibility(8);
            c202522146b.LJJIFFI();
            c202522146b.E = true;
            return;
        }
        if (!(c202522146b.LJIIL().findViewHolderForAdapterPosition(this.LIZ.z) instanceof AbstractC202471144c)) {
            return;
        }
        C202522146b c202522146b2 = this.LIZ;
        c202522146b2.I = !z;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = c202522146b2.LJIIL().findViewHolderForAdapterPosition(c202522146b2.z);
        if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC202471144c) {
            ((AbstractC202471144c) viewHolderFindViewHolderForAdapterPosition).e = c202522146b2.I;
            if (c202522146b2.LJI().getVisibility() == 0) {
                if (c202522146b2.I) {
                    c202522146b2.LJFF().setVisibility(0);
                    c202522146b2.LJ().setVisibility(8);
                } else {
                    c202522146b2.LJFF().setVisibility(8);
                    c202522146b2.LJ().setVisibility(0);
                }
            }
        }
        if (z) {
            Aweme aweme2 = this.LIZ.C;
            if (aweme2 == null) {
                return;
            }
            Set<C146V> set = C202472144d.LIZ;
            Iterator<C146V> it = C202472144d.LIZ.iterator();
            while (it.hasNext()) {
                it.next().C0(aweme2);
            }
            return;
        }
        Aweme aweme3 = this.LIZ.C;
        if (aweme3 == null) {
            return;
        }
        Set<C146V> set2 = C202472144d.LIZ;
        Iterator<C146V> it2 = C202472144d.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().LLZLL(aweme3);
        }
    }
}
