package X;

import android.view.View;
import com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04CE, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04CE implements IAlienationStateManager {
    public static final C04CE LIZIZ = new C04CE();
    public final /* synthetic */ IAlienationStateManager LIZ = BusinessStateManager.LIZ();

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void addManager(InterfaceC1107320eoR coinManager) {
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
        this.LIZ.addManager(coinManager);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final float dyProgress() {
        return this.LIZ.dyProgress();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1028803tT eventHelper() {
        return this.LIZ.eventHelper();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1021603sJ extendAnimationHelper() {
        return this.LIZ.extendAnimationHelper();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final Object findOwnerByPriority(int i) {
        return this.LIZ.findOwnerByPriority(i);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1107320eoR getCurrentCoinManager() {
        return this.LIZ.getCurrentCoinManager();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final String getPendantFoldState() {
        return this.LIZ.getPendantFoldState();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final boolean interceptCloseClick(View view) {
        return this.LIZ.interceptCloseClick(view);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final boolean interceptPendantClick(View view) {
        return this.LIZ.interceptPendantClick(view);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void needDispatchUnLoginSlide() {
        this.LIZ.needDispatchUnLoginSlide();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void needSlide() {
        this.LIZ.needSlide();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void notifyCoinViewDragChange(int i) {
        this.LIZ.notifyCoinViewDragChange(i);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void notifyCoinViewStateChange(int i) {
        this.LIZ.notifyCoinViewStateChange(i);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void notifyDYCoinSlideFinish() {
        this.LIZ.notifyDYCoinSlideFinish();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void notifyDYCoinVisible(boolean z) {
        this.LIZ.notifyDYCoinVisible(z);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1032403u3 pendantUIHelper() {
        return this.LIZ.pendantUIHelper();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void progressChange(float f) {
        this.LIZ.progressChange(f);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void removeManager(InterfaceC1107320eoR coinManager) {
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
        this.LIZ.removeManager(coinManager);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final InterfaceC1039503vC router() {
        return this.LIZ.router();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final boolean showCenterInExpand() {
        return this.LIZ.showCenterInExpand();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final boolean showNoCloseInPreCenter() {
        return this.LIZ.showNoCloseInPreCenter();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void startTimerByBusiness(long j) {
        this.LIZ.startTimerByBusiness(j);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void syncViewStateTo(C04CG view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.syncViewStateTo(view);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager
    public final void tryRequestBusinessReplace(int i) {
        this.LIZ.tryRequestBusinessReplace(i);
    }
}
