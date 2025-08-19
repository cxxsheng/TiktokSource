package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.basic.component.MPFPoiSameCityComponent;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.service.NearbyFragmentType;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.feed.struct.FeedShopPoiMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper;
import com.ss.android.ugc.aweme.fence.NearbyFenceResponse;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.nearby.INearbyDataProvider;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401111IsM implements INearbyService {
    public static final C2401111IsM LIZIZ = new C2401111IsM();
    public final /* synthetic */ INearbyService LIZ = NearbyServiceImpl.LIZIZ();

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final QIPresenter LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LIZJ(String str, Aweme aweme, int i) {
        this.LIZ.LIZJ(str, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Map<String, String> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Class<?> LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJII(Aweme aweme) {
        this.LIZ.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Object LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final View LJIIJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJIIJJI(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ.LJIIJJI(channel);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC979440bUB LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJIILIIL(Activity activity, C0CZG event, C15JE c15je) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.LJIILIIL(activity, event, c15je);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final int LJIILJJIL(String str) {
        return this.LIZ.LJIILJJIL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final C1004420c8T LJIILL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIILL(activity);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJIJ(int i, String enterFrom, String awemeId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ.LJIJ(i, enterFrom, awemeId);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJIJJ(RSState state, String str, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.LJIJJ(state, str, extra);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final INearbyVideoMobHelper LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJIL(NearbyFenceResponse res) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.LIZ.LJIL(res);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJ(NearbyPageType pageType, int i, BubbleAutoRefreshFeedInfo bubbleAutoRefreshFeedInfo) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.LJJ(pageType, i, bubbleAutoRefreshFeedInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJI(Aweme aweme, String str) {
        this.LIZ.LJJI(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJIFFI(Aweme aweme, String operationType) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        this.LIZ.LJJIFFI(aweme, operationType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Object LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJIIJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LJJIIJ(pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJIIZ(long j) {
        this.LIZ.LJJIIZ(j);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LJJIIZI() {
        return this.LIZ.LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Map<String, String> LJJIJ(String str) {
        return this.LIZ.LJJIJ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Object LJJIJIIJI(NearbyPageType pageType, boolean z) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LJJIJIIJI(pageType, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJIJIIJIL() {
        return this.LIZ.LJJIJIIJIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final View LJJIJIL(FragmentActivity context, Rect rect) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rect, "rect");
        return this.LIZ.LJJIJIL(context, rect);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJIJL() {
        return this.LIZ.LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final int LJJIJLIJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LJJIJLIJ(pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJIL() {
        return this.LIZ.LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJIZ() {
        this.LIZ.LJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ.LJJJ(schema);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJI(String str, String str2, NearbySyncData nearbySyncData) {
        this.LIZ.LJJJI(str, str2, nearbySyncData);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final int LJJJIL() {
        return this.LIZ.LJJJIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.LJJJJ(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJJI(FragmentActivity activity, String str, String trigerAction, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(trigerAction, "trigerAction");
        this.LIZ.LJJJJI(activity, str, trigerAction, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJJIZL(String tag, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.LJJJJIZL(tag, str, map);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC1178070geY LJJJJJ(String str) {
        return this.LIZ.LJJJJJ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJJJL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJJJJJL(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LJJJJL() {
        return this.LIZ.LJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJJLI(String str) {
        this.LIZ.LJJJJLI(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJJLL(String bubbleString, String str, NearbyBubbleStruct nearbyBubbleStruct, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(bubbleString, "bubbleString");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.LJJJJLL(bubbleString, str, nearbyBubbleStruct, nearbyGeneralBubbleStruct, pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoRequest LJJJJZ(C2244551CmQ<?, ?> activePresenter) {
        Intrinsics.checkNotNullParameter(activePresenter, "activePresenter");
        return this.LIZ.LJJJJZ(activePresenter);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJJZI() {
        this.LIZ.LJJJJZI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJLIIL(long j, boolean z, boolean z2) {
        this.LIZ.LJJJLIIL(j, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final List<IInterceptor> LJJJLL() {
        return this.LIZ.LJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJLZIJ(Context context) {
        this.LIZ.LJJJLZIJ(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJJZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LJJJZ(id);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LJJL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJL(activity);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final long LJJLI(String str) {
        return this.LIZ.LJJLI(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJLIIIIJ(Aweme aweme) {
        return this.LIZ.LJJLIIIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJLIIIJ(Fragment fragment) {
        return this.LIZ.LJJLIIIJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LJJLIIIJILLIZJL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.LJJLIIIJILLIZJL(eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC1489620ol3 LJJLIIIJJI() {
        return this.LIZ.LJJLIIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJLIIIJJIZ(Fragment fragment) {
        return this.LIZ.LJJLIIIJJIZ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJLIIIJL(NearbySyncData nearbySyncData, String str) {
        this.LIZ.LJJLIIIJL(nearbySyncData, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJLIIIJLJLI() {
        return this.LIZ.LJJLIIIJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final List<BaseComponent<? extends ViewModel>> LJJLIIIJLLLLLLLZ() {
        return this.LIZ.LJJLIIIJLLLLLLLZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJLIIJ(FragmentActivity fragmentActivity, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.LJJLIIJ(fragmentActivity, pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJLIL(String str, int i, Integer num, Integer num2, String str2, int i2) {
        this.LIZ.LJJLIL(str, i, num, num2, str2, i2);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Dialog LJJLJ(Context ctx, LongPressDialogConfig config, List<C823780WDd> reasons) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        return this.LIZ.LJJLJ(ctx, config, reasons);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJJLJLI(int i, String str) {
        this.LIZ.LJJLJLI(i, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final long LJJLL(String str) {
        return this.LIZ.LJJLL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJZ(String str) {
        return this.LIZ.LJJZ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJJZZI(Aweme aweme) {
        return this.LIZ.LJJZZI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final List<Object> LJJZZIII(String str) {
        return this.LIZ.LJJZZIII(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LJL(scene);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLI(String str) {
        this.LIZ.LJLI(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLIIIL(NearbyPageType pageType, String closeFrom) {
        Intrinsics.checkNotNullParameter(closeFrom, "closeFrom");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.LJLIIIL(pageType, closeFrom);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final int LJLIIL(String str) {
        return this.LIZ.LJLIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJLIL() {
        return this.LIZ.LJLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJLILLLLZI() {
        return this.LIZ.LJLILLLLZI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final BaseComponent<? extends ViewModel> LJLJI() {
        return this.LIZ.LJLJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLJJI(LifeNoticeStruct lifeNoticeStruct, NearbySyncData syncData) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        this.LIZ.LJLJJI(lifeNoticeStruct, syncData);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LJLJJL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LJLJJL(pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLJJLL(InterfaceC1003750c7O listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJLJJLL(listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LJLJL() {
        return this.LIZ.LJLJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLJLJ(List<String> list) {
        this.LIZ.LJLJLJ(list);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final AbsGlobalNitaView LJLJLLL() {
        return this.LIZ.LJLJLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLL(C1005610cAO mobData) {
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        this.LIZ.LJLL(mobData);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLLI(LifecycleOwner lifecycle, Observer<NearbyFeedStyle> observer) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LJLLI(lifecycle, observer);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLLILLLL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LJLLILLLL(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLLJ(Map<String, String> actionParam, Function1<? super C01YG, Unit> callback) {
        Intrinsics.checkNotNullParameter(actionParam, "actionParam");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJLLJ(actionParam, callback);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJLLL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.LJLLL(pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Map LJLLLL(Aweme aweme, String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.LJLLLL(aweme, eventType, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final NearbyFragmentType LJLLLLLL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.LJLLLLLL(eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LJLZ() {
        return this.LIZ.LJLZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LJZ() {
        this.LIZ.LJZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LJZI() {
        return this.LIZ.LJZI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC1178070geY LJZL(String id, InterfaceC1001910c4Q halfDismissAbility) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(halfDismissAbility, "halfDismissAbility");
        return this.LIZ.LJZL(id, halfDismissAbility);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LL(activity);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLD(NearbySyncData nearbySyncData, String str) {
        this.LIZ.LLD(nearbySyncData, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLF(int i, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.LLF(i, pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final long LLFF() {
        return this.LIZ.LLFF();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLFFF() {
        return this.LIZ.LLFFF();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LLFII() {
        return this.LIZ.LLFII();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLFZ(SmartImageView smartImageView, String channel, String path) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ.LLFZ(smartImageView, channel, path);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLI(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LLI(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLIFFJFJJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LLIFFJFJJ(id);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLII() {
        this.LIZ.LLII();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLIIII() {
        return this.LIZ.LLIIII();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final int LLIIIILZ() {
        return this.LIZ.LLIIIILZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLIIIJ(Aweme aweme, String str) {
        return this.LIZ.LLIIIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLIIIL(C1005610cAO mobData) {
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        this.LIZ.LLIIIL(mobData);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLIIIZ() {
        this.LIZ.LLIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLIIJI(C20332214aL client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ.LLIIJI(client);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLIIJLIL(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LLIIJLIL(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLIIL(Aweme aweme, String str) {
        return this.LIZ.LLIIL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC5831029a LLIILII() {
        return this.LIZ.LLIILII();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLIILZL(Aweme aweme) {
        return this.LIZ.LLIILZL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLIIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.LLIIZ(pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLIL(String str, Aweme aweme, int i) {
        this.LIZ.LLIL(str, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLILII(Aweme aweme) {
        return this.LIZ.LLILII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLILIL(boolean z, String str, Aweme aweme, Integer num, boolean z2) {
        this.LIZ.LLILIL(z, str, aweme, num, z2);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final C20015813Dd LLILL() {
        return this.LIZ.LLILL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Map LLILLIZIL(NearbyPageType pageType, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LLILLIZIL(pageType, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final AbsGlobalNitaView LLILLJJLI() {
        return this.LIZ.LLILLJJLI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLILLL(Activity activity) {
        this.LIZ.LLILLL(activity);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLILZ() {
        return this.LIZ.LLILZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLILZIL(int i, String poiId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        return this.LIZ.LLILZIL(i, poiId);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLILZLL(InterfaceC1005790cAg<FeedShopPoiMessageStruct> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LLILZLL(listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC20802916Lw LLIZ() {
        return this.LIZ.LLIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLIZLLLIL(InterfaceC1005790cAg<LifeMallMessageStruct> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LLIZLLLIL(listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLJ(int i, String str, String str2, boolean z) {
        this.LIZ.LLJ(i, str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLJI(byte[] bArr, NearbySyncData syncData) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        this.LIZ.LLJI(bArr, syncData);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final NearbyFragmentType LLJIJIL() {
        return this.LIZ.LLJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final C0JXV LLJILJIL() {
        return this.LIZ.LLJILJIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LLJILJILJ() {
        return this.LIZ.LLJILJILJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Fragment LLJILLL() {
        return this.LIZ.LLJILLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLJJ(Fragment fragment) {
        return this.LIZ.LLJJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final NearbyFragmentType LLJJI(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LLJJI(pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final int LLJJIII(Aweme aweme) {
        return this.LIZ.LLJJIII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final List<IBridgeMethod> LLJJIJI(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return this.LIZ.LLJJIJI(factory);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLJJIJIIJIL(Fragment fragment) {
        return this.LIZ.LLJJIJIIJIL(fragment);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLJJIJIL(String str, boolean z) {
        this.LIZ.LLJJIJIL(str, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLJJJ(InterfaceC1005790cAg<FeedShopPoiMessageStruct> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LLJJJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLJJJIL(long j, String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LLJJJIL(j, id, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLJJJJ() {
        return this.LIZ.LLJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LLJJJJJIL(String str) {
        return this.LIZ.LLJJJJJIL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LLJJJJLIIL() {
        return this.LIZ.LLJJJJLIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLJJL(String str) {
        this.LIZ.LLJJL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final C2244551CmQ LLJJLIIIJLLLLLLLZ(MPFPoiSameCityComponent view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.LIZ.LLJJLIIIJLLLLLLLZ(view);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final List<LegoTask> LLJL() {
        return this.LIZ.LLJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLJLIL() {
        return this.LIZ.LLJLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLJLILLLLZIIL(LocationResult locationResult) {
        Intrinsics.checkNotNullParameter(locationResult, "locationResult");
        this.LIZ.LLJLILLLLZIIL(locationResult);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC1917900ztp LLJLL() {
        return this.LIZ.LLJLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLJLLIL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LLJLLIL(scene);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLJLLL(int i, FragmentActivity fragmentActivity, Aweme aweme, String enterFrom, String scene) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LLJLLL(i, fragmentActivity, aweme, enterFrom, scene);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLJZ(Fragment fragment) {
        return this.LIZ.LLJZ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC1005780cAf LLJZIJLIL() {
        return this.LIZ.LLJZIJLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLL(InterfaceC1005790cAg<LifeMallMessageStruct> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LLL(listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLF(Context context, int i, String str, String str2) {
        this.LIZ.LLLF(context, i, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final C1003860c7Z LLLFF(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LLLFF(pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLLFFI() {
        return this.LIZ.LLLFFI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final int LLLFZ(Aweme aweme) {
        return this.LIZ.LLLFZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Fragment LLLI() {
        return this.LIZ.LLLI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLII(Aweme aweme, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LLLII(aweme, scene, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLLIIII() {
        return this.LIZ.LLLIIII();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final JSONObject LLLIIIIL(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.LLLIIIIL(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLIIIL(C20332314aM client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ.LLLIIIL(client);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final List<BaseComponent<? extends ViewModel>> LLLIIL() {
        return this.LIZ.LLLIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLIILIL(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LLLIILIL(context, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Map<String, String> LLLIL() {
        return this.LIZ.LLLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final Object LLLILZ() {
        return this.LIZ.LLLILZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLLILZJ() {
        return this.LIZ.LLLILZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLILZLLLI(String str) {
        this.LIZ.LLLILZLLLI(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLIZZ() {
        this.LIZ.LLLIZZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLJ(String str) {
        this.LIZ.LLLJ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLLJIL() {
        return this.LIZ.LLLJIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLJL() {
        this.LIZ.LLLJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC20545415Kv LLLL(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this.LIZ.LLLL(channel);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLII(C984160bbn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.LLLLII(event);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLLLIIIILLL(Aweme aweme) {
        return this.LIZ.LLLLIIIILLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLIIL() {
        this.LIZ.LLLLIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLIILL() {
        this.LIZ.LLLLIILL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLIILLL(FragmentActivity activity, String scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LLLLIILLL(activity, scene);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLLLIL(Fragment fragment, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LLLLIL(fragment, pageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LLLLILI() {
        return this.LIZ.LLLLILI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLLLJ() {
        return this.LIZ.LLLLJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final C1BSY LLLLJI() {
        return this.LIZ.LLLLJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLL(Context context) {
        this.LIZ.LLLLL(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final LegoTask LLLLLIL() {
        return this.LIZ.LLLLLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final InterfaceC1006670cC6 LLLLLILLIL() {
        return this.LIZ.LLLLLILLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLLJIL(int i, String str, String str2) {
        this.LIZ.LLLLLJIL(i, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLLJLJLL(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LLLLLJLJLL(i, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLLL(PoiSameCityActiveResponse res) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.LIZ.LLLLLL(res);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LLLLLLIL() {
        return this.LIZ.LLLLLLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLLLJ(GuideSceneInfo guideSceneInfo) {
        this.LIZ.LLLLLLJ(guideSceneInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLLLL(NearbyBubbleStruct nearbyBubbleStruct) {
        this.LIZ.LLLLLLL(nearbyBubbleStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String LLLLLLLLL() {
        return this.LIZ.LLLLLLLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean LLLLLLLLLL() {
        return this.LIZ.LLLLLLLLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLLLLZIL(String str, String str2, NearbySyncData nearbySyncData) {
        this.LIZ.LLLLLLLZIL(str, str2, nearbySyncData);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final void LLLLLLZ(NearbyFeedStyle feedStyle) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        this.LIZ.LLLLLLZ(feedStyle);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final String getCurrentCityCode() {
        return this.LIZ.getCurrentCityCode();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final List<Object> getLynxBehaviors() {
        return this.LIZ.getLynxBehaviors();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final INearbyDataProvider getNearbyDataProvider() {
        return this.LIZ.getNearbyDataProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final long getPollingInterval() {
        return this.LIZ.getPollingInterval();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.INearbyService
    public final boolean z7() {
        return this.LIZ.z7();
    }
}
