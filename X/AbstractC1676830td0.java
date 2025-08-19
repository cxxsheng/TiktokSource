package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.UnStickyLifecycle;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0td0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1676830td0 implements InterfaceC1676910td8 {
    public ComponentCreateType a = ComponentCreateType.BOOT_START;

    @Deprecated(message = "优先使用filterCardOnRecommendRefreshWithIndex方法，前者优先级>本方法")
    @UnStickyLifecycle
    public boolean filterCardOnRecommendRefresh(Aweme aweme) {
        return false;
    }

    @UnStickyLifecycle
    public Boolean filterCardOnRecommendRefreshWithIndex(Aweme aweme, Integer num) {
        return null;
    }

    public void onActivityCreated(Bundle bundle) {
    }

    public void onAppEnterBackground(boolean z) {
    }

    public void onAttach(Activity activity, Fragment fragment) {
    }

    public void onCreate(Bundle bundle) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void onCurrentPageDataChange() {
    }

    public void onDestroy() {
    }

    public void onDestroyView() {
    }

    public void onDetach() {
    }

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    public void onPageSelected(int i) {
    }

    public void onPageStartToSettle(int i) {
    }

    public void onPause() {
    }

    public void onPreCreateView(HunterContainerView hunterContainerView, Aweme aweme) {
    }

    public void onRenderFirstFrame() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public final ComponentCreateType getCreateType() {
        return this.a;
    }

    public void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void onCardAccept(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    public void onCardControl(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    public void onCardDelete(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    public void onCardHide(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    public void onCardInsert(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    public void onCardShow(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
    }

    public void onRecommendRefreshResult(C1023090cca refreshInfo) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
    }

    public void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public final void setCreateType(ComponentCreateType componentCreateType) {
        Intrinsics.checkNotNullParameter(componentCreateType, "<set-?>");
        this.a = componentCreateType;
    }

    @Override // X.InterfaceC1676910td8
    public void onPreCreateJsBroadCastEvent(String str, JSONObject jSONObject) {
        C1676900td7.onPreCreateJsBroadCastEvent(this, str, jSONObject);
    }

    public void handleLoadMore(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public void handleRefreshResult(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public void invokeViewHolderSelected(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
    }
}
