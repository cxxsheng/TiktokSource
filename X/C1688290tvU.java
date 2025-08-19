package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.banner.BannerListRoutePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.banner.BannerListShowRecordPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.banner.display.BannerDisplayPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card.C1CardMonitorPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.BannerPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* renamed from: X.0tvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688290tvU extends C2Card implements C0MES, InterfaceC1688350tva, InterfaceC1687100ttZ {
    public final /* synthetic */ C1687020ttR n = new C1687020ttR();

    @Override // X.InterfaceC1687100ttZ
    public final boolean LJ() {
        this.n.getClass();
        return false;
    }

    @Override // X.InterfaceC1687100ttZ
    public final AbstractC2204171B8i LJI() {
        this.n.getClass();
        return null;
    }

    @Override // X.InterfaceC1687100ttZ
    public final C2226908hE LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.n.LJII(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public final void LJIIJ() {
        this.n.getClass();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(C1688370tvc.class), Integer.valueOf(R.id.bnh)));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2Section() { // from class: X.0tvc
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new BannerPresenter());
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                DuxBanner duxBanner = new DuxBanner(context, null, 6, 0);
                duxBanner.setId(R.id.rgd);
                SceneContextHookUtil.setViewInvokePoint(duxBanner, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.banner.BannerSection.generateSectionView()");
                c1688390tve.getClass();
                return C1688390tve.LIZ(duxBanner);
            }
        });
        C1685680trH.LIZ(new C1688070tv8(), arrayList, LocalTest.get().isMLChannelDebugOpen());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new C1CardMonitorPresenter(), new BannerDisplayPresenter(this), new BannerListRoutePresenter(), new BannerListShowRecordPresenter(), new C0M4K(), new AbstractC2204171B8i() { // from class: X.0tvW
            @Override // X.AbstractC2204171B8i
            public final void onCardViewCreated(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                super.onCardViewCreated(itemView);
                FixedRatioFrameLayout fixedRatioFrameLayout = (FixedRatioFrameLayout) findViewById(R.id.bnh);
                if (fixedRatioFrameLayout != null) {
                    fixedRatioFrameLayout.setFixRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
        }});
    }

    @Override // X.InterfaceC1687100ttZ
    public final Map<String, Object> LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.n.getClass();
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1687100ttZ
    public final Pair<Integer, Integer> LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.n.getClass();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (MLChannelFirstBannerUtils.LJIIJJI(aweme) && MLVBannerListExp.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        MLChannelFirstBannerUtils.LIZIZ("banner_big_card_has_created", "new_arc");
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d25c7);
    }
}
