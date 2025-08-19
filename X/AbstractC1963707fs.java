package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC1963707fs extends BaseListFragmentPanel {
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void adaptationViewPager() {
        super.adaptationViewPager();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void doUnSelect() {
        super.doUnSelect();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleAfterDeletion() {
        super.handleAfterDeletion();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        super.onPageSelected();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void stopPlayer() {
        super.stopPlayer();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final String getSimKitSceneID() {
        return super.getSimKitSceneID();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isCurStoryWrappedAweme() {
        return super.isCurStoryWrappedAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isLiveMixAdaptEnable() {
        return super.isLiveMixAdaptEnable();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isNeedFilterLive() {
        return super.isNeedFilterLive();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isStoryListItemDelete() {
        return super.isStoryListItemDelete();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleCommentDialogShow(boolean z) {
        super.handleCommentDialogShow(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void invokeSelectCallback(int i) {
        super.invokeSelectCallback(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void setCalculateViewPager(boolean z) {
        super.setCalculateViewPager(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void setCommentDialogShowing(boolean z) {
        super.setCommentDialogShowing(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void showShareGuide(int i) {
        super.showShareGuide(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryResumePlayByOnResume(boolean z) {
        super.tryResumePlayByOnResume(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isAwemeLiveMode(Aweme aweme) {
        return super.isAwemeLiveMode(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public String tryPlay(Aweme aweme) {
        return super.tryPlay(aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1963707fs(FeedParam feedParam) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void handleVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.handleVideoEvent(event);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void changePageBreak(String str, boolean z) {
        super.changePageBreak(str, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleMaskLayer(boolean z, boolean z2, boolean z3, int i) {
        super.handleMaskLayer(z, z2, z3, i);
    }
}
