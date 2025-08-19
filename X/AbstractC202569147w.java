package X;

import X.AnonymousClass1486;
import X.C0G64;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareExtRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.147w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC202569147w<M extends C0G64<?, ?>, T extends AnonymousClass1486<M>> implements InterfaceC202542146v<T> {
    public final C10LS LIZ;
    public InterfaceC202594148v LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC202542146v
    public boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC202542146v
    public void LJ() {
    }

    @Override // X.InterfaceC202542146v
    public final void LJFF(int i, FeedShareExtRequestParams feedShareExtRequestParams) {
    }

    public boolean LJII() {
        return false;
    }

    @Override // X.InterfaceC202542146v
    public boolean LJIIIIZZ() {
        return true;
    }

    public abstract M LJIIL();

    public abstract T LJIILIIL();

    public void LJIILL() {
    }

    public abstract boolean LJIILLIIL(int i, C202556147j c202556147j);

    public abstract boolean LJIIZILJ(int i, C202556147j c202556147j);

    public int LJIIJJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC202542146v
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public T LIZ() {
        return (T) LJIILIIL();
    }

    @Override // X.InterfaceC202542146v
    public boolean LIZIZ() {
        return LJIIL().isHasMore();
    }

    public void LJIJ() {
        this.LIZJ = LJIIJJI();
        InterfaceC202594148v interfaceC202594148v = this.LIZIZ;
        if (interfaceC202594148v != null) {
            interfaceC202594148v.LJIJ(this.LIZJ, TypeIntrinsics.asMutableList(LJIIL().getItems()), LIZIZ());
        }
    }

    @Override // X.InterfaceC202542146v
    public void onDestroyView() {
        int currentIndex = LJIIL().getCurrentIndex();
        if (currentIndex <= -1) {
            currentIndex = 0;
        }
        this.LIZJ = currentIndex;
        this.LIZIZ = null;
        LJIILIIL().unBindView();
    }

    @Override // X.InterfaceC202542146v
    public final void apply() {
        if (!this.LIZLLL) {
            LJIILL();
            if (this.LIZ.LJ instanceof AbstractC1023460cdB) {
                LJIJ();
            }
            this.LIZLLL = true;
        } else {
            LJIJ();
        }
        LJIIL().mIsLoading = false;
    }

    public AbstractC202569147w(C10LS startShareParam) {
        Intrinsics.checkNotNullParameter(startShareParam, "startShareParam");
        this.LIZ = startShareParam;
    }

    @Override // X.InterfaceC202542146v
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        LJIILIIL().LJJJJZ(insertParam.toInsertList, insertParam.position);
    }

    @Override // X.InterfaceC202542146v
    public final void LJIIJ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJIIL().LJIILIIL(i, aweme);
    }

    @Override // X.InterfaceC202542146v
    public void LIZLLL(FeedShareFragmentPanel panel, boolean z) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LJIILIIL().LJJ(panel);
        LJIILIIL().bindModel(LJIIL());
        LJIILIIL().LJJJJL(panel);
        LJIILIIL().LJJJJLI(panel);
        AnonymousClass1486 anonymousClass1486LJIILIIL = LJIILIIL();
        anonymousClass1486LJIILIIL.getClass();
        anonymousClass1486LJIILIIL.a = panel;
        C0G64 c0g64 = (C0G64) LJIILIIL().mModel;
        if (c0g64 != null && !((ArrayList) c0g64.b).contains(panel)) {
            ((ArrayList) c0g64.b).add(panel);
        }
        this.LIZIZ = panel;
    }

    @Override // X.InterfaceC202542146v
    public void LJI(InterfaceC202568147v view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIILIIL().LJJ(view);
        LJIILIIL().bindModel(LJIIL());
        LJIILIIL().LJJJJL(view);
        LJIILIIL().LJJJJLI(view);
        AnonymousClass1486 anonymousClass1486LJIILIIL = LJIILIIL();
        anonymousClass1486LJIILIIL.getClass();
        anonymousClass1486LJIILIIL.a = view;
        C0G64 c0g64 = (C0G64) LJIILIIL().mModel;
        if (c0g64 != null && !((ArrayList) c0g64.b).contains(view)) {
            ((ArrayList) c0g64.b).add(view);
        }
        this.LIZIZ = view;
    }

    @Override // X.InterfaceC202542146v
    public void LJIIIZ(int i, C202556147j c202556147j, boolean z) {
        if (i != 1) {
            if (i == 4) {
                LJIILLIIL(i, c202556147j);
                return;
            }
            return;
        }
        LJIIZILJ(i, c202556147j);
    }
}
