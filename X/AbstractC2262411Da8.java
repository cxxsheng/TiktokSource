package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.profile.ui.widget.FpsRecyclerViewTouchLog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Da8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2262411Da8 extends AbstractC19287710Rc implements InterfaceC2262781Daj, InterfaceC1334200kiN, InterfaceC1477705jg, InterfaceC869940Xxl<RecyclerView.ViewHolder>, C10S6, InterfaceC1017920cUF, InterfaceC1018160cUd {
    public DmtStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f4742m;
    public ProfileSerialGradientView n;
    public RecyclerView o;
    public C10UV p;

    public abstract void HV(boolean z);

    public void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    public void Zb(FeedItemList feedItemList, int i) {
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public void clearData() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/ui/ProfileTabListFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileTabListFragment";
    }

    public void handleHasMore(boolean z) {
    }

    public boolean hasMore() {
        return false;
    }

    public void loadMore() {
    }

    public void loadMore(int i) {
    }

    public void onClick(View view, Aweme aweme, String str) {
    }

    @Override // X.InterfaceC1477705jg
    public /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    public void onDelete(C083W c083w) {
    }

    public void onItemChanged(int i) {
    }

    public void onItemDeleted(int i) {
    }

    public void onItemInserted(List<Aweme> list, int i) {
    }

    public void onRefreshResult(List<Aweme> list, boolean z) {
    }

    public void ow(int i) {
    }

    public void preload() {
    }

    public void showLoadEmpty() {
    }

    public void showLoadError(Exception exc) {
    }

    public void showLoadMoreError(Exception exc) {
    }

    public void showLoadMoreLoading() {
    }

    public void showLoading() {
    }

    public /* synthetic */ boolean tryRefreshList() {
        return false;
    }

    @Override // X.InterfaceC1018160cUd
    public final void J7() {
        C10UV c10uv = this.p;
        if (c10uv != null) {
            c10uv.ql();
        }
    }

    public View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FpsRecyclerViewTouchLog fpsRecyclerViewTouchLog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = this.o;
        if ((recyclerView instanceof FpsRecyclerViewTouchLog) && (fpsRecyclerViewTouchLog = (FpsRecyclerViewTouchLog) recyclerView) != null) {
            fpsRecyclerViewTouchLog.setAccessibilityCallback(this);
        }
    }

    @Override // X.AbstractC19287710Rc
    public void vV(C10P5 data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        Object obj = data.LJIJ;
        if (obj instanceof C10UV) {
            this.p = (C10UV) obj;
        }
    }
}
