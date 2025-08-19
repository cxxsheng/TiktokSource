package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import com.ss.ugc.android.cachalot.common.CachalotExtendsKt;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC900370ZDs extends AbstractC900410ZDw implements C0Z7H, C0Z51 {
    public C0ZF3 e;
    public ViewGroup f;

    public abstract String getContainerId();

    @Override // X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/topic/base/BaseTopicContainerFragment";
    }

    @Override // X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseTopicContainerFragment";
    }

    @Override // X.C0Z51
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0Z51
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0Z51
    public final void showLoading() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            c0zf3.detach();
        }
    }

    @Override // X.C0Z51
    public final void showLoadEmpty() {
        C0ZF3 c0zf3 = this.e;
        if (c0zf3 != null) {
            c0zf3.LJJJJJL(false);
        }
    }

    public int vV() {
        if (C0ZDU.LIZ()) {
            return 12;
        }
        return 10;
    }

    public void onLoadSuccess() {
        String tabName = o2();
        Map<String, C900380ZDt> map = C900400ZDv.LIZ;
        C900380ZDt c900380ZDtLIZIZ = C900400ZDv.LIZIZ(C900420ZDx.LIZIZ(getActivity()), !Intrinsics.areEqual(tabName, "detail") ? 1 : 0);
        c900380ZDtLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C900380ZDt c900380ZDt = C900400ZDv.LIZIZ;
        if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
            c900380ZDtLIZIZ.LJIIIZ = tabName;
        }
        String cid = C900420ZDx.LIZIZ(getActivity()).getCid();
        if (cid == null) {
            cid = "";
        }
        if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
            c900380ZDtLIZIZ.LJIIJ = cid;
        }
        int i = C0ZDU.LIZ;
        if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
            c900380ZDtLIZIZ.LJIIL = i;
        }
        int iVV = vV();
        if (!Intrinsics.areEqual(c900380ZDtLIZIZ, c900380ZDt)) {
            c900380ZDtLIZIZ.LJIILLIIL = iVV;
        }
    }

    public void xV() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        C0ZET c0zet = C900430ZDy.LIZ;
        C0ZF3 c0zf3LIZIZ = CachalotExtendsKt.LIZIZ(C900430ZDy.LIZ, getContainerId(), context);
        this.e = c0zf3LIZIZ;
        if (c0zf3LIZIZ != null) {
            CachalotContext cachalotContext = c0zf3LIZIZ.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                cachalotContext.LJIIJ = new C0Z77() { // from class: X.0ZDT
                    @Override // X.C0Z77
                    public final C0Z7B VS() {
                        return null;
                    }

                    @Override // X.C0Z77
                    public final void WG(DmtStatusView dmtStatusView) {
                    }

                    @Override // X.C0Z77
                    public final CachalotAsyncConfig<FeedStructModel> Xg() {
                        return null;
                    }

                    @Override // X.C0Z77
                    public final int tQ() {
                        return 0;
                    }

                    @Override // X.C0Z77
                    public final int vL() {
                        if (C0ZDU.LIZ()) {
                            return 4;
                        }
                        if (C0ZDU.LIZ == 1) {
                            return 1;
                        }
                        return -1;
                    }

                    @Override // X.C0Z77
                    public final int eu(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        return -1;
                    }
                };
                C0ZF3 c0zf3 = this.e;
                if (c0zf3 != null) {
                    c0zf3.LJJIJLIJ(cachalotContext);
                }
            }
            CachalotContext cachalotContext2 = c0zf3LIZIZ.k;
            Intrinsics.checkNotNull(cachalotContext2);
            cachalotContext2.getClass();
            cachalotContext2.LJFF = this;
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                c0zf3LIZIZ.LJJ(viewGroup);
            }
        }
        C0ZF3 c0zf32 = this.e;
        if (c0zf32 != null) {
            c0zf32.x(2);
        }
        C0ZF3 c0zf33 = this.e;
        if (c0zf33 != null) {
            c0zf33.A();
        }
        C0ZF3 c0zf34 = this.e;
        if (c0zf34 != null) {
            c0zf34.M();
        }
        C0ZF3 c0zf35 = this.e;
        if (c0zf35 != null) {
            c0zf35.C();
        }
    }

    @Override // X.C0Z51
    public final void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0Z51
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0Z51
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0Z51
    public final void ED(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z51
    public final void NV0(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z51
    public final void Vf0(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public static int wV(int i, C898510Z6o model) {
        int i2;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(model, "model");
        CopyOnWriteArrayList<RenderInfoItem> renderInfo = model.getRenderInfo();
        int i3 = 0;
        if (renderInfo != null) {
            Iterator<RenderInfoItem> it = renderInfo.iterator();
            i3 = 0;
            int i4 = 0;
            while (it.hasNext()) {
                RenderInfoItem next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderInfoItem renderInfoItem = next;
                if (i5 <= i) {
                    JsonObject jsonObjectLIZ = renderInfoItem.LIZ();
                    if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 999) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    i3 += i2;
                }
                i4 = i5;
            }
        }
        return i3;
    }

    @Override // X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iHashCode;
        TopicDetailViewModel topicDetailViewModelLIZ;
        NextLiveData<Challenge> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        xV();
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        FragmentActivity activity = getActivity();
        int iHashCode2 = 0;
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        if (c1178580gfN.LIZIZ(iHashCode) == null) {
            C1189170gwS c1189170gwS = new C1189170gwS();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                iHashCode2 = activity2.hashCode();
            }
            c1178580gfN.LIZLLL(iHashCode2, c1189170gwS);
        }
        String strO2 = o2();
        Map<String, C900380ZDt> map = C900400ZDv.LIZ;
        C900380ZDt c900380ZDtLIZIZ = C900400ZDv.LIZIZ(C900420ZDx.LIZIZ(getActivity()), !Intrinsics.areEqual(strO2, "detail") ? 1 : 0);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (topicDetailViewModelLIZ = C900420ZDx.LIZ(getActivity())) != null && (nextLiveDataYk1 = topicDetailViewModelLIZ.Yk1()) != null) {
            nextLiveDataYk1.observe(activity3, new AObjectS159S0100000_21(c900380ZDtLIZIZ, 353));
        }
    }
}
