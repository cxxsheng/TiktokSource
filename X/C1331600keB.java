package X;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0keB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331600keB extends DetailAwemeListFragment implements InterfaceC1330880kd1 {

    /* renamed from: O, reason: collision with root package name */
    public final List<Aweme> f3214O = new ArrayList();
    public final List<Aweme> P = new ArrayList();
    public String Q = "转发";

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/privateForward/ForwardDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ForwardDetailAwemeListFragment";
    }

    @Override // X.InterfaceC1330880kd1
    public final String getTitle() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final View createEmptyView() {
        DmtTextView dmtTextViewXV = xV(R.string.__res_0x7f116e98);
        Intrinsics.checkNotNullExpressionValue(dmtTextViewXV, "createStatusTextView(...)");
        return dmtTextViewXV;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final C1331690keK FV() {
        final String mEventLabel = this.e;
        Intrinsics.checkNotNullExpressionValue(mEventLabel, "mEventLabel");
        final DetailAwemeListFragment.DetailAwemeListProvider mProvider = this.M;
        Intrinsics.checkNotNullExpressionValue(mProvider, "mProvider");
        final RecyclerView recyclerView = this.o;
        return new C1331690keK(mEventLabel, this, this, mProvider, recyclerView) { // from class: X.0keL
            @Override // X.C1331690keK, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                Aweme aweme;
                List<T> list;
                int i2 = i - 1;
                if (i2 >= 0 && i2 < getBasicItemCount() && (list = this.mItems) != 0) {
                    aweme = (Aweme) list.get(i2);
                } else {
                    aweme = null;
                }
                Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.privateForward.ForwardDetailAwemeViewHolder");
                if (aweme != null) {
                    aweme.getCreateTime();
                }
                viewHolder.getClass();
                super.onBindBasicViewHolder(viewHolder, i);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        AbstractC1023460cdB abstractC1023460cdB;
        List items;
        AbstractC1023460cdB abstractC1023460cdB2;
        super.onResume();
        Iterator<Aweme> it = this.f3214O.iterator();
        while (it.hasNext()) {
            this.g.LJJJJLL(it.next());
        }
        ((ArrayList) this.f3214O).clear();
        for (Aweme aweme : this.P) {
            T model = this.g.getModel();
            if ((model instanceof C410010Fvg) && (abstractC1023460cdB2 = (AbstractC1023460cdB) model) != null && aweme != null && aweme.getAid() != null) {
                List items2 = abstractC1023460cdB2.getItems();
                if (items2 == null) {
                    items2 = new ArrayList();
                    abstractC1023460cdB2.setItems(items2);
                }
                int size = items2.size();
                int i = 0;
                int i2 = -1;
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        Aweme aweme2 = (Aweme) items2.get(i3);
                        if (aweme2.isTop() || aweme.getCreateTime() < aweme2.getCreateTime()) {
                            i2 = i3 + 1;
                        }
                        if (!Intrinsics.areEqual(aweme.getAid(), aweme2.getAid())) {
                            i3++;
                        }
                    } else {
                        if (i2 >= 0) {
                            i = i2;
                        }
                        items2.add(i, aweme);
                        for (InterfaceC410620Fwf interfaceC410620Fwf : abstractC1023460cdB2.mNotifyListeners) {
                            if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC410080Fvn)) {
                                ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemInserted(items2, i);
                            }
                        }
                    }
                }
            }
        }
        ((ArrayList) this.P).clear();
        T model2 = this.g.getModel();
        if ((model2 instanceof C410010Fvg) && (abstractC1023460cdB = (AbstractC1023460cdB) model2) != null && (items = abstractC1023460cdB.getItems()) != null) {
            this.r.setData(items);
        }
    }

    @Override // X.InterfaceC1330880kd1
    public final void setTitle(String str) {
        this.Q = str;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        super.setUserVisibleHint(z);
        if (this.E && T1()) {
            refresh();
        }
    }

    @Subscribe
    public final void onForwardVideoEvent(C21629419e5 event) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(event, "event");
        if (isViewValid() && event.LIZ == 21) {
            Object obj = event.LIZIZ;
            if (!(obj instanceof Aweme)) {
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
            int iLJIJ = this.r.LJIJ(((Aweme) obj).getAid());
            if (iLJIJ != -1) {
                RecyclerView recyclerView = this.o;
                Object layoutManager2 = null;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if ((layoutManager instanceof C0M4D) && C2262271DZu.RV(this.o, iLJIJ)) {
                    RecyclerView recyclerView2 = this.o;
                    if (recyclerView2 != null) {
                        layoutManager2 = recyclerView2.getLayoutManager();
                    }
                    C0M4D c0m4d = (C0M4D) layoutManager2;
                    if (c0m4d != null) {
                        c0m4d.scrollToPositionWithOffset(iLJIJ, 0);
                    }
                }
            }
        }
    }

    @Subscribe
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        Aweme aweme = privateModelEvent.LIZIZ;
        if (aweme != null && this.r != null) {
            if (privateModelEvent.LJFF == 1 && !PrivacyPermissionService.LIZIZ.LIZ(aweme) && !((ArrayList) this.P).remove(aweme) && !((ArrayList) this.f3214O).contains(aweme)) {
                List<Aweme> list = this.f3214O;
                Intrinsics.checkNotNull(aweme);
                ((ArrayList) list).add(aweme);
            }
            if (privateModelEvent.LJFF != 1 && PrivacyPermissionService.LIZIZ.LIZ(aweme) && !((ArrayList) this.f3214O).remove(aweme) && !((ArrayList) this.P).contains(aweme)) {
                List<Aweme> list2 = this.P;
                Intrinsics.checkNotNull(aweme);
                ((ArrayList) list2).add(aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        refresh();
        showCover();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final SmartRoute wV(C1331750keQ c1331750keQ, Aweme aweme) {
        SmartRoute smartRouteWV = super.wV(c1331750keQ, aweme);
        smartRouteWV.withParam("detail_no_profile", true);
        smartRouteWV.withParam("tab_name", "privacy_album");
        return smartRouteWV;
    }
}
