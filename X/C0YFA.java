package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFA, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YFA extends SearchCommonCommodityBar {
    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar
    public final C0YFN LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchCommonCommodityBar
    public final C0YFM LIZLLL() throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d315f, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new C0YFM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0YF6
            public final View LIZ;
            public final DmtTextView LIZIZ;
            public final SmartImageView LIZJ;
            public final DmtTextView LIZLLL;

            @Override // X.C0YFM
            public final View getContainer() {
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wrx);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LIZIZ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wrv);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LIZJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ej2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LIZLLL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            }

            @Override // X.C0YFM
            public final void LIZ(Aweme aweme, SearchCommodityAwemeExtra searchCommodityAwemeExtra, C874810YDk c874810YDk, ItemMobParam itemMobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> onBind) {
                Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                Intrinsics.checkNotNullParameter(onBind, "onBind");
                if (searchCommodityAwemeExtra == null) {
                    this.LIZ.setVisibility(8);
                } else {
                    this.LIZ.setVisibility(0);
                    String saleIcon = searchCommodityAwemeExtra.getSaleIcon();
                    if (saleIcon == null) {
                        this.LIZJ.setVisibility(8);
                    } else {
                        this.LIZJ.setVisibility(0);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(saleIcon);
                        lightenImageRequestBuilderLoad.callerId("SearchLiveCommodityWeakContainer");
                        lightenImageRequestBuilderLoad.into(this.LIZJ);
                        lightenImageRequestBuilderLoad.display();
                    }
                    String saleText = searchCommodityAwemeExtra.getSaleText();
                    if (saleText == null) {
                        this.LIZIZ.setVisibility(8);
                    } else {
                        this.LIZIZ.setText(saleText);
                        this.LIZIZ.setVisibility(0);
                    }
                    this.LIZLLL.setText(searchCommodityAwemeExtra.getTitle());
                    onBind.invoke(0, searchCommodityAwemeExtra, this.LIZ);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS16S0200000_2(searchCommodityAwemeExtra, (Function2) onClick, 1300));
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YFA(FrameLayout container, View itemView) {
        super(container, itemView);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
