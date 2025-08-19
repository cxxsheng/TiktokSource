package Y;

import X.C04GS;
import X.C0YVY;
import X.C0YVZ;
import X.C0Z0P;
import X.C0Z0R;
import X.C0Z16;
import X.C0Z4V;
import X.C0ZD8;
import X.C0ZDW;
import X.C0ZHL;
import X.C1020003s3;
import X.C1162460gFN;
import X.C1163530gH6;
import X.C1163630gHG;
import X.C1163990gHq;
import X.C1165780gKj;
import X.C1167620gNh;
import X.C1167800gNz;
import X.C1169170gQC;
import X.C1172020gUn;
import X.C1172670gVq;
import X.C1175810gau;
import X.C1178580gfN;
import X.C1181120gjT;
import X.C1181130gjU;
import X.C1184720gpH;
import X.C1186550gsE;
import X.C1191010gzQ;
import X.C1193100h2n;
import X.C1195240h6F;
import X.C1200500hEj;
import X.C1202130hHM;
import X.C1204920hLr;
import X.C1205140hMD;
import X.C1205590hMw;
import X.C1210370hUe;
import X.C1210460hUn;
import X.C1210670hV8;
import X.C1214790hbm;
import X.C1215010hc8;
import X.C1215060hcD;
import X.C1219210hiu;
import X.C1230950i1q;
import X.C874120YAt;
import X.C880720Ya3;
import X.C882340Ycf;
import X.C884300Yfp;
import X.C888020Ylp;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC1191300gzt;
import X.InterfaceC1200440hEd;
import X.InterfaceC1202760hIN;
import X.InterfaceC1203780hK1;
import X.InterfaceC1203970hKK;
import X.InterfaceC1204510hLC;
import X.InterfaceC1208490hRc;
import X.InterfaceC1210430hUk;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC897950Z4k;
import X.InterfaceC900500ZEf;
import X.RunnableC1186540gsD;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.deeplink.ISearchLuckyService;
import com.ss.android.ugc.aweme.deeplink.Task;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchRecyclerViewAnimAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.MobForAmpleShowManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.RecordType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.CommonRequestParamsModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneDecorationRemoveFlag;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.partshow.helper.delegate.SearchPartShowVideoPlayDelegate;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.QueryState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalAskBubbleModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiCommandHandleViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SearchAiSseNetworkModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.performance.AiChatPerformanceModule;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateDataPrefetchAbility;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment;
import com.ss.android.ugc.aweme.search.visualsearch.ability.VisualSearchFeelGoodAbility;
import com.ss.android.ugc.aweme.searchresultparam.module.SearchResultParamModule;
import com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.SearchAiStreamControlVM;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class AObjectS82S0200000_26 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
        }
    }

    public static final void onChanged$18(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        C1163630gHG c1163630gHG = (C1163630gHG) aObjectS82S0200000_26.l0;
        c1163630gHG.LIZ.invoke(obj, ((C1167620gNh) aObjectS82S0200000_26.l1).d);
    }

    public static final void onChanged$19(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        ((PhotoSearchFragment) aObjectS82S0200000_26.l0).CV(((Ref.LongRef) aObjectS82S0200000_26.l1).element);
    }

    public static final void onChanged$20(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        ((PhotoSearchV1Fragment) aObjectS82S0200000_26.l0).CV(((Ref.LongRef) aObjectS82S0200000_26.l1).element);
    }

    public static final void onChanged$12(AObjectS82S0200000_26 aObjectS82S0200000_26, Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        C0ZHL c0zhlB0 = ((SearchAiSseNetworkModule) aObjectS82S0200000_26.l0).B0();
        if (c0zhlB0 != null && C897930Z4i.LIZ(c0zhlB0)) {
            return;
        }
        ((Observer) aObjectS82S0200000_26.l1).onChanged(t2);
    }

    public static final void onChanged$13(AObjectS82S0200000_26 aObjectS82S0200000_26, Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        C0ZHL c0zhlB0 = ((SearchAiSseNetworkModule) aObjectS82S0200000_26.l0).B0();
        if (c0zhlB0 != null && C897930Z4i.LIZ(c0zhlB0)) {
            return;
        }
        ((Observer) aObjectS82S0200000_26.l1).onChanged(t2);
    }

    public static final void onChanged$16(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            float y = ((C1230950i1q) aObjectS82S0200000_26.l0).getY();
            if (y != 0.0f) {
                ((SearchBackServiceImpl) aObjectS82S0200000_26.l1).LJ = y;
            }
        }
    }

    public static final void onChanged$21(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            VisualSearchFeelGoodAbility visualSearchFeelGoodAbility = (VisualSearchFeelGoodAbility) aObjectS82S0200000_26.l0;
            FeelGoodEntranceParams feelGoodEntranceParams = (FeelGoodEntranceParams) aObjectS82S0200000_26.l1;
            if (!bool.booleanValue()) {
                visualSearchFeelGoodAbility.LJIIIZ(feelGoodEntranceParams);
                visualSearchFeelGoodAbility.e.removeObserver(aObjectS82S0200000_26);
            }
        }
    }

    public static final void onChanged$25(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            C1195240h6F c1195240h6F = (C1195240h6F) aObjectS82S0200000_26.l0;
            FeelGoodEntranceParams feelGoodEntranceParams = (FeelGoodEntranceParams) aObjectS82S0200000_26.l1;
            if (!bool.booleanValue()) {
                c1195240h6F.LJIL(feelGoodEntranceParams);
                c1195240h6F.n.removeObserver(aObjectS82S0200000_26);
            }
        }
    }

    public static final void onChanged$17(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        SearchIntermediateDataPrefetchAbility searchIntermediateDataPrefetchAbility = (SearchIntermediateDataPrefetchAbility) aObjectS82S0200000_26.l0;
        AnnieXLynxView annieXLynxView = (AnnieXLynxView) aObjectS82S0200000_26.l1;
        searchIntermediateDataPrefetchAbility.getClass();
        SearchIntermediateDataPrefetchAbility.LJIJ(annieXLynxView);
        SearchIntermediatePrefetcher searchIntermediatePrefetcher = SearchIntermediatePrefetcher.LIZIZ;
        MutableLiveData mutableLiveData = SearchIntermediatePrefetcher.LJ;
        if (SearchIntermediatePrefetcher.LIZJ((Map) mutableLiveData.getValue())) {
            mutableLiveData.removeObserver(aObjectS82S0200000_26);
            if (Intrinsics.areEqual(((SearchIntermediateDataPrefetchAbility) aObjectS82S0200000_26.l0).h, aObjectS82S0200000_26)) {
                ((SearchIntermediateDataPrefetchAbility) aObjectS82S0200000_26.l0).h = null;
            }
        }
    }

    public static final void onChanged$22(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        C1172670gVq c1172670gVq;
        String strLJIIJ = C897930Z4i.LJIIJ((C0ZHL) aObjectS82S0200000_26.l0);
        if (((C0Z16) obj).LIZIZ == LoadState.SUCCESS && strLJIIJ != null && (c1172670gVq = (C1172670gVq) ((SearchResultParamModule) aObjectS82S0200000_26.l1).e.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIJ);
            sb.append(" 垂搜页面搜索请求结束");
            C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
            c1172670gVq.b.remove(strLJIIJ);
        }
    }

    public static final void onChanged$8(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        Function0<Unit> function0;
        MutableLiveData<Boolean> mutableLiveData;
        if (obj == ShowState.STATE_FULL) {
            ((SearchPartShowVideoPlayDelegate) aObjectS82S0200000_26.l0).LIZLLL();
            C0YVY c0yvyLIZ = C0YVZ.LIZ((FragmentActivity) aObjectS82S0200000_26.l1);
            if (c0yvyLIZ != null && (mutableLiveData = c0yvyLIZ.a) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ((FragmentActivity) aObjectS82S0200000_26.l1);
            if (c1163530gH6LIZ != null && (function0 = c1163530gH6LIZ.c) != null) {
                function0.invoke();
            }
        }
    }

    public static final void onChanged$0(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        int iIntValue;
        Integer num = (Integer) obj;
        if (num != null) {
            C1219210hiu c1219210hiu = (C1219210hiu) aObjectS82S0200000_26.l0;
            C1167800gNz c1167800gNz = (C1167800gNz) aObjectS82S0200000_26.l1;
            int iIntValue2 = num.intValue();
            if (C1219210hiu.LJII(c1219210hiu.LJII)) {
                if (iIntValue2 != 0) {
                    if (iIntValue2 != 1 && iIntValue2 != 2) {
                        return;
                    }
                    EventBusWrapper.post(new C1162460gFN(true, false));
                    c1167800gNz.Zk1(false);
                    return;
                }
                Integer value = c1219210hiu.LIZJ().tl1().getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue != C1165780gKj.LIZIZ) {
                    return;
                }
                if (c1219210hiu.LJIJ) {
                    if (c1219210hiu.LJIILIIL >= c1219210hiu.LJIIZILJ / 2) {
                        EventBusWrapper.post(new C1162460gFN(true, false));
                    } else {
                        EventBusWrapper.post(new C1162460gFN(false, false));
                    }
                }
                c1167800gNz.Zk1(true);
            }
        }
    }

    public static final void onChanged$1(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        Integer num = (Integer) obj;
        boolean z = true;
        if (num.intValue() > 0) {
            EventBusWrapper.post(new C1162460gFN(true, false));
        } else {
            C1219210hiu c1219210hiu = (C1219210hiu) aObjectS82S0200000_26.l0;
            if (c1219210hiu.LJIILIIL >= c1219210hiu.LJIIZILJ / 2) {
                EventBusWrapper.post(new C1162460gFN(true, false));
            } else {
                EventBusWrapper.post(new C1162460gFN(false, false));
            }
        }
        if (((C1219210hiu) aObjectS82S0200000_26.l0).LJIJ) {
            C1167800gNz c1167800gNz = (C1167800gNz) aObjectS82S0200000_26.l1;
            if (num.intValue() != C1165780gKj.LIZIZ) {
                z = false;
            }
            c1167800gNz.Zk1(z);
        }
    }

    public static final void onChanged$26(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) throws JSONException {
        String str;
        IEvent iEvent;
        Boolean bool = (Boolean) obj;
        C1169170gQC c1169170gQC = (C1169170gQC) aObjectS82S0200000_26.l0;
        BulletContainerView bulletContainerView = c1169170gQC.LIZIZ;
        if (bulletContainerView != null) {
            final String str2 = c1169170gQC.LIZJ;
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("height", UIUtils.px2dip(((Fragment) aObjectS82S0200000_26.l1).getActivity(), KeyboardUtils.getKeyBoardHeightInPx()));
            if (bool.booleanValue()) {
                str = "show";
            } else {
                str = "hide";
            }
            jSONObject.put("status", str);
            if (Intrinsics.areEqual(str2, "keyboardStatusChange")) {
                iEvent = new IEvent(str2, jSONObject) { // from class: X.0gQP
                    public final String LIZ;
                    public final JSONObject LIZIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        this.LIZ = str2;
                        this.LIZIZ = jSONObject;
                    }
                };
            } else {
                iEvent = new IEvent(str2, jSONObject) { // from class: X.0gQH
                    public final String LIZ;
                    public final JSONObject LIZIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(str2, "event");
                        this.LIZ = "notification";
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("eventName", str2);
                        jSONObject2.put("data", jSONObject);
                        this.LIZIZ = jSONObject2;
                    }
                };
            }
            bulletContainerView.onEvent(iEvent);
        }
    }

    public static final void onChanged$3(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        C1186550gsE c1186550gsE;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0;
        RecyclerViewAbstract recyclerViewAbstractE;
        String strLJIIIIZZ;
        C0Z16 c0z16 = (C0Z16) obj;
        RequestType requestType = c0z16.LIZ;
        RequestType requestType2 = RequestType.REFRESH;
        if (requestType == requestType2 && c0z16.LIZIZ == LoadState.START && (strLJIIIIZZ = C897930Z4i.LJIIIIZZ((C0ZHL) aObjectS82S0200000_26.l0)) != null) {
            Lazy<MobForAmpleShowManager> lazy = MobForAmpleShowManager.LIZLLL;
            C0ZD8.LIZ().LIZIZ(strLJIIIIZZ);
        }
        if (c0z16.LIZIZ == LoadState.FINISH && c0z16.LIZ == requestType2 && (interfaceC891850Ys0 = (c1186550gsE = (C1186550gsE) aObjectS82S0200000_26.l1).d) != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
            recyclerViewAbstractE.LJIJI(new RunnableC1186540gsD(c1186550gsE, interfaceC891850Ys0));
        }
    }

    public static final void onChanged$5(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        String keyword;
        InterfaceC897950Z4k interfaceC897950Z4k;
        if (((C0Z16) obj).LIZIZ == LoadState.START) {
            ActivityResultCaller activityResultCaller = ((C0ZHL) aObjectS82S0200000_26.l0).LIZIZ;
            SearchResultParam searchResultParamUT = null;
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                searchResultParamUT = interfaceC897950Z4k.UT();
            }
            CommonRequestParamsModule commonRequestParamsModule = (CommonRequestParamsModule) aObjectS82S0200000_26.l1;
            String searchSource = commonRequestParamsModule.i;
            if (searchResultParamUT == null || (keyword = searchResultParamUT.getKeyword()) == null) {
                keyword = "";
            }
            Intrinsics.checkNotNullParameter(searchSource, "searchSource");
            C0ZDW c0zdw = commonRequestParamsModule.f;
            if (c0zdw != null) {
                Intrinsics.checkNotNull(c0zdw);
                if (TextUtils.isEmpty(c0zdw.d)) {
                    C0ZDW c0zdw2 = commonRequestParamsModule.f;
                    Intrinsics.checkNotNull(c0zdw2);
                    c0zdw2.d = searchSource;
                    C0ZDW c0zdw3 = commonRequestParamsModule.f;
                    Intrinsics.checkNotNull(c0zdw3);
                    c0zdw3.e = keyword;
                }
            }
        }
    }

    public static final void onChanged$11(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        Object next;
        SearchAiStreamViewModel searchAiStreamViewModelDl1;
        Integer numValueOf;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        Object obj2;
        int iIntValue;
        FeedModel feedModel;
        Integer statusCode;
        C0Z16 c0z16 = (C0Z16) obj;
        int iLIZ = C0Z0R.LIZ(c0z16.LIZLLL);
        C0Z4V c0z4vI0 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).I0();
        String str = null;
        if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
            aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iLIZ);
            if (aiCardClientDataHolderLJLIL != null) {
                C1202130hHM.LIZIZ().storeString("last_search_source", aiCardClientDataHolderLJLIL.o);
                aiCardClientDataHolderLJLIL.LJIIL(QueryState.STREAMING);
                aiCardClientDataHolderLJLIL.LJII().setTs_receive_answer(System.currentTimeMillis());
                C1184720gpH<?> c1184720gpH = c0z16.LJI;
                if (c1184720gpH != null) {
                    obj2 = c1184720gpH.LIZIZ;
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof FeedModel) && (feedModel = (FeedModel) obj2) != null && (statusCode = feedModel.getStatusCode()) != null) {
                    iIntValue = statusCode.intValue();
                } else {
                    iIntValue = 0;
                }
                aiCardClientDataHolderLJLIL.LJII().setReceive_answer_status(Integer.valueOf(iIntValue));
            }
        } else {
            aiCardClientDataHolderLJLIL = null;
        }
        Iterator<T> it = ((C0ZHL) aObjectS82S0200000_26.l1).LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1204510hLC) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1204510hLC)) {
            next = null;
        }
        InterfaceC1204510hLC interfaceC1204510hLC = (InterfaceC1204510hLC) next;
        if (interfaceC1204510hLC != null) {
            interfaceC1204510hLC.t0();
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).L0();
        if (searchAiStreamControlManageVML0 != null && (searchAiStreamViewModelDl1 = searchAiStreamControlManageVML0.dl1()) != null) {
            if (aiCardClientDataHolderLJLIL != null) {
                numValueOf = Integer.valueOf(aiCardClientDataHolderLJLIL.a);
                str = aiCardClientDataHolderLJLIL.c;
            } else {
                numValueOf = null;
            }
            searchAiStreamViewModelDl1.b.put(str, numValueOf);
            searchAiStreamViewModelDl1.bl1(numValueOf, AiStreamState.TOKEN_ANALYZE);
        }
    }

    public static final void onChanged$14(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        C1172020gUn c1172020gUn;
        String str;
        Object next;
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ;
        C1172020gUn c1172020gUn2;
        C0Z16 c0z16 = (C0Z16) obj;
        C0Z0P c0z0p = c0z16.LJ;
        if (c0z0p != null && (c1172020gUn = c0z0p.LIZ) != null && c1172020gUn.LJJIL && c0z16.LIZIZ == LoadState.SUCCESS) {
            C1193100h2n c1193100h2n = (C1193100h2n) aObjectS82S0200000_26.l0;
            Intrinsics.checkNotNull(c0z16);
            c1193100h2n.getClass();
            if (c0z16.LIZ == RequestType.REFRESH) {
                C0Z0P c0z0p2 = c0z16.LJ;
                if (c0z0p2 != null && (c1172020gUn2 = c0z0p2.LIZ) != null) {
                    str = c1172020gUn2.LJIIIIZZ;
                } else {
                    str = null;
                }
                if (CollectionsKt___CollectionsKt.contains(c1193100h2n.d.LIZIZ, str)) {
                    C1193100h2n c1193100h2n2 = (C1193100h2n) aObjectS82S0200000_26.l0;
                    C0ZHL c0zhl = (C0ZHL) aObjectS82S0200000_26.l1;
                    c1193100h2n2.getClass();
                    Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC1203780hK1) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC1203780hK1)) {
                        next = null;
                    }
                    InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) next;
                    if (interfaceC1203780hK1 != null) {
                        interfaceC1203780hK1.clear();
                    }
                    C0ZHL c0zhlB0 = c1193100h2n2.B0();
                    if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(fragmentActivity)) != null) {
                        searchAiStreamControlManageVMLIZ.Yk1();
                    }
                }
            }
        }
    }

    public static final void onChanged$15(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        C1205590hMw c1205590hMwLIZIZ;
        Object obj2;
        String str;
        Object obj3;
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZIZ == LoadState.START) {
            int iLIZ = C0Z0R.LIZ(c0z16.LIZLLL);
            C0Z4V c0z4v = (C0Z4V) ((AiChatPerformanceModule) aObjectS82S0200000_26.l0).d.getValue();
            String str2 = null;
            if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iLIZ)) != null && (c1205590hMwLIZIZ = aiCardClientDataHolderLJLIL.LIZIZ()) != null) {
                C0ZHL c0zhl = (C0ZHL) aObjectS82S0200000_26.l1;
                c1205590hMwLIZIZ.LJFF = aiCardClientDataHolderLJLIL.o;
                Map<String, Object> map = c0z16.LIZLLL;
                if (map != null) {
                    obj2 = map.get("enter_from");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                c1205590hMwLIZIZ.LIZLLL = str;
                Map<String, Object> map2 = c0z16.LIZLLL;
                if (map2 != null) {
                    obj3 = map2.get("enter_from_second");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof String) {
                    str2 = (String) obj3;
                }
                c1205590hMwLIZIZ.LJ = str2;
                c1205590hMwLIZIZ.LJIIIZ = c0zhl.LJ.LIZ;
                c1205590hMwLIZIZ.LIZ.setSearch_query(aiCardClientDataHolderLJLIL.b.LJIILJJIL);
                c1205590hMwLIZIZ.LIZ.setSearch_ai_type(aiCardClientDataHolderLJLIL.b.LIZIZ());
            }
        }
        LoadState loadState = c0z16.LIZIZ;
        if (loadState == LoadState.ERROR || loadState == LoadState.FINISH) {
            ((LinkedHashMap) ((AiChatPerformanceModule) aObjectS82S0200000_26.l0).f12031m).clear();
        }
    }

    public static final void onChanged$23(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) throws Throwable {
        BottomBarConfig bottomBarConfig = (BottomBarConfig) obj;
        if (bottomBarConfig != null) {
            SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew = (SearchMixChallengeBottomBarNew) aObjectS82S0200000_26.l0;
            Context context = (Context) aObjectS82S0200000_26.l1;
            if (!searchMixChallengeBottomBarNew.q && bottomBarConfig.isShow()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3167, searchMixChallengeBottomBarNew, true);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 81;
                layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, 36.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchMixChallengeBottomBarNew, layoutParams);
                searchMixChallengeBottomBarNew.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b4z);
                searchMixChallengeBottomBarNew.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b44);
                searchMixChallengeBottomBarNew.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b45);
                searchMixChallengeBottomBarNew.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cp6);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                final ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(searchMixChallengeBottomBarNew, 656);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "<this>");
                View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: X.08FB
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        aLambdaS897S0100000_13.invoke(Boolean.TRUE);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        aLambdaS897S0100000_13.invoke(Boolean.FALSE);
                    }
                };
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(onAttachStateChangeListener);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.isAttachedToWindow()) {
                    onAttachStateChangeListener.onViewAttachedToWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                searchMixChallengeBottomBarNew.q = true;
            }
            if (searchMixChallengeBottomBarNew.q) {
                searchMixChallengeBottomBarNew.LIZIZ(bottomBarConfig);
                return;
            }
            return;
        }
        ((SearchMixChallengeBottomBarNew) aObjectS82S0200000_26.l0).LJFF(false);
    }

    public static final void onChanged$4(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        C0Z16 c0z16 = (C0Z16) obj;
        RequestType requestType = c0z16.LIZ;
        RequestType requestType2 = RequestType.REFRESH;
        C898510Z6o c898510Z6oH = null;
        if (requestType == requestType2 && c0z16.LIZIZ == LoadState.START) {
            ((C1210670hV8) aObjectS82S0200000_26.l0).I0(RecordType.BEFORE_SEND, null);
            ((C1210670hV8) aObjectS82S0200000_26.l0).J0();
            return;
        }
        if (requestType == requestType2 && c0z16.LIZJ == ResponseType.CHUNK_STREAM && c0z16.LIZIZ == LoadState.FINISH) {
            InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb = ((C1210670hV8) aObjectS82S0200000_26.l0).f;
            if (interfaceC887880Ylb != null) {
                c898510Z6oH = interfaceC887880Ylb.h();
            }
            ((C1210670hV8) aObjectS82S0200000_26.l0).I0(RecordType.REFRESH, c898510Z6oH);
            return;
        }
        if (requestType == requestType2 && c0z16.LIZJ == ResponseType.COMMON && c0z16.LIZIZ == LoadState.SUCCESS) {
            InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb2 = ((C1210670hV8) aObjectS82S0200000_26.l0).f;
            if (interfaceC887880Ylb2 != null) {
                c898510Z6oH = interfaceC887880Ylb2.h();
            }
            ((C1210670hV8) aObjectS82S0200000_26.l0).I0(RecordType.REFRESH, c898510Z6oH);
            return;
        }
        if (requestType != RequestType.LOAD_MORE) {
            return;
        }
        LoadState loadState = c0z16.LIZIZ;
        if (loadState != LoadState.ERROR && loadState != LoadState.CANCEL) {
            return;
        }
        ((C1210670hV8) aObjectS82S0200000_26.l0).K0(C897930Z4i.LJIIIIZZ((C0ZHL) aObjectS82S0200000_26.l1), false);
    }

    public static final void onChanged$7(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        String str;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ;
        FragmentActivity fragmentActivity;
        Integer num = (Integer) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchContainerFragment: intermediate status = ");
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    str = "";
                } else {
                    str = "SUG展示";
                }
            } else {
                str = "中间页展示";
            }
        } else {
            str = "中间页隐藏";
        }
        sb.append(str);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        if (num.intValue() == 0) {
            ((C1175810gau) aObjectS82S0200000_26.l1).PV();
            ((C1175810gau) aObjectS82S0200000_26.l1).nW(false);
            C1175810gau c1175810gau = (C1175810gau) aObjectS82S0200000_26.l1;
            ISearchLuckyService iSearchLuckyService = c1175810gau.Z;
            if (iSearchLuckyService != null) {
                Task task = Task.SEARCH_TASK;
                iSearchLuckyService.showPendant(task, c1175810gau.getActivity());
                c1175810gau.Z.startTimingPendant(task);
            }
            ((C1175810gau) aObjectS82S0200000_26.l1).kW();
            return;
        }
        ((C1175810gau) aObjectS82S0200000_26.l1).LJJJJI();
        ((C1175810gau) aObjectS82S0200000_26.l1).nW(true);
        if (1 == num.intValue() && (iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ()) != null && (fragmentActivity = (FragmentActivity) aObjectS82S0200000_26.l0) != null) {
            for (TabFeedModel tabFeedModel : C1163990gHq.LIZ(fragmentActivity).m9()) {
                if (iSearchCommonMobParamProviderLIZ.LJFF(tabFeedModel.tabType)) {
                    String str2 = iSearchCommonMobParamProviderLIZ.getMobParamByTabType(tabFeedModel.tabType).LIZ;
                    Lazy<MobForAmpleShowManager> lazy = MobForAmpleShowManager.LIZLLL;
                    C0ZD8.LIZ().LIZIZ(str2);
                }
            }
        }
        C1175810gau c1175810gau2 = (C1175810gau) aObjectS82S0200000_26.l1;
        ISearchLuckyService iSearchLuckyService2 = c1175810gau2.Z;
        if (iSearchLuckyService2 != null) {
            Task task2 = Task.SEARCH_TASK;
            iSearchLuckyService2.stopTimingPendant(task2);
            c1175810gau2.Z.hidePendant(task2, c1175810gau2.getActivity());
        }
        C1175810gau c1175810gau3 = (C1175810gau) aObjectS82S0200000_26.l1;
        ISearchLuckyService iSearchLuckyService3 = c1175810gau3.Z;
        if (iSearchLuckyService3 == null) {
            return;
        }
        iSearchLuckyService3.hidePendant(Task.SEARCH_INTEREST, c1175810gau3.getActivity());
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$2(Y.AObjectS82S0200000_26 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS82S0200000_26.onChanged$2(Y.AObjectS82S0200000_26, java.lang.Object):void");
    }

    public static final void onChanged$24(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        InterfaceC1210430hUk interfaceC1210430hUk;
        C874120YAt c874120YAt;
        Object next;
        String strLJIIIIZZ;
        View finishTextView;
        ViewGroup viewGroup;
        Object obj2;
        Object next2;
        InterfaceC1210430hUk interfaceC1210430hUk2;
        FeedModel feedModel;
        JsonObject log;
        JsonElement jsonElement;
        String asString;
        C0Z16 c0z16 = (C0Z16) obj;
        RequestType requestType = c0z16.LIZ;
        RequestType requestType2 = RequestType.REFRESH;
        String str = "";
        Object param = null;
        if (requestType == requestType2 && c0z16.LIZIZ == LoadState.SUCCESS) {
            C1210370hUe c1210370hUe = (C1210370hUe) aObjectS82S0200000_26.l0;
            Intrinsics.checkNotNull(c0z16);
            C0ZHL c0zhl = (C0ZHL) aObjectS82S0200000_26.l1;
            c1210370hUe.getClass();
            C1184720gpH<?> c1184720gpH = c0z16.LJI;
            if (c1184720gpH != null) {
                obj2 = c1184720gpH.LIZIZ;
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof C898510Z6o) && (feedModel = (FeedModel) obj2) != null && (log = feedModel.getLog()) != null && (jsonElement = log.get("search_id")) != null && (asString = jsonElement.getAsString()) != null) {
                str = asString;
            }
            Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC891850Ys0)) {
                next2 = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
            if (interfaceC891850Ys0 != null) {
                param = interfaceC891850Ys0.getParam("StreamStateProviderWithParentSearch");
            }
            if ((param instanceof InterfaceC1210430hUk) && (interfaceC1210430hUk2 = (InterfaceC1210430hUk) param) != null) {
                interfaceC1210430hUk2.LIZIZ(str, c1210370hUe.n);
                return;
            }
            return;
        }
        if (requestType != requestType2 || c0z16.LIZIZ != LoadState.START) {
            return;
        }
        ((C1210370hUe) aObjectS82S0200000_26.l0).LJJIZ();
        ((C1210370hUe) aObjectS82S0200000_26.l0).I0();
        C1210370hUe c1210370hUe2 = (C1210370hUe) aObjectS82S0200000_26.l0;
        InterfaceC1191300gzt interfaceC1191300gzt = c1210370hUe2.e;
        if (interfaceC1191300gzt != null) {
            String str2 = c1210370hUe2.k.LIZ;
            C1191010gzQ c1191010gzQ = (C1191010gzQ) interfaceC1191300gzt;
            TextView textView = c1191010gzQ.d;
            if (textView != null) {
                if (str2 == null) {
                    str2 = "";
                }
                textView.setText(str2);
            }
            ThreadUtils.LIZ(null);
            View view = c1191010gzQ.g;
            if (view != null && (viewGroup = c1191010gzQ.h) != null) {
                int left = view.getLeft();
                viewGroup.measure(0, 0);
                view.setRight(left + viewGroup.getMeasuredWidth());
            }
        }
        InterfaceC1191300gzt interfaceC1191300gzt2 = c1210370hUe2.e;
        if (interfaceC1191300gzt2 != null && (finishTextView = ((C1191010gzQ) interfaceC1191300gzt2).getFinishTextView()) != null) {
            finishTextView.setAlpha(1.0f);
        }
        InterfaceC1191300gzt interfaceC1191300gzt3 = c1210370hUe2.e;
        if (interfaceC1191300gzt3 != null) {
            ((C1191010gzQ) interfaceC1191300gzt3).LIZIZ(8);
        }
        C1210370hUe c1210370hUe3 = (C1210370hUe) aObjectS82S0200000_26.l0;
        c1210370hUe3.d = null;
        C0ZHL c0zhlB0 = c1210370hUe3.B0();
        if (c0zhlB0 != null && (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB0)) != null) {
            str = strLJIIIIZZ;
        }
        C0ZHL c0zhlB02 = c1210370hUe3.B0();
        if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys02 != null) {
                param = interfaceC891850Ys02.getParam("StreamStateProviderWithParentSearch");
            }
        }
        if ((param instanceof InterfaceC1210430hUk) && (interfaceC1210430hUk = (InterfaceC1210430hUk) param) != null) {
            interfaceC1210430hUk.LIZ(str, c1210370hUe3.n);
        }
        AnimatorSet animatorSet = ((C1210370hUe) aObjectS82S0200000_26.l0).f3076m;
        if (animatorSet == null) {
            return;
        }
        animatorSet.cancel();
    }

    public static final void onChanged$9(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        Object obj2;
        FeedModel feedModel;
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        String asString;
        String asString2;
        String asString3;
        String asString4;
        String asString5;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        JsonObject asJsonObject2;
        C0Z16 c0z16 = (C0Z16) obj;
        int i = C884300Yfp.LIZ[c0z16.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            C1200500hEj.LIZIZ("SearchAiContentAskBubbleModule", "SearchAiOriginalAskBubbleModule:observeLoadStatus: finish");
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    C1200500hEj.LIZIZ("SearchAiContentAskBubbleModule", "SearchAiOriginalAskBubbleModule:observeLoadStatus: cancel");
                    return;
                }
                C1200500hEj.LIZIZ("SearchAiContentAskBubbleModule", "SearchAiOriginalAskBubbleModule:observeLoadStatus: error");
                return;
            }
            C1200500hEj.LIZIZ("SearchAiContentAskBubbleModule", "SearchAiOriginalAskBubbleModule:observeLoadStatus: start");
            return;
        }
        C1200500hEj.LIZIZ("SearchAiContentAskBubbleModule", "获取到成功的网络回调");
        C1184720gpH<?> c1184720gpH = c0z16.LJI;
        C1210460hUn c1210460hUn = null;
        if (c1184720gpH != null) {
            obj2 = c1184720gpH.LIZIZ;
        } else {
            obj2 = null;
        }
        if (obj2 instanceof FeedModel) {
            feedModel = (FeedModel) obj2;
        } else {
            feedModel = null;
        }
        SearchAiOriginalAskBubbleModule searchAiOriginalAskBubbleModule = (SearchAiOriginalAskBubbleModule) aObjectS82S0200000_26.l0;
        if (feedModel != null) {
            businessConfigJson = feedModel.getBusinessConfigJson();
        } else {
            businessConfigJson = null;
        }
        searchAiOriginalAskBubbleModule.getClass();
        if (businessConfigJson != null && (asJsonObject2 = businessConfigJson.getAsJsonObject(MiPushMessage.KEY_EXTRA)) != null) {
            asJsonObject = asJsonObject2.getAsJsonObject("ai_search_original_page");
        } else {
            asJsonObject = null;
        }
        C1210460hUn c1210460hUn2 = new C1210460hUn(0);
        if (asJsonObject != null && (jsonElement5 = asJsonObject.get("query_text")) != null) {
            asString = jsonElement5.getAsString();
        } else {
            asString = null;
        }
        c1210460hUn2.LIZ = asString;
        if (asJsonObject != null && (jsonElement4 = asJsonObject.get("query_icon_url")) != null) {
            asString2 = jsonElement4.getAsString();
        } else {
            asString2 = null;
        }
        c1210460hUn2.LIZJ = asString2;
        if (asJsonObject != null && (jsonElement3 = asJsonObject.get("schema")) != null) {
            asString3 = jsonElement3.getAsString();
        } else {
            asString3 = null;
        }
        c1210460hUn2.LIZLLL = asString3;
        if (asJsonObject != null && (jsonElement2 = asJsonObject.get(MiPushMessage.KEY_TITLE)) != null) {
            asString4 = jsonElement2.getAsString();
        } else {
            asString4 = null;
        }
        c1210460hUn2.LJ = asString4;
        if (asJsonObject != null && (jsonElement = asJsonObject.get("search_id")) != null) {
            asString5 = jsonElement.getAsString();
        } else {
            asString5 = null;
        }
        c1210460hUn2.LJFF = asString5;
        C1204920hLr c1204920hLr = ((SearchAiOriginalAskBubbleModule) aObjectS82S0200000_26.l0).l;
        if (c1204920hLr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiOriginalPageDataVM");
            c1204920hLr = null;
        }
        c1204920hLr.b = c1210460hUn2.LJ;
        ((SearchAiOriginalAskBubbleModule) aObjectS82S0200000_26.l0).k = c1210460hUn2;
        if (!C1020003s3.LIZIZ(c1210460hUn2.LIZJ)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c1210460hUn2.LIZJ);
            final C0ZHL c0zhl = (C0ZHL) aObjectS82S0200000_26.l1;
            lightenImageRequestBuilderLoad.LIZLLL = c0zhl.LIZJ;
            final SearchAiOriginalAskBubbleModule searchAiOriginalAskBubbleModule2 = (SearchAiOriginalAskBubbleModule) aObjectS82S0200000_26.l0;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0hUm
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        C1200500hEj.LIZIZ("SearchAiContentAskBubbleModule", "下载气泡icon成功，气泡的icon使用线上资源");
                        C1210460hUn c1210460hUn3 = searchAiOriginalAskBubbleModule2.k;
                        C1210460hUn c1210460hUn4 = null;
                        if (c1210460hUn3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                            c1210460hUn3 = null;
                        }
                        c1210460hUn3.LIZIZ = bitmap;
                        SearchAiOriginalAskBubbleModule searchAiOriginalAskBubbleModule3 = searchAiOriginalAskBubbleModule2;
                        Context context = c0zhl.LIZ;
                        C1210460hUn c1210460hUn5 = searchAiOriginalAskBubbleModule2.k;
                        if (c1210460hUn5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                        } else {
                            c1210460hUn4 = c1210460hUn5;
                        }
                        searchAiOriginalAskBubbleModule3.e = new C04GS(context, c1210460hUn4);
                        searchAiOriginalAskBubbleModule2.J0();
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    C1200500hEj.LIZIZ("SearchAiContentAskBubbleModule", "下载气泡icon失败");
                    C1210460hUn c1210460hUn3 = searchAiOriginalAskBubbleModule2.k;
                    C1210460hUn c1210460hUn4 = null;
                    if (c1210460hUn3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                        c1210460hUn3 = null;
                    }
                    c1210460hUn3.LIZIZ = null;
                    SearchAiOriginalAskBubbleModule searchAiOriginalAskBubbleModule3 = searchAiOriginalAskBubbleModule2;
                    Context context = c0zhl.LIZ;
                    C1210460hUn c1210460hUn5 = searchAiOriginalAskBubbleModule2.k;
                    if (c1210460hUn5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                    } else {
                        c1210460hUn4 = c1210460hUn5;
                    }
                    searchAiOriginalAskBubbleModule3.e = new C04GS(context, c1210460hUn4);
                    searchAiOriginalAskBubbleModule2.J0();
                }
            });
            return;
        }
        SearchAiOriginalAskBubbleModule searchAiOriginalAskBubbleModule3 = (SearchAiOriginalAskBubbleModule) aObjectS82S0200000_26.l0;
        Context context = ((C0ZHL) aObjectS82S0200000_26.l1).LIZ;
        C1210460hUn c1210460hUn3 = ((SearchAiOriginalAskBubbleModule) aObjectS82S0200000_26.l0).k;
        if (c1210460hUn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
        } else {
            c1210460hUn = c1210460hUn3;
        }
        searchAiOriginalAskBubbleModule3.e = new C04GS(context, c1210460hUn);
        ((SearchAiOriginalAskBubbleModule) aObjectS82S0200000_26.l0).J0();
    }

    public static final void onChanged$10(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        SearchAiStreamViewModel searchAiStreamViewModelDl1;
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        int errorCode;
        String message;
        SearchAiStreamViewModel searchAiStreamViewModelDl12;
        ApiServerException apiServerException;
        String errorMsg;
        ApiException apiException;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLJLIL2;
        SearchAiStreamControlVM searchAiStreamControlVMCl1;
        int errorCode2;
        String message2;
        Object next;
        Object next2;
        InterfaceC1202760hIN interfaceC1202760hINLJJJLIIL;
        ApiServerException apiServerException2;
        String errorMsg2;
        ApiException apiException2;
        AiStatusRecordInfo aiStatusRecordInfoLJII;
        String str;
        SearchAiStreamViewModel searchAiStreamViewModelDl13;
        Integer numValueOf;
        C1205140hMD c1205140hMD2;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ2;
        C0Z16 c0z16 = (C0Z16) obj;
        int i = C882340Ycf.LIZ[c0z16.LIZIZ.ordinal()];
        if (i != 1) {
            String str2 = "unknown";
            SearchAiStreamControlVM searchAiStreamControlVMCl12 = null;
            String str3 = null;
            if (i != 2) {
                if (i == 3) {
                    int iLIZ = C0Z0R.LIZ(c0z16.LIZLLL);
                    C0Z4V c0z4vI0 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).I0();
                    if (c0z4vI0 != null && (c1205140hMD2 = c0z4vI0.b) != null && (interfaceC1203780hK1LJ2 = c1205140hMD2.LJ()) != null) {
                        aiCardClientDataHolderLJLIL2 = interfaceC1203780hK1LJ2.LJLIL(iLIZ);
                    } else {
                        aiCardClientDataHolderLJLIL2 = null;
                    }
                    SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).L0();
                    if (searchAiStreamControlManageVML0 != null && (searchAiStreamViewModelDl13 = searchAiStreamControlManageVML0.dl1()) != null) {
                        if (aiCardClientDataHolderLJLIL2 != null) {
                            numValueOf = Integer.valueOf(aiCardClientDataHolderLJLIL2.a);
                        } else {
                            numValueOf = null;
                        }
                        searchAiStreamViewModelDl13.bl1(numValueOf, AiStreamState.GENERATE_FINISHED);
                    }
                    SearchAiStreamControlManageVM searchAiStreamControlManageVML02 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).L0();
                    if (searchAiStreamControlManageVML02 != null) {
                        if (aiCardClientDataHolderLJLIL2 != null) {
                            str = aiCardClientDataHolderLJLIL2.c;
                        } else {
                            str = null;
                        }
                        searchAiStreamControlVMCl1 = searchAiStreamControlManageVML02.cl1(str);
                    } else {
                        searchAiStreamControlVMCl1 = null;
                    }
                    if (aiCardClientDataHolderLJLIL2 != null && (aiStatusRecordInfoLJII = aiCardClientDataHolderLJLIL2.LJII()) != null) {
                        aiStatusRecordInfoLJII.setTs_done(System.currentTimeMillis());
                    }
                    if (searchAiStreamControlVMCl1 != null) {
                        searchAiStreamControlVMCl1.LJIIJ(true);
                        return;
                    }
                    if (aiCardClientDataHolderLJLIL2 != null) {
                        aiCardClientDataHolderLJLIL2.LJIIL(QueryState.ERROR);
                        if (aiCardClientDataHolderLJLIL2.LJII().getTs_receive_answer() == 0) {
                            aiCardClientDataHolderLJLIL2.LJII().setTs_receive_answer(System.currentTimeMillis());
                        }
                        Throwable th = c0z16.LJII;
                        if ((th instanceof ApiServerException) && (apiException2 = (ApiException) th) != null) {
                            errorCode2 = apiException2.getErrorCode();
                        } else {
                            errorCode2 = 1;
                        }
                        aiCardClientDataHolderLJLIL2.LJII().setReceive_answer_status(Integer.valueOf(errorCode2));
                        AiStatusRecordInfo aiStatusRecordInfoLJII2 = aiCardClientDataHolderLJLIL2.LJII();
                        Throwable th2 = c0z16.LJII;
                        if ((th2 instanceof ApiServerException) && (apiServerException2 = (ApiServerException) th2) != null && (errorMsg2 = apiServerException2.getErrorMsg()) != null) {
                            str2 = errorMsg2;
                        } else {
                            Throwable th3 = c0z16.LJII;
                            if (th3 != null && (message2 = th3.getMessage()) != null) {
                                str2 = message2;
                            }
                        }
                        aiStatusRecordInfoLJII2.setReceive_answer_error_info(str2);
                        aiCardClientDataHolderLJLIL2.LJII().setAnswer_receive_status(1);
                        C898510Z6o c898510Z6o = aiCardClientDataHolderLJLIL2.e;
                        if (c898510Z6o != null) {
                            C0ZHL c0zhl = (C0ZHL) aObjectS82S0200000_26.l1;
                            Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next instanceof InterfaceC1203970hKK) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            if (!(next instanceof InterfaceC1203970hKK)) {
                                next = null;
                            }
                            InterfaceC1203970hKK interfaceC1203970hKK = (InterfaceC1203970hKK) next;
                            if (interfaceC1203970hKK != null && (interfaceC1202760hINLJJJLIIL = interfaceC1203970hKK.LJJJLIIL()) != null) {
                                interfaceC1202760hINLJJJLIIL.LJ(c898510Z6o, QueryState.ERROR);
                            }
                            Iterator<T> it2 = c0zhl.LIZLLL.LIZIZ().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (next2 instanceof InterfaceC1200440hEd) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            if (!(next2 instanceof InterfaceC1200440hEd)) {
                                next2 = null;
                            }
                            InterfaceC1200440hEd interfaceC1200440hEd = (InterfaceC1200440hEd) next2;
                            if (interfaceC1200440hEd != null) {
                                interfaceC1200440hEd.LLLIL(aiCardClientDataHolderLJLIL2);
                            }
                        }
                    }
                    SearchAiStreamControlManageVM searchAiStreamControlManageVML03 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).L0();
                    if (searchAiStreamControlManageVML03 == null) {
                        return;
                    }
                    searchAiStreamControlManageVML03.gl1(null);
                    return;
                }
                return;
            }
            int iLIZ2 = C0Z0R.LIZ(c0z16.LIZLLL);
            C0Z4V c0z4vI02 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).I0();
            if (c0z4vI02 != null && (c1205140hMD = c0z4vI02.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iLIZ2);
            } else {
                aiCardClientDataHolderLJLIL = null;
            }
            SearchAiStreamControlManageVM searchAiStreamControlManageVML04 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).L0();
            if (searchAiStreamControlManageVML04 != null) {
                if (aiCardClientDataHolderLJLIL != null) {
                    str3 = aiCardClientDataHolderLJLIL.c;
                }
                searchAiStreamControlVMCl12 = searchAiStreamControlManageVML04.cl1(str3);
            }
            boolean zLIZJ = false;
            if (searchAiStreamControlVMCl12 != null) {
                searchAiStreamControlVMCl12.LJIIJ(false);
            }
            if (aiCardClientDataHolderLJLIL == null) {
                return;
            }
            SearchAiCommandHandleViewModule searchAiCommandHandleViewModule = (SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0;
            C0ZHL c0zhl2 = (C0ZHL) aObjectS82S0200000_26.l1;
            aiCardClientDataHolderLJLIL.LJIIL(QueryState.ERROR);
            if (searchAiStreamControlVMCl12 != null) {
                zLIZJ = searchAiStreamControlVMCl12.LIZJ();
            }
            aiCardClientDataHolderLJLIL.s = Boolean.valueOf(!zLIZJ);
            if (aiCardClientDataHolderLJLIL.LJII().getTs_receive_answer() == 0) {
                aiCardClientDataHolderLJLIL.LJII().setTs_receive_answer(System.currentTimeMillis());
            }
            Throwable th4 = c0z16.LJII;
            if ((th4 instanceof ApiServerException) && (apiException = (ApiException) th4) != null) {
                errorCode = apiException.getErrorCode();
            } else {
                errorCode = 1;
            }
            aiCardClientDataHolderLJLIL.LJII().setReceive_answer_status(Integer.valueOf(errorCode));
            AiStatusRecordInfo aiStatusRecordInfoLJII3 = aiCardClientDataHolderLJLIL.LJII();
            Throwable th5 = c0z16.LJII;
            if ((th5 instanceof ApiServerException) && (apiServerException = (ApiServerException) th5) != null && (errorMsg = apiServerException.getErrorMsg()) != null) {
                str2 = errorMsg;
            } else {
                Throwable th6 = c0z16.LJII;
                if (th6 != null && (message = th6.getMessage()) != null) {
                    str2 = message;
                }
            }
            aiStatusRecordInfoLJII3.setReceive_answer_error_info(str2);
            aiCardClientDataHolderLJLIL.LJII().setAnswer_receive_status(1);
            SearchAiStreamControlManageVM searchAiStreamControlManageVML05 = searchAiCommandHandleViewModule.L0();
            if (searchAiStreamControlManageVML05 == null || (searchAiStreamViewModelDl12 = searchAiStreamControlManageVML05.dl1()) == null) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(aiCardClientDataHolderLJLIL.a);
            if (NetworkUtils.isNetworkAvailable(c0zhl2.LIZ)) {
                searchAiStreamViewModelDl12.bl1(numValueOf2, AiStreamState.TIMEOUT);
                return;
            } else {
                searchAiStreamViewModelDl12.bl1(numValueOf2, AiStreamState.NETWORK_ERROR);
                return;
            }
        }
        int iLIZ3 = C0Z0R.LIZ(c0z16.LIZLLL);
        ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).d.getClass();
        SearchAiStreamControlManageVM searchAiStreamControlManageVML06 = ((SearchAiCommandHandleViewModule) aObjectS82S0200000_26.l0).L0();
        if (searchAiStreamControlManageVML06 == null || (searchAiStreamViewModelDl1 = searchAiStreamControlManageVML06.dl1()) == null) {
            return;
        }
        searchAiStreamViewModelDl1.cl1(Integer.valueOf(iLIZ3));
    }

    public static final void onChanged$6(AObjectS82S0200000_26 aObjectS82S0200000_26, Object obj) {
        C874120YAt c874120YAt;
        Object next;
        SearchScrollViewController searchScrollViewControllerD;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt2;
        Object next2;
        int visibility;
        int visibility2;
        int visibility3;
        Object obj2;
        InterfaceC1210430hUk interfaceC1210430hUk;
        C874120YAt c874120YAt3;
        Object next3;
        String strLJIIIIZZ;
        C874120YAt c874120YAt4;
        Object next4;
        SearchScrollViewController searchScrollViewControllerD2;
        Object obj3;
        C898510Z6o c898510Z6o;
        Object obj4;
        Object next5;
        Object param;
        Object next6;
        InterfaceC1208490hRc interfaceC1208490hRc;
        InterfaceC1210430hUk interfaceC1210430hUk2;
        FeedModel feedModel;
        JsonObject log;
        JsonElement jsonElement;
        String asString;
        C874120YAt c874120YAt5;
        Object next7;
        SearchScrollViewController searchScrollViewControllerD3;
        C0Z16 c0z16 = (C0Z16) obj;
        RequestType requestType = c0z16.LIZ;
        RequestType requestType2 = RequestType.REFRESH;
        String str = "";
        Object param2 = null;
        if (requestType == requestType2 && c0z16.LIZIZ == LoadState.SUCCESS) {
            C1184720gpH<?> c1184720gpH = c0z16.LJI;
            if (c1184720gpH != null) {
                obj3 = c1184720gpH.LIZIZ;
            } else {
                obj3 = null;
            }
            if (obj3 instanceof C898510Z6o) {
                c898510Z6o = (C898510Z6o) obj3;
            } else {
                c898510Z6o = null;
            }
            TopOneCardModule topOneCardModule = (TopOneCardModule) aObjectS82S0200000_26.l0;
            topOneCardModule.P0(c898510Z6o, c0z16.LIZLLL);
            C1214790hbm c1214790hbm = C1214790hbm.LIZ;
            C1215060hcD c1215060hcD = topOneCardModule.P;
            boolean z = topOneCardModule.v;
            RecyclerView recyclerView = topOneCardModule.p;
            c1214790hbm.getClass();
            if (c1215060hcD != null) {
                c1215060hcD.c = -1;
                c1215060hcD.d = -1;
                if (z) {
                    if (!C1214790hbm.LJIIIZ(recyclerView, c1215060hcD) && recyclerView != null) {
                        recyclerView.addItemDecoration(c1215060hcD);
                    }
                } else if (C1214790hbm.LJIIIZ(recyclerView, c1215060hcD) && ((Boolean) TopOneDecorationRemoveFlag.LIZ.getValue()).booleanValue() && recyclerView != null) {
                    recyclerView.removeItemDecoration(c1215060hcD);
                }
            }
            if (topOneCardModule.v) {
                topOneCardModule.c1(true);
                C0ZHL c0zhlB02 = topOneCardModule.B0();
                if (c0zhlB02 != null && (c874120YAt5 = c0zhlB02.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt5.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next7 = it.next();
                            if (next7 instanceof InterfaceC900500ZEf) {
                                break;
                            }
                        } else {
                            next7 = null;
                            break;
                        }
                    }
                    if (!(next7 instanceof InterfaceC900500ZEf)) {
                        next7 = null;
                    }
                    InterfaceC900500ZEf interfaceC900500ZEf = (InterfaceC900500ZEf) next7;
                    if (interfaceC900500ZEf != null && (searchScrollViewControllerD3 = interfaceC900500ZEf.d()) != null) {
                        searchScrollViewControllerD3.c = true;
                    }
                }
            }
            TopOneCardModule topOneCardModule2 = (TopOneCardModule) aObjectS82S0200000_26.l0;
            Intrinsics.checkNotNull(c0z16);
            C0ZHL c0zhl = (C0ZHL) aObjectS82S0200000_26.l1;
            topOneCardModule2.getClass();
            C1184720gpH<?> c1184720gpH2 = c0z16.LJI;
            if (c1184720gpH2 != null) {
                obj4 = c1184720gpH2.LIZIZ;
            } else {
                obj4 = null;
            }
            if ((obj4 instanceof C898510Z6o) && (feedModel = (FeedModel) obj4) != null && (log = feedModel.getLog()) != null && (jsonElement = log.get("search_id")) != null && (asString = jsonElement.getAsString()) != null) {
                str = asString;
            }
            Iterator<T> it2 = c0zhl.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next5 = it2.next();
                    if (next5 instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next5 = null;
                    break;
                }
            }
            if (!(next5 instanceof InterfaceC891850Ys0)) {
                next5 = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next5;
            if (interfaceC891850Ys0 != null) {
                param = interfaceC891850Ys0.getParam("StreamStateProviderWithParentSearch");
            } else {
                param = null;
            }
            if ((param instanceof InterfaceC1210430hUk) && (interfaceC1210430hUk2 = (InterfaceC1210430hUk) param) != null) {
                interfaceC1210430hUk2.LIZIZ(str, topOneCardModule2.f9537Y);
            }
            Iterator<T> it3 = c0zhl.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next6 = it3.next();
                    if (next6 instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next6 = null;
                    break;
                }
            }
            if (next6 instanceof InterfaceC891850Ys0) {
                param2 = next6;
            }
            InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) param2;
            if (interfaceC891850Ys02 != null && (interfaceC1208490hRc = (InterfaceC1208490hRc) interfaceC891850Ys02.LLZLI(InterfaceC1208490hRc.class)) != null) {
                interfaceC1208490hRc.LIZ(str, topOneCardModule2.V, false);
                return;
            }
            return;
        }
        if (requestType == requestType2 && c0z16.LIZIZ == LoadState.START) {
            TopOneCardModule topOneCardModule3 = (TopOneCardModule) aObjectS82S0200000_26.l0;
            Map<String, Object> map = c0z16.LIZLLL;
            topOneCardModule3.getClass();
            C1215010hc8 c1215010hc8 = new C1215010hc8();
            c1215010hc8.LIZ = topOneCardModule3.s;
            View view = topOneCardModule3.A;
            if (view != null) {
                visibility = view.getVisibility();
            } else {
                visibility = 8;
            }
            c1215010hc8.LIZIZ = visibility;
            View view2 = topOneCardModule3.D;
            if (view2 != null) {
                visibility2 = view2.getVisibility();
            } else {
                visibility2 = 8;
            }
            c1215010hc8.LIZJ = visibility2;
            View view3 = topOneCardModule3.E;
            if (view3 != null) {
                visibility3 = view3.getVisibility();
            } else {
                visibility3 = 8;
            }
            c1215010hc8.LIZLLL = visibility3;
            c1215010hc8.LJ = topOneCardModule3.M;
            topOneCardModule3.K = c1215010hc8;
            topOneCardModule3.s = false;
            topOneCardModule3.M = false;
            topOneCardModule3.J0();
            View view4 = topOneCardModule3.A;
            if (view4 != null) {
                view4.setVisibility(4);
            }
            View view5 = topOneCardModule3.D;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            topOneCardModule3.W0(0);
            LottieAnimationView lottieAnimationView = topOneCardModule3.H;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            topOneCardModule3.z = null;
            if (map != null) {
                obj2 = map.get("is_pull_refresh");
            } else {
                obj2 = null;
            }
            topOneCardModule3.L = Intrinsics.areEqual(obj2, ProfileManager.VERSION);
            topOneCardModule3.T = null;
            C0ZHL c0zhlB03 = topOneCardModule3.B0();
            if (c0zhlB03 != null && (c874120YAt4 = c0zhlB03.LIZLLL) != null) {
                Iterator<T> it4 = c874120YAt4.LIZIZ().iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next4 = it4.next();
                        if (next4 instanceof InterfaceC900500ZEf) {
                            break;
                        }
                    } else {
                        next4 = null;
                        break;
                    }
                }
                if (!(next4 instanceof InterfaceC900500ZEf)) {
                    next4 = null;
                }
                InterfaceC900500ZEf interfaceC900500ZEf2 = (InterfaceC900500ZEf) next4;
                if (interfaceC900500ZEf2 != null && (searchScrollViewControllerD2 = interfaceC900500ZEf2.d()) != null) {
                    searchScrollViewControllerD2.c = false;
                }
            }
            TopOneCardModule topOneCardModule4 = (TopOneCardModule) aObjectS82S0200000_26.l0;
            C0ZHL c0zhlB04 = topOneCardModule4.B0();
            if (c0zhlB04 != null && (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB04)) != null) {
                str = strLJIIIIZZ;
            }
            C0ZHL c0zhlB05 = topOneCardModule4.B0();
            if (c0zhlB05 != null && (c874120YAt3 = c0zhlB05.LIZLLL) != null) {
                Iterator<T> it5 = c874120YAt3.LIZIZ().iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next3 = it5.next();
                        if (next3 instanceof InterfaceC891850Ys0) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                if (!(next3 instanceof InterfaceC891850Ys0)) {
                    next3 = null;
                }
                InterfaceC891850Ys0 interfaceC891850Ys03 = (InterfaceC891850Ys0) next3;
                if (interfaceC891850Ys03 != null) {
                    param2 = interfaceC891850Ys03.getParam("StreamStateProviderWithParentSearch");
                }
            }
            if (!(param2 instanceof InterfaceC1210430hUk) || (interfaceC1210430hUk = (InterfaceC1210430hUk) param2) == null) {
                return;
            }
            interfaceC1210430hUk.LIZ(str, topOneCardModule4.f9537Y);
            return;
        }
        if (requestType == requestType2 && c0z16.LIZIZ == LoadState.FINISH) {
            TopOneCardModule topOneCardModule5 = (TopOneCardModule) aObjectS82S0200000_26.l0;
            if (!topOneCardModule5.v || !SearchRecyclerViewAnimAB.LIZ() || (c0zhlB0 = topOneCardModule5.B0()) == null || (c874120YAt2 = c0zhlB0.LIZLLL) == null) {
                return;
            }
            Iterator<T> it6 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it6.hasNext()) {
                    next2 = it6.next();
                    if (next2 instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (next2 instanceof InterfaceC891850Ys0) {
                param2 = next2;
            }
            InterfaceC891850Ys0 interfaceC891850Ys04 = (InterfaceC891850Ys0) param2;
            if (interfaceC891850Ys04 == null) {
                return;
            }
            interfaceC891850Ys04.Z();
            return;
        }
        if (requestType != requestType2) {
            return;
        }
        LoadState loadState = c0z16.LIZIZ;
        if (loadState != LoadState.CANCEL && loadState != LoadState.ERROR) {
            return;
        }
        TopOneCardModule topOneCardModule6 = (TopOneCardModule) aObjectS82S0200000_26.l0;
        if (topOneCardModule6.L) {
            C1215010hc8 c1215010hc82 = topOneCardModule6.K;
            if (c1215010hc82 == null) {
                return;
            }
            topOneCardModule6.s = c1215010hc82.LIZ;
            View view6 = topOneCardModule6.A;
            if (view6 != null) {
                view6.setVisibility(c1215010hc82.LIZIZ);
            }
            View view7 = topOneCardModule6.D;
            if (view7 != null) {
                view7.setVisibility(c1215010hc82.LIZJ);
            }
            topOneCardModule6.W0(c1215010hc82.LIZLLL);
            topOneCardModule6.M = c1215010hc82.LJ;
            return;
        }
        topOneCardModule6.resetData();
        View view8 = topOneCardModule6.A;
        if (view8 != null) {
            view8.setVisibility(8);
        }
        View view9 = topOneCardModule6.D;
        if (view9 != null) {
            view9.setVisibility(8);
        }
        topOneCardModule6.W0(0);
        LottieAnimationView lottieAnimationView2 = topOneCardModule6.H;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(8);
        }
        C0ZHL c0zhlB06 = topOneCardModule6.B0();
        if (c0zhlB06 == null || (c874120YAt = c0zhlB06.LIZLLL) == null) {
            return;
        }
        Iterator<T> it7 = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it7.hasNext()) {
                next = it7.next();
                if (next instanceof InterfaceC900500ZEf) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC900500ZEf) {
            param2 = next;
        }
        InterfaceC900500ZEf interfaceC900500ZEf3 = (InterfaceC900500ZEf) param2;
        if (interfaceC900500ZEf3 == null || (searchScrollViewControllerD = interfaceC900500ZEf3.d()) == null) {
            return;
        }
        searchScrollViewControllerD.c = false;
    }

    public AObjectS82S0200000_26(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
