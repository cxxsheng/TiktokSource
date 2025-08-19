package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchUseSyncFlush;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchBullet;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0Yoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889980Yoz extends AbsSearchViewHolder implements InterfaceC892700YtN, InterfaceC888830Yn8 {
    public static final /* synthetic */ int s = 0;
    public final RecyclerView h;
    public final View i;
    public AbstractC1023460cdB<?, ?> j;
    public InterfaceC861170Xjc k;
    public final SearchBackgroundConfig l;

    /* renamed from: m, reason: collision with root package name */
    public SearchBulletDelegate f2638m;
    public boolean n;
    public JSONObject o;
    public SearchBullet p;
    public String q;
    public Integer r;

    static {
        new C889990Yp0();
    }

    public C889980Yoz() {
        throw null;
    }

    @Override // X.InterfaceC888890YnE
    public final InterfaceC861170Xjc E0() {
        return this.k;
    }

    @Override // X.InterfaceC892700YtN
    public final AbstractC1023460cdB<?, ?> getModel() {
        return this.j;
    }

    @Override // X.InterfaceC892700YtN
    public final SearchBackgroundConfig getSearchBgConfig() {
        return this.l;
    }

    @Override // X.InterfaceC888830Yn8
    public final void P1() {
        SearchBulletDelegate searchBulletDelegate = this.f2638m;
        if (searchBulletDelegate != null) {
            searchBulletDelegate.onDestroy();
        }
    }

    @Override // X.InterfaceC892700YtN
    public final ItemMobParam a() {
        return LJJJIL();
    }

    @Override // X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        SearchBulletDelegate searchBulletDelegate = this.f2638m;
        if (searchBulletDelegate != null) {
            searchBulletDelegate.onViewRecycled();
        }
    }

    @Override // X.InterfaceC888890YnE
    public final void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        this.k = null;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onSearchCardStatusChanged(C889360Ynz event) {
        Aweme aweme;
        DynamicPatch dynamicPatchLIZ;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(this.q, event.LJ)) {
            return;
        }
        SearchBullet searchBullet = this.p;
        DynamicPatch dynamicPatchLIZ2 = null;
        if (searchBullet != null && (dynamicPatchLIZ = searchBullet.LIZ()) != null && (awemeList = dynamicPatchLIZ.getAwemeList()) != null) {
            aweme = awemeList.get(event.LIZIZ);
        } else {
            aweme = null;
        }
        String str = "";
        if (aweme != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
                if (aweme == null) {
                    return;
                }
            }
            if (Intrinsics.areEqual(aid, event.LIZ)) {
                try {
                    String str2 = event.LIZLLL;
                    if (Intrinsics.areEqual(str2, "video_digg") || Intrinsics.areEqual(str2, "video_digg_cancel")) {
                        C0YAL c0yalK2 = k2();
                        SearchBulletDelegate searchBulletDelegate = this.f2638m;
                        SearchBullet searchBullet2 = this.p;
                        if (searchBullet2 != null) {
                            dynamicPatchLIZ2 = searchBullet2.LIZ();
                        }
                        c0yalK2.LIZ(searchBulletDelegate, dynamicPatchLIZ2, event);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.vie.sea289", "oseacarstacha1", "org/json/JSONException", ProfileManager.VERSION);
                    InterfaceC537170KvI interfaceC537170KvI = event.LJI;
                    if (interfaceC537170KvI != null) {
                        interfaceC537170KvI.onFailed(0, e.getMessage());
                    }
                    CompletionBlock<InterfaceC889340Ynx> completionBlock = event.LJII;
                    if (completionBlock != null) {
                        String message = e.getMessage();
                        if (message != null) {
                            str = message;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str, null, 4, null);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C889980Yoz(RecyclerView recyclerView, BulletWrapperView mItemView, AbstractC1023460cdB abstractC1023460cdB) {
        super(mItemView);
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        this.h = recyclerView;
        this.i = mItemView;
        this.j = abstractC1023460cdB;
        this.k = null;
        this.l = null;
        this.n = C164700dO.LIZ;
    }

    public final void t2(SearchBullet searchBullet, HashMap<String, LynxInitDataWrapper> templateDataCache, String scene) {
        Intrinsics.checkNotNullParameter(searchBullet, "searchBullet");
        Intrinsics.checkNotNullParameter(templateDataCache, "templateDataCache");
        Intrinsics.checkNotNullParameter(scene, "scene");
        s2(searchBullet, scene, templateDataCache, null);
    }

    public final void s2(SearchBullet searchBullet, String scene, HashMap templateDataCache, JSONObject jSONObject) {
        C885570Yhs c885570Yhs;
        String rawData;
        String rawData2;
        Intrinsics.checkNotNullParameter(searchBullet, "searchBullet");
        Intrinsics.checkNotNullParameter(templateDataCache, "templateDataCache");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.p = searchBullet;
        LJJJIL();
        this.q = scene;
        System.currentTimeMillis();
        int iLIZJ = searchBullet.LIZJ();
        Integer num = this.r;
        if (num != null) {
            num.intValue();
        }
        this.r = Integer.valueOf(iLIZJ);
        LogPbBean logPbBeanLIZIZ = searchBullet.LIZIZ();
        String strValueOf = String.valueOf(iLIZJ);
        SearchBulletDelegate searchBulletDelegate = this.f2638m;
        String str = "";
        if (searchBulletDelegate != null && this.n) {
            searchBulletDelegate.LIZLLL(searchBullet.LIZ());
            searchBulletDelegate.d = Integer.valueOf(iLIZJ);
            searchBulletDelegate.u = logPbBeanLIZIZ;
            searchBulletDelegate.s = false;
            searchBulletDelegate.A = false;
            searchBulletDelegate.L1 = searchBullet.getCustomGlobalProps();
            searchBulletDelegate.V0 = Integer.valueOf(iLIZJ);
            searchBulletDelegate.LJLLJ(jSONObject);
            searchBulletDelegate.u1 = this.o;
            if ((Intrinsics.areEqual(scene, "music") && C899260Z9l.LIZ(2, scene) == 0) || ((Intrinsics.areEqual(scene, "poi") && C899260Z9l.LIZ(2, scene) == 0) || (Intrinsics.areEqual(scene, "music_create") && C899260Z9l.LIZ(2, scene) == 0))) {
                searchBulletDelegate.D = true;
                searchBulletDelegate.E = "fromUpdate";
                searchBulletDelegate.LJIJ();
                LynxInitDataWrapper lynxInitDataWrapperFromString = (LynxInitDataWrapper) templateDataCache.get(strValueOf);
                if (lynxInitDataWrapperFromString == null) {
                    LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                    DynamicPatch dynamicPatchLIZ = searchBullet.LIZ();
                    if (dynamicPatchLIZ != null && (rawData2 = dynamicPatchLIZ.getRawData()) != null) {
                        str = rawData2;
                    }
                    lynxInitDataWrapperFromString = companion.fromString(str);
                }
                searchBulletDelegate.LJJIIJZLJL(lynxInitDataWrapperFromString);
                templateDataCache.put(strValueOf, lynxInitDataWrapperFromString);
                IKitViewService iKitViewService = searchBulletDelegate.q;
                if (iKitViewService != null) {
                    iKitViewService.sendEvent("__updateTemplateData", lynxInitDataWrapperFromString);
                }
                searchBulletDelegate.LJJL();
                searchBulletDelegate.LJIILJJIL();
                if (Intrinsics.areEqual(scene, "poi") && C180400fv.LIZ) {
                    searchBulletDelegate.LJLJI();
                }
            } else {
                searchBulletDelegate.LJIILLIIL(searchBullet.LIZ(), Integer.valueOf(iLIZJ), logPbBeanLIZIZ, true, C899260Z9l.LIZ(2, scene), new C890080Yp9(SearchUseSyncFlush.LIZ(scene), iLIZJ, true, 14));
            }
        } else {
            if (C010W.LIZ) {
                c885570Yhs = new C885570Yhs(this.h);
            } else {
                c885570Yhs = null;
            }
            RecyclerView recyclerView = this.h;
            View view = this.i;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView");
            SearchBulletDelegate searchBulletDelegate2 = new SearchBulletDelegate(recyclerView, c885570Yhs, (BulletWrapperView) view, this);
            searchBulletDelegate2.LJLLJ(jSONObject);
            searchBulletDelegate2.u1 = this.o;
            searchBulletDelegate2.LJLLILLLL(scene);
            searchBulletDelegate2.V0 = Integer.valueOf(iLIZJ);
            searchBulletDelegate2.L1 = searchBullet.getCustomGlobalProps();
            searchBulletDelegate2.LJIILLIIL(searchBullet.LIZ(), Integer.valueOf(iLIZJ), logPbBeanLIZIZ, false, 2, new C890080Yp9(SearchUseSyncFlush.LIZ(scene), iLIZJ, true, 14));
            LynxInitDataWrapper.Companion companion2 = LynxInitDataWrapper.Companion;
            DynamicPatch dynamicPatchLIZ2 = searchBullet.LIZ();
            if (dynamicPatchLIZ2 != null && (rawData = dynamicPatchLIZ2.getRawData()) != null) {
                str = rawData;
            }
            LynxInitDataWrapper lynxInitDataWrapperFromString2 = companion2.fromString(str);
            searchBulletDelegate2.LJJIIJZLJL(lynxInitDataWrapperFromString2);
            templateDataCache.put(strValueOf, lynxInitDataWrapperFromString2);
            this.f2638m = searchBulletDelegate2;
        }
        DynamicPatch dynamicPatchLIZ3 = searchBullet.LIZ();
        if (dynamicPatchLIZ3 != null) {
            dynamicPatchLIZ3.getSchema();
        }
        System.currentTimeMillis();
    }
}
