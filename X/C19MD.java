package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.ugc.aweme.RelatedSearchBarStruct;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.19MD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19MD extends C19MC implements ByteXGenericLifecycleObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        C1229440hzP.LIZJ(this.d.getAweme(), "related_search", LJFF());
    }

    public final String LJFF() {
        if (!Intrinsics.areEqual(this.d.getEventType(), "others_homepage") && !Intrinsics.areEqual(this.d.getEventType(), "collection_video")) {
            return this.d.getEventType();
        }
        return "video_detail";
    }

    @Override // X.C19MC
    public final void LIZ() {
        RelatedSearchBarStruct relatedSearchBarStruct;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Context context = this.b.context();
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        if (this.a.LJIIZILJ()) {
            String strLJFF = LJFF();
            Aweme aweme = this.d.getAweme();
            if (aweme != null && (relatedSearchBarStruct = aweme.relatedSearchBar) != null) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("words_num", ProfileManager.VERSION), TuplesKt.to("words_source", "related_search_anchor"), TuplesKt.to("search_position", strLJFF), TuplesKt.to("enter_group_id", aweme.getGroupId())), "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomSearchBarPresenter", "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomSearchBarPresenter", "mobShow", "()V", "0");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("words_source", "related_search_anchor"), TuplesKt.to("words_content", relatedSearchBarStruct.queryWord), TuplesKt.to("group_id", relatedSearchBarStruct.queryId), TuplesKt.to("search_position", strLJFF), TuplesKt.to("enter_group_id", aweme.getGroupId())), "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomSearchBarPresenter", "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomSearchBarPresenter", "mobShow", "()V", "0");
            }
        }
    }

    @Override // X.C19MC
    public final void LJ(QModel qModel) {
        RelatedSearchBarStruct relatedSearchBarStruct;
        Aweme aweme = this.d.getAweme();
        if (aweme != null && (relatedSearchBarStruct = aweme.relatedSearchBar) != null && relatedSearchBarStruct.icon != null) {
            FrescoHelper.LJIIJJI(relatedSearchBarStruct.icon, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.kj8));
        }
    }

    public final void LJI(View view) {
        RelatedSearchBarStruct relatedSearchBarStruct;
        RelatedSearchBarStruct relatedSearchBarStruct2;
        String strLJFF = LJFF();
        Aweme aweme = this.d.getAweme();
        if (aweme != null && (relatedSearchBarStruct2 = aweme.relatedSearchBar) != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("words_source", "related_search_anchor"), TuplesKt.to("words_content", relatedSearchBarStruct2.queryWord), TuplesKt.to("group_id", relatedSearchBarStruct2.queryId), TuplesKt.to("search_position", strLJFF), TuplesKt.to("enter_group_id", aweme.getGroupId())), "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomSearchBarPresenter", "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomSearchBarPresenter", "mobClick", "()V", "0");
        }
        C1229440hzP.LIZIZ("related_search", strLJFF);
        Aweme aweme2 = this.d.getAweme();
        if (aweme2 != null && (relatedSearchBarStruct = aweme2.relatedSearchBar) != null) {
            int i = relatedSearchBarStruct.jumpType;
            if (i != 0) {
                if (i == 1) {
                    String strLJFF2 = LJFF();
                    ((ISearchService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchService.class))).B(aweme2, strLJFF2);
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.b.context(), "aweme://search");
                    smartRouteBuildRoute.withParam("enter_from", strLJFF2);
                    smartRouteBuildRoute.withParam("display_keyword", relatedSearchBarStruct.queryWord);
                    smartRouteBuildRoute.withParam("keyword", relatedSearchBarStruct.queryWord);
                    smartRouteBuildRoute.withParam("search_from", "related_search_anchor");
                    smartRouteBuildRoute.withParam("group_id", aweme2.getGroupId());
                    smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
                    smartRouteBuildRoute.open();
                    return;
                }
                return;
            }
            SmartRouter.buildRoute(this.b.context(), relatedSearchBarStruct.schema).open();
        }
    }

    @Override // X.C19MC
    public final void LIZJ(View view, QModel qModel) {
        RelatedSearchBarStruct relatedSearchBarStruct;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme aweme = this.d.getAweme();
        if (aweme != null && (relatedSearchBarStruct = aweme.relatedSearchBar) != null) {
            String str = relatedSearchBarStruct.guideText;
            String str2 = relatedSearchBarStruct.queryWord;
            AsyncQuery asyncQueryLJIIJ = this.a.LJIIJ(R.id.ij3);
            asyncQueryLJIIJ.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b.context(), R.color.__res_0x7f060035));
            asyncQueryLJIIJ.LJJIJLIJ(0);
            this.a.LJJ(new ALambdaS833S0100000_2(this, 180));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b.context(), R.color.ConstTextInverse);
            this.a.LJIIJ(R.id.u_o).LJJIJLIJ(8);
            this.a.LJFF(new ACListenerS40S0100000_2(this, 1376));
            AsyncQuery asyncQueryLJIIJ2 = this.a.LJIIJ(R.id.kk0);
            asyncQueryLJIIJ2.LJJIII(str);
            asyncQueryLJIIJ2.LJJIIJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            asyncQueryLJIIJ2.LJJIJLIJ(0);
            AsyncQuery asyncQueryLJIIJ3 = this.a.LJIIJ(R.id.z0q);
            asyncQueryLJIIJ3.LJJIII(str2);
            asyncQueryLJIIJ3.LJJIIJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            asyncQueryLJIIJ3.LJJIJLIJ(0);
            AsyncQuery asyncQueryLJIIJ4 = this.a.LJIIJ(R.id.kj8);
            asyncQueryLJIIJ4.LJIILIIL(R.drawable.__res_0x7f0813f4);
            asyncQueryLJIIJ4.LJJIJLIJ(0);
            this.a.LJIIJ(R.id.dl_).LJJIJLIJ(0);
            AsyncQuery asyncQueryLJIIJ5 = this.a.LJIIJ(R.id.z0k);
            asyncQueryLJIIJ5.LJIILIIL(R.drawable.__res_0x7f0813e6);
            asyncQueryLJIIJ5.LJJIJLIJ(0);
            asyncQueryLJIIJ5.LJFF(new ACListenerS40S0100000_2(this, 1377));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19MD(AsyncQuery query, QContext qContext, View view, C19MF provider) {
        super(query, qContext, view, provider);
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
