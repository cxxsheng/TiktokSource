package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0kdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331320kdj extends DetailAwemeListFragment implements InterfaceC1330880kd1 {
    public static final /* synthetic */ int U = 0;

    /* renamed from: O, reason: collision with root package name */
    public String f3207O;
    public String P;
    public String Q;
    public Integer R;
    public String S;
    public String T = "合拍";

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/duet/DuetDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DuetDetailAwemeListFragment";
    }

    @Override // X.InterfaceC1330880kd1
    public final String getTitle() {
        return this.T;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final View createEmptyView() {
        DmtTextView dmtTextViewXV = xV(R.string.__res_0x7f112dc6);
        Intrinsics.checkNotNullExpressionValue(dmtTextViewXV, "createStatusTextView(...)");
        return dmtTextViewXV;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final C1331690keK FV() {
        if (this.E) {
            final String mEventLabel = this.e;
            Intrinsics.checkNotNullExpressionValue(mEventLabel, "mEventLabel");
            final DetailAwemeListFragment.DetailAwemeListProvider mProvider = this.M;
            Intrinsics.checkNotNullExpressionValue(mProvider, "mProvider");
            final RecyclerView recyclerView = this.o;
            return new C1331690keK(mEventLabel, this, this, mProvider, recyclerView) { // from class: X.0keO
                @Override // X.C1331690keK, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    if (getBasicItemCount() == 0) {
                        return 0;
                    }
                    return super.getItemCount();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(mEventLabel, this, this, mProvider, recyclerView);
                    Intrinsics.checkNotNullParameter(mEventLabel, "eventLabel");
                    Intrinsics.checkNotNullParameter(this, "onClickListener");
                    Intrinsics.checkNotNullParameter(this, "onViewAttachedToWindowListener");
                    Intrinsics.checkNotNullParameter(mProvider, "provider");
                }
            };
        }
        C1331690keK c1331690keKFV = super.FV();
        Intrinsics.checkNotNull(c1331690keKFV);
        return c1331690keKFV;
    }

    @Override // X.InterfaceC1330880kd1
    public final void setTitle(String str) {
        this.T = str;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC869940Xxl
    public final /* bridge */ /* synthetic */ void LJFF(RecyclerView.ViewHolder viewHolder) throws JSONException {
        LJFF((AbstractC1331410kds) viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        super.setUserVisibleHint(z);
        if (this.E && T1()) {
            refresh();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    /* renamed from: KV */
    public final void LJFF(AbstractC1331410kds<?> abstractC1331410kds) throws JSONException {
        Aweme aweme;
        super.LJFF(abstractC1331410kds);
        if ((abstractC1331410kds instanceof AbstractC874340YBp) && abstractC1331410kds != null && (aweme = (Aweme) abstractC1331410kds.a) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.P);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("is_half_screen", (Object) null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_page_client_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.duet.DuetDetailAwemeListFragment", "com.ss.android.ugc.aweme.duet.DuetDetailAwemeListFragment", "onViewAttachedToWindow", "(Lcom/ss/android/ugc/aweme/common/adapter/AnimatedViewHolder;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final void MV(boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.u = this.d;
        if (this.g != null && !TextUtils.isEmpty(this.f)) {
            DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.M;
            if (detailAwemeListProvider == null || !detailAwemeListProvider.sendCustomRequest(this.g, 1)) {
                this.g.sendRequest(1, this.f, Integer.valueOf(this.u), Boolean.valueOf(this.f8862m));
            }
            if (z) {
                this.p.showLoading();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final void initArguments(Bundle bundle) {
        String string;
        String string2;
        String string3;
        Integer numValueOf;
        super.initArguments(bundle);
        String string4 = null;
        if (bundle != null) {
            string = bundle.getString("detail_id");
        } else {
            string = null;
        }
        this.f3207O = string;
        if (bundle != null) {
            string2 = bundle.getString("enter_from");
        } else {
            string2 = null;
        }
        this.P = string2;
        if (bundle != null) {
            string3 = bundle.getString("duet_group_id");
        } else {
            string3 = null;
        }
        this.Q = string3;
        if (bundle != null) {
            numValueOf = Integer.valueOf(bundle.getInt("duet_video_duration"));
        } else {
            numValueOf = null;
        }
        this.R = numValueOf;
        if (bundle != null) {
            string4 = bundle.getString("origin_duet_resource_uri");
        }
        this.S = string4;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final SmartRoute wV(C1331750keQ c1331750keQ, Aweme aweme) {
        String str;
        SmartRoute smartRouteWV = super.wV(c1331750keQ, aweme);
        smartRouteWV.withParam("duet_origin_id", this.f3207O);
        String str2 = this.P;
        if (Intrinsics.areEqual(str2, "duet_page")) {
            str = "duet_detail_page";
        } else if (Intrinsics.areEqual(str2, "single_song")) {
            str = "music_duet_list";
        } else {
            str = "unknown";
        }
        smartRouteWV.withParam("duet_from", str);
        smartRouteWV.withParam("duet_group_id", this.Q);
        smartRouteWV.withParam("duet_video_duration", this.R);
        smartRouteWV.withParam("origin_duet_resource_uri", this.S);
        return smartRouteWV;
    }
}
