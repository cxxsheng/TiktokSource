package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.dislike.DislikePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0tvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688270tvS extends C2Card implements InterfaceC1688340tvZ, InterfaceC1687100ttZ {
    public final /* synthetic */ C1688320tvX n = new C1688320tvX();
    public final /* synthetic */ C1687110tta o = new C1687110tta();

    @Override // X.InterfaceC1688340tvZ
    public final void LIZLLL(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.n.LIZLLL(aweme, textView);
    }

    @Override // X.InterfaceC1687100ttZ
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC1688340tvZ
    public final boolean LJFF() {
        this.n.getClass();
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

    @Override // X.InterfaceC1688340tvZ
    public final Float LJIIIZ() {
        this.n.getClass();
        return C1688210tvM.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687090ttY.class), Integer.valueOf(R.id.bnh)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687930tuu.class), Integer.valueOf(R.id.bnk)));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1687090ttY(this));
        arrayList.add(new C1687930tuu());
        C1685680trH.LIZ(new C1688070tv8(), arrayList, LocalTest.get().isMLChannelDebugOpen());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new C1688380tvd(this), new C1688260tvR(), new DislikePresenter(), new C0M4J(false), new C1700660uFR(), new C1688420tvh(), new C1688300tvV(this), new AbstractC2204171B8i() { // from class: X.0tvY
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                boolean z;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                AppCompatImageView appCompatImageView;
                String str;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                ChanFeedVideoStruct chanFeedVideoStruct;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                boolean z2 = false;
                if (C1688520tvr.LIZJ(aweme) || ((chanFeedVideoStruct = aweme.chanFeedVideo) != null && chanFeedVideoStruct.recallReason != null)) {
                    z = true;
                } else {
                    z = false;
                }
                View rootView = getRootView();
                if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bnl)) != null) {
                    ViewExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, z);
                }
                View rootView2 = getRootView();
                if (rootView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.bnj)) != null) {
                    ViewExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z);
                }
                Map<String, String> map = aweme.mlVideoBannerStruct;
                if (map != null && (str = map.get("showActivityTags")) != null && Integer.parseInt(str) == 1) {
                    z2 = true;
                }
                View rootView3 = getRootView();
                if (rootView3 != null && (appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.bne)) != null) {
                    ViewExtensionsKt.LJIIJJI(appCompatImageView, z2);
                    if (JXHomePageC2UIExp.LIZ()) {
                        appCompatImageView.setBackgroundResource(R.drawable.__res_0x7f0848c9);
                    } else {
                        appCompatImageView.setBackgroundResource(R.drawable.__res_0x7f0848dc);
                    }
                }
                View rootView4 = getRootView();
                if (rootView4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView4, R.id.bnf)) != null) {
                    ViewExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z2);
                }
            }
        }});
    }

    @Override // X.InterfaceC1688340tvZ
    public final String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.n.getClass();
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
        return AnonymousClass0976.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return MLChannelFirstBannerUtils.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        MLChannelFirstBannerUtils.LIZIZ("banner_small_card_has_created", "new_arc");
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d25c9);
    }
}
