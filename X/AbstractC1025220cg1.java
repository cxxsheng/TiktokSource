package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1025220cg1 extends C1B2O implements InterfaceC1025670cgk, InterfaceC1023510cdG, InterfaceC202384140t, LazyFragmentPagerAdapter.Laziable, C118Y {
    @Override // X.C1BXO
    public void Gs() {
    }

    @Override // X.C1BXO
    public final String Gv() {
        return "friends_story";
    }

    @Override // X.C1BXO
    public final Fragment LLILII() {
        return null;
    }

    @Override // X.InterfaceC1025670cgk
    public final void Nv(String latestTab) {
        Intrinsics.checkNotNullParameter(latestTab, "latestTab");
    }

    @Override // X.InterfaceC2253781D3d
    public void Qt(int i) {
    }

    @Override // X.C0Z31
    public final void Sn(boolean z) {
    }

    @Override // X.C1BXO
    public final void TB() {
    }

    @Override // X.C1BXO
    public final View d() {
        return null;
    }

    @Override // X.C1BXO
    public final boolean e() {
        return true;
    }

    @Override // X.C1BXO
    public final boolean f() {
        return true;
    }

    @Override // X.C1BXO
    public final String g() {
        return "";
    }

    @Override // X.C1BXO
    public Aweme getCurrentAweme() {
        return null;
    }

    @Override // X.C1B2O
    public String getEnterFrom() {
        return "homepage_familiar";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/familiar/friends_story/ui/StoryFlowBaseFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "StoryFlowBaseFragment";
    }

    @Override // X.InterfaceC1025670cgk
    public final IFeedViewHolder getViewHolder() {
        return null;
    }

    @Override // X.C1B2O
    public void handlePageResume(boolean z) {
    }

    @Override // X.C1B2O
    public void handlePageStop(boolean z) {
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC2253781D3d
    public final boolean jD() {
        return true;
    }

    @Override // X.C1B2O
    public boolean nf(boolean z) {
        return true;
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public void onItemDeleted(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public void onItemInserted(List<FamiliarFeed> list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x<FamiliarFeed> c21012084x) {
        return false;
    }

    @Override // X.C0XH9
    public void onLoadLatestResult(List<FamiliarFeed> list, boolean z) {
    }

    @Override // X.C0XH9
    public void onLoadMoreResult(List<FamiliarFeed> list, boolean z) {
    }

    @Override // X.C0XH9
    public void onRefreshResult(List<FamiliarFeed> list, boolean z) {
    }

    @Override // X.InterfaceC1025670cgk
    public void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // X.InterfaceC1023510cdG
    public final void zJ(String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    @Override // X.C1BXO
    public final void hV(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeTabTo: ");
        sb.append(tabName);
        log.d("zqh", StringBuilderCache.release(sb));
    }
}
