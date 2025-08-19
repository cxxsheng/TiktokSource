package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.Serializable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0kek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331950kek extends DetailAwemeListFragment {
    public static final /* synthetic */ int U = 0;

    /* renamed from: O, reason: collision with root package name */
    public String f3216O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public C281450Ato T;

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/soloktv/fragment/SoloKtvDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SoloKtvDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final C0NQ8 BV() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new C0NQ8((int) UIUtils.dip2Px(contextRequireContext, 2.0f));
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        C1383805Mz shimmerView;
        super.onPause();
        C281450Ato c281450Ato = this.T;
        if (c281450Ato != null && (shimmerView = c281450Ato.getShimmerView()) != null) {
            shimmerView.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C1383805Mz shimmerView;
        super.onResume();
        C281450Ato c281450Ato = this.T;
        if (c281450Ato != null && (shimmerView = c281450Ato.getShimmerView()) != null) {
            shimmerView.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final C1331690keK FV() {
        boolean z;
        C1331690keK c1331690keKFV = super.FV();
        boolean z2 = true;
        if (this.M.getSpanIndex() != null) {
            z = true;
        } else {
            z = false;
        }
        c1331690keKFV.q = z;
        if (this.M.getSpanGroupIndex() == null) {
            z2 = false;
        }
        c1331690keKFV.r = z2;
        Intrinsics.checkNotNull(c1331690keKFV);
        return c1331690keKFV;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final DmtStatusView.Builder EV() {
        C10877047c skeletonView;
        C1383805Mz shimmerView;
        C1383805Mz shimmerView2;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C281450Ato c281450Ato = new C281450Ato(contextRequireContext, null, 14);
        this.T = c281450Ato;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c281450Ato, new ViewGroup.LayoutParams(-1, -1));
        C281450Ato c281450Ato2 = this.T;
        if (c281450Ato2 != null && (shimmerView2 = c281450Ato2.getShimmerView()) != null) {
            shimmerView2.setShimmerColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0603ad));
        }
        C281450Ato c281450Ato3 = this.T;
        if (c281450Ato3 != null && (shimmerView = c281450Ato3.getShimmerView()) != null) {
            shimmerView.LIZIZ();
        }
        C281450Ato c281450Ato4 = this.T;
        if (c281450Ato4 != null && (skeletonView = c281450Ato4.getSkeletonView()) != null) {
            skeletonView.setSkeletonColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f06001d));
        }
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.LJIIIZ(this.T);
        return builder;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) throws JSONException {
        LJFF((AbstractC1331410kds) viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final void initArguments(Bundle arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        super.initArguments(arguments);
        this.f = arguments.getString("solo_ktv_song_id", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("solo_ktv_song_id", "0");
        } else {
            string = null;
        }
        this.f = string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    /* renamed from: KV */
    public final void LJFF(AbstractC1331410kds<?> abstractC1331410kds) throws JSONException {
        Aweme aweme;
        User author;
        super.LJFF(abstractC1331410kds);
        String uid = null;
        if ((abstractC1331410kds instanceof AbstractC1331620keD) && abstractC1331410kds != null) {
            aweme = (Aweme) abstractC1331410kds.a;
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_id", this.P);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("group_id", this.f3216O);
        eventMapBuilderNewBuilder.appendParam("song_id", this.P);
        eventMapBuilderNewBuilder.appendParam("song_name", this.Q);
        eventMapBuilderNewBuilder.appendParam("singer", this.R);
        eventMapBuilderNewBuilder.appendParam("enter_from", "solo_ktv_detail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_page_solo_ktv_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailAwemeListFragment", "com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailAwemeListFragment", "onViewAttachedToWindow", "(Lcom/ss/android/ugc/aweme/common/adapter/AnimatedViewHolder;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup.LayoutParams layoutParams = this.p.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(0, 0, 0, 0);
            layoutParams2.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, layoutParams);
        }
        this.p.showLoading();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final SmartRoute wV(C1331750keQ c1331750keQ, Aweme aweme) {
        SmartRoute smartRouteWV = super.wV(c1331750keQ, aweme);
        String str = this.f3216O;
        if (str != null) {
            smartRouteWV.withParam("feed_data_solo_ktv_song_id", str);
            smartRouteWV.withParam("from_group_id", this.f3216O);
        }
        smartRouteWV.withParam("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "solo_ktv_song_page");
        smartRouteWV.withParam("solo_ktv_song_id", this.f);
        smartRouteWV.withParam("solo_ktv_author_name", this.R);
        smartRouteWV.withParam("solo_ktv_song_name", this.Q);
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(this.S);
        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(this.S));
        smartRouteWV.withParam("solo_ktv_song_icon", (Serializable) urlModel);
        return smartRouteWV;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        String uid;
        User author;
        super.onClick(view, aweme, str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("anchor_id", this.P);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("group_id", this.f3216O);
        eventMapBuilderNewBuilder.appendParam("song_id", this.P);
        eventMapBuilderNewBuilder.appendParam("song_name", this.Q);
        eventMapBuilderNewBuilder.appendParam("singer", this.R);
        eventMapBuilderNewBuilder.appendParam("enter_from", "solo_ktv_detail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_page_solo_ktv_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailAwemeListFragment", "com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailAwemeListFragment", "onClick", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}
