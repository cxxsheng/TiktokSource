package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ISearchXProvider;
import com.ss.android.ugc.aweme.search.IVisualSearchService;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiOriginalPageRouterService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiRouterService;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import com.ss.android.ugc.aweme.search.episode.IEpisodeProvider;
import com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchLiveStatusPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchPoiResultDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import com.ss.android.ugc.aweme.search.op.api.ISearchInitService;
import com.ss.android.ugc.aweme.search.op.api.ISearchJson;
import com.ss.android.ugc.aweme.search.op.api.ISearchSettings;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken;
import com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext;
import com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import com.ss.android.ugc.aweme.service.ISearchRouteService;
import com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService;
import com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.views.MentionTextView;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1IUN, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IUN implements ISearchService {
    public static final C1IUN LIZJ = new C1IUN();
    public final /* synthetic */ SearchServiceDelegate LIZIZ = SearchServiceDelegate.LIZIZ;

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void A(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.A(root, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void B(Aweme aweme, String str) {
        this.LIZIZ.B(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void C() {
        this.LIZIZ.C();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchPartShowService D() {
        return this.LIZIZ.D();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String E() {
        return this.LIZIZ.E();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0Y0O F() {
        return this.LIZIZ.F();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean G(Aweme aweme) {
        return this.LIZIZ.G(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void H(Object obj) {
        this.LIZIZ.H(obj);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<Class<? extends IDLXBridgeMethod>> I() {
        return this.LIZIZ.I();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean J() {
        return this.LIZIZ.J();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String K(int i) {
        return this.LIZIZ.K(i);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void L(C1191020gzR startParam) {
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        this.LIZIZ.L(startParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LIZ() {
        this.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351340lA1 LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LIZJ(DMTJsBridge dmtJsBridge, WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        this.LIZIZ.LIZJ(dmtJsBridge, contextRef);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final AbstractC1023460cdB<?, ?> LIZLLL(InterfaceC411160FxX dataFetcher, List<? extends Aweme> awemes, boolean z) {
        Intrinsics.checkNotNullParameter(dataFetcher, "dataFetcher");
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        return this.LIZIZ.LIZLLL(dataFetcher, awemes, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final int LJ(DynamicPatch dynamicPatch) {
        return this.LIZIZ.LJ(dynamicPatch);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchServiceAttendant
    public final InterfaceC1333260kgr LJFF() {
        return this.LIZIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJJIII(Aweme aweme, String str) {
        this.LIZIZ.LJJIII(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLJLLL(long j, long j2) {
        this.LIZIZ.LJLJLLL(j, j2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLL(FragmentActivity fragmentActivity) {
        this.LIZIZ.LJLL(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLLI(Aweme aweme, Context context, String str, View view, Boolean bool) {
        this.LIZIZ.LJLLI(aweme, context, str, view, bool);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLILLLL() {
        return this.LIZIZ.LJLLILLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLJ(Activity activity) {
        return this.LIZIZ.LJLLJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LJLLL(String path, String key, Map<String, ? extends Object> requestParams) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LIZIZ.LJLLL(path, key, requestParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLLL(Aweme aweme) {
        return this.LIZIZ.LJLLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLLLLLL(Aweme aweme) {
        return this.LIZIZ.LJLLLLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LJLZ(FragmentActivity fragmentActivity, View view, Aweme aweme, String str, ISearchService.HandleProfileCardClick4aiTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        return this.LIZIZ.LJLZ(fragmentActivity, view, aweme, str, tab);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchAiOriginalPageRouterService LJZ() {
        return this.LIZIZ.LJZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchGuessTouchPrefetchHelper LJZI() {
        return this.LIZIZ.LJZI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final LegoTask LJZL() {
        return this.LIZIZ.LJZL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1070720drP LL() {
        return this.LIZIZ.LL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLD(boolean z) {
        return this.LIZIZ.LLD(z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLF() {
        this.LIZIZ.LLF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchXProvider LLFF() {
        return this.LIZIZ.LLFF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFFF(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LLFFF(root, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFII(boolean z) {
        this.LIZIZ.LLFII(z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLFZ(int i, String status, String str, String awemeType, String enterFrom) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZIZ.LLFZ(i, status, str, awemeType, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchAiRouterService LLI() {
        return this.LIZIZ.LLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final HashMap<String, ArrayList<Comment>> LLIFFJFJJ() {
        return this.LIZIZ.LLIFFJFJJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLII() {
        return this.LIZIZ.LLII();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SmartRoute LLIIII(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZIZ.LLIIII(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchEnterParam LLIIIILZ() {
        return this.LIZIZ.LLIIIILZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIIJ() {
        this.LIZIZ.LLIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C1430510nDi LLIIIL(Uri uri) {
        return this.LIZIZ.LLIIIL(uri);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC20711315uO LLIIIZ() {
        return this.LIZIZ.LLIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIJI(View view, View view2) {
        this.LIZIZ.LLIIJI(view, view2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIJLIL(FragmentActivity fragmentActivity, Object obj, Map<String, String> map) {
        this.LIZIZ.LLIIJLIL(fragmentActivity, obj, map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIL() {
        this.LIZIZ.LLIIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIILII(String str) {
        this.LIZIZ.LLIILII(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIILZL(Aweme aweme, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZIZ.LLIILZL(aweme, z, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIIZ(WeakReference<Activity> weakReference) {
        this.LIZIZ.LLIIZ(weakReference);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351250l9s LLIL(AbstractC1023460cdB<?, ?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZIZ.LLIL(model);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILII(long j) {
        this.LIZIZ.LLILII(j);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchInterDataPrefetchHelper LLILIL() {
        return this.LIZIZ.LLILIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILL(String str, Map<String, ? extends Set<String>> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LLILL(str, params, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Bitmap LLILLIZIL() {
        return this.LIZIZ.LLILLIZIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1210770hVI LLILLJJLI() {
        return this.LIZIZ.LLILLJJLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLILLL(String searchSource) {
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        return this.LIZIZ.LLILLL(searchSource);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1220510hl0 LLILZ() {
        return this.LIZIZ.LLILZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Float LLILZIL(String str) {
        return this.LIZIZ.LLILZIL(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLILZLL(int i, View view) {
        this.LIZIZ.LLILZLL(i, view);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLIZ(Context context, VisualTextSearchEnterParams enterParams, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        this.LIZIZ.LLIZ(context, enterParams, bitmap);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final FrameLayout LLIZLLLIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.LLIZLLLIL(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IHeaderViewDependency LLJ(Fragment fragment, Comment comment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(comment, "comment");
        return this.LIZIZ.LLJ(fragment, comment);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONArray LLJI() {
        return this.LIZIZ.LLJI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJIJIL() {
        this.LIZIZ.LLJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<QUIModule> LLJILJIL(Aweme aweme) {
        return this.LIZIZ.LLJILJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1169670gR0 LLJILJILJ() {
        return this.LIZIZ.LLJILJILJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLJILLL(Aweme aweme) {
        return this.LIZIZ.LLJILLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC2258751DMg LLJJ(Context context, ChooseMusicFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.LLJJ(context, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJI(Context context, CharSequence text, List<? extends TextExtraStruct> structs, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(structs, "structs");
        this.LIZIZ.LLJJI(context, text, structs, map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJIII() {
        return this.LIZIZ.LLJJIII();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJIJI(String tagId, boolean z) {
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        this.LIZIZ.LLJJIJI(tagId, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJIJIIJIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZIZ.LLJJIJIIJIL(aid);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLJJIJIL() {
        return this.LIZIZ.LLJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJJ() {
        return this.LIZIZ.LLJJJ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJJIL(String str) {
        return this.LIZIZ.LLJJJIL(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJJJ(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZIZ.LLJJJJ(param);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Fragment LLJJJJJIL(C1191080gzX enterParam) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        return this.LIZIZ.LLJJJJJIL(enterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJJJJLIIL(int i, View view, View view2, View view3, View view4, AppBarLayout appBarLayout, View view5, Fragment fragment) {
        this.LIZIZ.LLJJJJLIIL(i, view, view2, view3, view4, appBarLayout, view5, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJJL() {
        return this.LIZIZ.LLJJL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Class<? extends CommonPageFragment> LLJJLIIIJLLLLLLLZ() {
        return this.LIZIZ.LLJJLIIIJLLLLLLLZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJL(List<String> aidList) {
        Intrinsics.checkNotNullParameter(aidList, "aidList");
        this.LIZIZ.LLJL(aidList);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLJLIL(int i) {
        return this.LIZIZ.LLJLIL(i);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJLILLLLZIIL() {
        return this.LIZIZ.LLJLILLLLZIIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJLL(String streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        this.LIZIZ.LLJLL(streamData);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJLLIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZIZ.LLJLLIL(aid);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLJLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZIZ.LLJLLL(activity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJZ(int i, String str, View view) {
        this.LIZIZ.LLJZ(i, str, view);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLJZIJLIL(Context context, CharSequence text, List<? extends TextExtraStruct> structs, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(structs, "structs");
        this.LIZIZ.LLJZIJLIL(context, text, structs, z, map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLL(Comment comment, Function1<? super C1060930dbc, Unit> callback) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LLL(comment, callback);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchLiveStatusPrefetchHelper LLLF() {
        return this.LIZIZ.LLLF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLFF() {
        return this.LIZIZ.LLLFF();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLFFI() {
        return this.LIZIZ.LLLFFI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod LLLFZ(IESJsBridge iESJsBridge) {
        return this.LIZIZ.LLLFZ(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLI() {
        return this.LIZIZ.LLLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchMobEventService LLLII() {
        return this.LIZIZ.LLLII();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLIIII() {
        return this.LIZIZ.LLLIIII();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1351250l9s LLLIIIIL(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        return this.LIZIZ.LLLIIIIL(abstractC1023460cdB);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Intent LLLIIIL(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZIZ.LLLIIIL(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIIL(C1200960hFT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LLLIIL(params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIILIL() {
        this.LIZIZ.LLLIILIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLIL(Fragment fragment, long j, long j2) {
        this.LIZIZ.LLLIL(fragment, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLILZ(float f, String str) {
        this.LIZIZ.LLLILZ(f, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<Aweme> LLLILZJ(int i) {
        return this.LIZIZ.LLLILZJ(i);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLILZLLLI(ContextProviderFactory contextProviderFactory, JSONObject params) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LLLILZLLLI(contextProviderFactory, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC872060Y2v LLLIZZ() {
        return this.LIZIZ.LLLIZZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLJ(String str) {
        return this.LIZIZ.LLLJ(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1191300gzt LLLJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.LLLJIL(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLJL(Object obj) {
        this.LIZIZ.LLLJL(obj);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLL(VideoItemParams videoItemParams) {
        this.LIZIZ.LLLL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLII(int i, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZIZ.LLLLII(i, list);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIIIILLL(VideoItemParams videoItemParams) {
        this.LIZIZ.LLLLIIIILLL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIIL(int i, View view, View view2, View view3, View view4, AppBarLayout appBarLayout, View view5, Fragment fragment) {
        this.LIZIZ.LLLLIIL(i, view, view2, view3, view4, appBarLayout, view5, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLIILL() {
        this.LIZIZ.LLLLIILL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLIILLL() {
        return this.LIZIZ.LLLLIILLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<QUIModule> LLLLIL(Aweme aweme) {
        return this.LIZIZ.LLLLIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLILI() {
        this.LIZIZ.LLLLILI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod LLLLJ(IESJsBridge iESJsBridge) {
        return this.LIZIZ.LLLLJ(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLJI(Context context, User user) {
        return this.LIZIZ.LLLLJI(context, user);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final int LLLLL(String str) {
        return this.LIZIZ.LLLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String[] LLLLLIL() {
        return this.LIZIZ.LLLLLIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Observable LLLLLILLIL() {
        return this.LIZIZ.LLLLLILLIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLLLJIL() {
        return this.LIZIZ.LLLLLJIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLJLJLL(Context activity, VisualSearchParams params, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LLLLLJLJLL(activity, params, bitmap);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchRouteService LLLLLL() {
        return this.LIZIZ.LLLLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLIL(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZIZ.LLLLLLIL(map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLJ(Aweme aweme, ItemMobParam itemMobParam) {
        this.LIZIZ.LLLLLLJ(aweme, itemMobParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLL(FragmentActivity fragmentActivity, SmartRoute smartRoute) {
        Intrinsics.checkNotNullParameter(smartRoute, "smartRoute");
        this.LIZIZ.LLLLLLL(fragmentActivity, smartRoute);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLLLL(Bitmap bitmap, Function2<? super Boolean, ? super Boolean, Unit> performClick) {
        Intrinsics.checkNotNullParameter(performClick, "performClick");
        this.LIZIZ.LLLLLLLLL(bitmap, performClick);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLLLLL(FragmentActivity context, Object videoItemParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZIZ.LLLLLLLLLL(context, videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1655880t5D LLLLLLLZIL() {
        return this.LIZIZ.LLLLLLLZIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLLLZ(Context context, Aweme aweme, String str, String str2) {
        this.LIZIZ.LLLLLLZ(context, aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String LLLLLLZZ(Aweme aweme) {
        return this.LIZIZ.LLLLLLZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final SearchResultParam LLLLLZ(Context context, String uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZIZ.LLLLLZ(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1167330gNE LLLLLZIL() {
        return this.LIZIZ.LLLLLZIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0YG3 LLLLLZL() {
        return this.LIZIZ.LLLLLZL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Runnable LLLLZ(SearchEnterParam searchEnterParam) {
        return this.LIZIZ.LLLLZ(searchEnterParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchGoldService LLLLZI() {
        return this.LIZIZ.LLLLZI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZIL(Aweme aweme) {
        this.LIZIZ.LLLLZIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLLZLL() {
        return this.LIZIZ.LLLLZLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZLLIL(Aweme aweme, String str) {
        this.LIZIZ.LLLLZLLIL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLLZLLLI() {
        this.LIZIZ.LLLLZLLLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchResultStatistics LLLZ() {
        return this.LIZIZ.LLLZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZI(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZIZ.LLLZI(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZIIL(Activity activity, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        this.LIZIZ.LLLZIIL(activity, searchResultParam);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZIL(Aweme consumeAweme) {
        Intrinsics.checkNotNullParameter(consumeAweme, "consumeAweme");
        this.LIZIZ.LLLZIL(consumeAweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZL(Challenge challenge, TextExtraStruct textExtraStruct) {
        return this.LIZIZ.LLLZL(challenge, textExtraStruct);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLLZLL() {
        return this.LIZIZ.LLLZLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Aweme LLLZLZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.LIZIZ.LLLZLZ(data);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final AbstractPreloadForecastContext LLLZZ(String keyword, String searchSource, String scene, String str, String str2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZIZ.LLLZZ(keyword, searchSource, scene, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLLZZIL(FragmentActivity fragmentActivity, VideoItemParams videoItemParams, Map map) {
        this.LIZIZ.LLLZZIL(fragmentActivity, videoItemParams, map);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchPoiResultDataPrefetchHelper LLZ() {
        return this.LIZIZ.LLZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean LLZIL(Aweme aweme, String str) {
        return this.LIZIZ.LLZIL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchExperimentService LLZILL() {
        return this.LIZIZ.LLZILL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Map<String, String> LLZL(Context context, Aweme aweme) {
        return this.LIZIZ.LLZL(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1894300zHl LLZLI() {
        return this.LIZIZ.LLZLI();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZLL(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LLZLL(root, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZLLIL() {
        this.LIZIZ.LLZLLIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final View LLZLLLL() {
        return this.LIZIZ.LLZLLLL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final Task LLZZ(Aweme aweme, String str) {
        return this.LIZIZ.LLZZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC878110YQc LLZZJLIL() {
        return this.LIZIZ.LLZZJLIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZZLLIL(int i) {
        this.LIZIZ.LLZZLLIL(i);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final BaseComponentGroup<? extends ViewModel> LLZZZIL() {
        return this.LIZIZ.LLZZZIL();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void LLZZZZ(ViewGroup root, Aweme aweme, VideoCommentPageParam params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LLZZZZ(root, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1072010dtU M() {
        return this.LIZIZ.M();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean N(MotionEvent motionEvent, View v, Aweme aweme, String str, String str2, boolean z, boolean z2, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, Unit> onSearchClick) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(onSearchClick, "onSearchClick");
        return this.LIZIZ.N(motionEvent, v, aweme, str, str2, z, z2, onSearchClick);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void O(Context context, MentionTextView mentionTextView, Aweme aweme, String str) {
        this.LIZIZ.O(context, mentionTextView, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void P(String str) {
        this.LIZIZ.P(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final WeakReference<Activity> Q() {
        return this.LIZIZ.Q();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void R(String str) {
        this.LIZIZ.R(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C1DNK S(SearchChooseMusicExtraInfo extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        return this.LIZIZ.S(extraInfo);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean T() {
        return this.LIZIZ.T();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IEpisodeProvider U(IEpisodeProvider.EpisodeType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZIZ.U(type);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IBridgeMethod V(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return this.LIZIZ.V(contextProviderFactory);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean W(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return this.LIZIZ.W(className);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void X(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.X(activity, listener);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IJavaMethod Y(IESJsBridge iESJsBridge) {
        return this.LIZIZ.Y(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final long Z(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        return this.LIZIZ.Z(qContext);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void a(Activity activity, InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.a(activity, listener);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void a0(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.LIZIZ.a0(v);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean b(Context context) {
        return this.LIZIZ.b(context);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void c(int i, int i2) {
        this.LIZIZ.c(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONObject coverSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZIZ.coverSearchHistoryData(params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean d(String str) {
        return this.LIZIZ.d(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1075960dzr e(FragmentActivity fragmentActivity) {
        return this.LIZIZ.e(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void f(String predictId, String cancelReason) {
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
        this.LIZIZ.f(predictId, cancelReason);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final IVisualSearchService g() {
        return this.LIZIZ.g();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1191280gzr getExperimentApi() {
        return this.LIZIZ.getExperimentApi();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final JSONObject getSearchHistoryData(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZIZ.getSearchHistoryData(params);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String getSearchId(String str) {
        return this.LIZIZ.getSearchId(str);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String getSearchSessionId() {
        return this.LIZIZ.getSearchSessionId();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchJson h() {
        return this.LIZIZ.h();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void i() {
        this.LIZIZ.i();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchInitService initService() {
        return this.LIZIZ.initService();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC2359801HIx j() {
        return this.LIZIZ.j();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchTvSelectionService k() {
        return this.LIZIZ.k();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final C0Y1Q l() {
        return this.LIZIZ.l();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchLegacyService legacyService() {
        return this.LIZIZ.legacyService();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final View m(int i, ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return this.LIZIZ.m(i, root);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String n() {
        return this.LIZIZ.n();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final <T> T niceSearch(SearchServiceToken token, AbstractSearchRequest<T> request) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(request, "request");
        return (T) this.LIZIZ.niceSearch(token, request);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void o(ItemMobParam itemMobParam, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZIZ.o(itemMobParam, aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        return this.LIZIZ.onInterceptRoute(context, routeIntent);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void p(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.LIZIZ.p(e);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void q(Context context, JSONObject jSONObject) {
        this.LIZIZ.q(context, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ItemMobParam r() {
        return this.LIZIZ.r();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1296560jjf s(InterfaceC1191310gzu componentContext) {
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        return this.LIZIZ.s(componentContext);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void sendEnterPersonalDetailForAddFriend(int i, String keyword, int i2, String str, String uid, String enterMethod, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZIZ.sendEnterPersonalDetailForAddFriend(i, keyword, i2, str, uid, enterMethod, str2, bool);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void sendFollowEvent(C1191630h0Q searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        this.LIZIZ.sendFollowEvent(searchParams);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchSettings settingsService() {
        return this.LIZIZ.settingsService();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final InterfaceC1189660gxF t() {
        return this.LIZIZ.t();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void u(Context context, User user, String str, Bundle bundle) {
        this.LIZIZ.u(context, user, str, bundle);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final List<IBridgeMethod> v(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return this.LIZIZ.v(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final String w() {
        return this.LIZIZ.w();
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final boolean x(Aweme aweme) {
        return this.LIZIZ.x(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final void y(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZIZ.y(action);
    }

    @Override // com.ss.android.ugc.aweme.search.ISearchService
    public final ISearchCaptionHelper z() {
        return this.LIZIZ.z();
    }
}
