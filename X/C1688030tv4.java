package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLViewLoadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.CardType;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tv4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1688030tv4 extends AbstractC1687980tuz {
    public final /* synthetic */ C1687130ttc p = new C1687130ttc();
    public final /* synthetic */ C1688120tvD q = new C1688120tvD();
    public final String r = CardType.STATIC_NORMAL_VIDEO.getType();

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

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final String LJJIJIIJIL() {
        return this.r;
    }

    @Override // X.InterfaceC1688340tvZ
    public final Float LJIIIZ() {
        this.q.getClass();
        return C1688210tvM.LIZ();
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
    public boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1688430tvi.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    /* renamed from: LJJJ, reason: merged with bridge method [inline-methods] */
    public InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        if (MLViewLoadOpt.LIZ().LIZIZ()) {
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("StaticNormalVideoCardNitaView");
            Context context2 = viewParent.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            View view = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d260b, (Activity) context2, false, 4, null);
            InterfaceC1688460tvl.LIZ.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            return new C1688240tvP(view);
        }
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d260b);
    }
}
