package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.autoplay.AutoPlayPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.CardType;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1688020tv3 extends AbstractC1687980tuz implements InterfaceC2204151B8g {
    public final /* synthetic */ C1687130ttc p = new C1687130ttc();
    public final /* synthetic */ C1688120tvD q = new C1688120tvD();
    public final String r = CardType.AUTO_PLAY_NORMAL_VIDEO.getType();

    @Override // X.InterfaceC1687100ttZ
    public final Map<String, Object> LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.p.LIZIZ(aweme);
    }

    @Override // X.InterfaceC1688340tvZ
    public final void LIZLLL(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.q.LIZLLL(aweme, textView);
    }

    @Override // X.InterfaceC1687100ttZ
    public boolean LJ() {
        this.p.getClass();
        return false;
    }

    @Override // X.InterfaceC1688340tvZ
    public final boolean LJFF() {
        this.q.getClass();
        return true;
    }

    @Override // X.InterfaceC1687100ttZ
    public final AbstractC2204171B8i LJI() {
        this.p.getClass();
        return null;
    }

    @Override // X.InterfaceC1687100ttZ
    public final C2226908hE LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.p.LJII(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public final void LJIIJ() {
        this.p.getClass();
    }

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final String LJJIJIIJIL() {
        return this.r;
    }

    @Override // X.InterfaceC1688340tvZ
    public final Float LJIIIZ() {
        this.q.getClass();
        return C1688210tvM.LIZ();
    }

    @Override // X.AbstractC1687980tuz, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
        mutableList.add(new AutoPlayPresenter(this));
        return mutableList;
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC1688340tvZ
    public final String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.q.getClass();
        return CardUIUtilsKt.LJIIIZ(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public final Pair<Integer, Integer> LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.p.getClass();
        return AnonymousClass0976.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1688430tvi.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    /* renamed from: LJJJ, reason: merged with bridge method [inline-methods] */
    public InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d25c1);
    }
}
