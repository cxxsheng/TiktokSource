package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card.C1CardMonitorPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0tvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688280tvT extends C2Card implements C0MES, InterfaceC1688340tvZ, InterfaceC1687100ttZ {
    public final /* synthetic */ C1688230tvO n = new C1688130tvE() { // from class: X.0tvO
        @Override // X.C1688130tvE, X.InterfaceC1688340tvZ
        public final String LIZ(Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            return aweme.getDesc();
        }
    };
    public final /* synthetic */ C1687020ttR o = new C1687020ttR();

    @Override // X.InterfaceC1687100ttZ
    public final boolean LJ() {
        this.o.getClass();
        return false;
    }

    @Override // X.InterfaceC1688340tvZ
    public final boolean LJFF() {
        getClass();
        return true;
    }

    @Override // X.InterfaceC1687100ttZ
    public final AbstractC2204171B8i LJI() {
        this.o.getClass();
        return null;
    }

    @Override // X.InterfaceC1687100ttZ
    public final C2226908hE LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.o.LJII(aweme);
    }

    @Override // X.InterfaceC1688340tvZ
    public final Float LJIIIZ() {
        return LJIIIZ();
    }

    @Override // X.InterfaceC1687100ttZ
    public final void LJIIJ() {
        this.o.getClass();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final float LJJIJIL() {
        return 0.49f;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final float LJJIJLIJ() {
        return 0.51f;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687090ttY.class), Integer.valueOf(R.id.bnh)));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1687090ttY(this));
        C1685680trH.LIZ(new C1688070tv8(), arrayList, LocalTest.get().isMLChannelDebugOpen());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new C1688380tvd(this), new C0M4J(true), new C1700660uFR(), new C1688420tvh(), new C1688300tvV(this), new C1CardMonitorPresenter()});
    }

    @Override // X.InterfaceC1688340tvZ
    public final String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        getClass();
        return aweme.getDesc();
    }

    @Override // X.InterfaceC1687100ttZ
    public final Map<String, Object> LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.o.getClass();
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1687100ttZ
    public final Pair<Integer, Integer> LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.o.getClass();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!MLChannelFirstBannerUtils.LJIIJJI(aweme) || (MLChannelFirstBannerUtils.LJIIJJI(aweme) && MLVBannerListExp.LIZJ())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1688340tvZ
    public final void LIZLLL(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        getClass();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        MLChannelFirstBannerUtils.LIZIZ("banner_big_card_has_created", "new_arc");
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d25c4);
    }
}
