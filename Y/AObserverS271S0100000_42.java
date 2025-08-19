package Y;

import X.AnonymousClass1646;
import X.C0BFS;
import X.C15MO;
import X.C15OM;
import X.C164B;
import X.C164J;
import X.C167B;
import X.C16P8;
import X.C16PC;
import X.C16PI;
import X.C16PK;
import X.C16R9;
import X.C16RL;
import X.C16SN;
import X.C16Z3;
import X.C16Z4;
import X.C16Z5;
import X.C16Z6;
import X.C16Z7;
import X.C1828860xaD;
import X.C1876207Gj;
import X.C1878450ysC;
import X.C1907990zdq;
import X.C1911920zkB;
import X.C1918330zuW;
import X.C20646115js;
import X.C20646215jt;
import X.C2065507wI;
import X.C20688215qf;
import X.C207611165u;
import X.C20789016Gn;
import X.C20816416Rb;
import X.C20822116Tg;
import X.C20835216Yh;
import X.C20835516Yk;
import X.C20836916Yy;
import X.C995430bty;
import X.InterfaceC1214170ham;
import X.InterfaceC1361680lQh;
import X.InterfaceC1915310zpe;
import X.InterfaceC1918360zuZ;
import X.InterfaceC207586164v;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.timingmanager.TimingManagerComponent;
import com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.widget.SimpleLynxView;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.BounceExpandBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.interact.HeadUnfoldState;
import com.bytedance.locallife.dito.view.SaaSDitoNestedParentRecyclerView;
import com.bytedance.locallife.model.album.PoiAlbumParams;
import com.bytedance.locallife.model.album.TabInfo;
import com.bytedance.locallife.pdp.album.CustomAlbumActivity;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView;
import com.bytedance.locallife.pdp.container.view.GoodsDetailNewLynxView;
import com.bytedance.locallife.pdp.rv.NestedParentRecyclerView;
import com.bytedance.locallife.pdp.view.GoodsDetailStatusView;
import com.bytedance.locallife.pdp.view.IconDisplayType;
import com.bytedance.locallife.pdp.view.MenuGoodsHeaderView;
import com.bytedance.locallife.pdp.view.OldGoodsHeaderView;
import com.bytedance.locallife.poi.dito.poi.component.PoiDetailNavigationBar;
import com.bytedance.locallife.poi.newdetail.component.BottomBar;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageBackgroundView;
import com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.bytedance.locallife.poi.newdetail.widget.lynx.PoiSimpleLynxView;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadWidget;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessLifecycleEventPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessPopupPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ECCommonPublishExtension;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.GoodsPublishExtension;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.GeneralAnchorExtension;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import com.ss.android.ugc.aweme.poi.model.PhotoPageTabStruct;
import com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AObserverS271S0100000_42 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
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
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
        }
    }

    public static final void onChanged$40(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((ECCommonPublishExtension) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$41(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((GoodsPublishExtension) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$42(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((C20835216Yh) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$43(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((C20835516Yk) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$49(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((MicroAppPublishExtension) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$50(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((C20836916Yy) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$51(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((C16Z6) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$52(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((C16Z4) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$53(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((C16Z3) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public static final void onChanged$54(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((C16Z5) aObserverS271S0100000_42.l0).refreshAnchorShow();
    }

    public AObserverS271S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$21(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        C16R9 result = (C16R9) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((C20816416Rb) aObserverS271S0100000_42.l0).LJJJJZ(result);
    }

    public static final void onChanged$0(AObserverS271S0100000_42 aObserverS271S0100000_42, Object it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("position", ((TimingManagerComponent) aObserverS271S0100000_42.l0).j);
        TimingManagerServiceImpl.LJI().LIZIZ("end", jSONObject);
    }

    public static final void onChanged$1(AObserverS271S0100000_42 aObserverS271S0100000_42, Object it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("position", ((TimingManagerComponent) aObserverS271S0100000_42.l0).j);
        TimingManagerServiceImpl.LJI().LIZIZ("pause", jSONObject);
    }

    public static final void onChanged$12(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        GoodsDetailBaseLynxView goodsDetailBaseLynxView;
        IPoiLynxKitDelegate delegate;
        if (obj != null && (delegate = (goodsDetailBaseLynxView = (GoodsDetailBaseLynxView) aObserverS271S0100000_42.l0).getDelegate()) != null) {
            C20822116Tg.LIZ(delegate, goodsDetailBaseLynxView, new JSONObject());
        }
    }

    public static final void onChanged$15(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        GoodsDetailNewLynxView goodsDetailNewLynxView;
        IPoiLynxKitDelegate delegate;
        if (obj != null && (delegate = (goodsDetailNewLynxView = (GoodsDetailNewLynxView) aObserverS271S0100000_42.l0).getDelegate()) != null) {
            C20822116Tg.LIZ(delegate, goodsDetailNewLynxView, new JSONObject());
        }
    }

    public static final void onChanged$19(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).K = ((JSONObject) obj).optInt("current_distance_to_top");
        ((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).LJJJJLL();
    }

    public static final void onChanged$2(AObserverS271S0100000_42 aObserverS271S0100000_42, Object it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("position", ((TimingManagerComponent) aObserverS271S0100000_42.l0).j);
        TimingManagerServiceImpl.LJI().LIZIZ("resume", jSONObject);
    }

    public static final void onChanged$20(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).W && Intrinsics.areEqual(jSONObject.optString("", ""), "event_closed")) {
            ((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).LJJJLZIJ();
        }
    }

    public static final void onChanged$23(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((C20816416Rb) aObserverS271S0100000_42.l0).p1 = ((JSONObject) obj).optInt("current_distance_to_top");
        ((C20816416Rb) aObserverS271S0100000_42.l0).LJJLI();
    }

    public static final void onChanged$25(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (((C20816416Rb) aObserverS271S0100000_42.l0).V2 && Intrinsics.areEqual(jSONObject.optString("", ""), "event_closed")) {
            ((C20816416Rb) aObserverS271S0100000_42.l0).LJJLIIIJJIZ();
        }
    }

    public static final void onChanged$26(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((OldGoodsHeaderView) aObserverS271S0100000_42.l0).f8033J = ((JSONObject) obj).optInt("current_distance_to_top");
        ((OldGoodsHeaderView) aObserverS271S0100000_42.l0).LJJJJLL();
    }

    public static final void onChanged$27(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (((OldGoodsHeaderView) aObserverS271S0100000_42.l0).V && Intrinsics.areEqual(jSONObject.optString("", ""), "event_closed")) {
            ((OldGoodsHeaderView) aObserverS271S0100000_42.l0).LJJJLL();
        }
    }

    public static final void onChanged$29(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        PoiSimpleLynxView poiSimpleLynxView = ((PoiDetailNavigationBar) aObserverS271S0100000_42.l0).f8038O;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJII(iIntValue);
        }
    }

    public static final void onChanged$3(AObserverS271S0100000_42 aObserverS271S0100000_42, Object it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("position", ((TimingManagerComponent) aObserverS271S0100000_42.l0).j);
        TimingManagerServiceImpl.LJI().LIZIZ("start", jSONObject);
    }

    public static final void onChanged$30(AObserverS271S0100000_42 aObserverS271S0100000_42, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TripPoiHeadWidget tripPoiHeadWidget = ((PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0).D;
        if (tripPoiHeadWidget != null) {
            tripPoiHeadWidget.LJ();
        }
        PoiContentPlayerView poiContentPlayerView = ((PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0).f8041J;
        if (poiContentPlayerView != null) {
            poiContentPlayerView.LIZLLL();
        }
    }

    public static final void onChanged$31(AObserverS271S0100000_42 aObserverS271S0100000_42, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TripPoiHeadWidget tripPoiHeadWidget = ((PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0).D;
        if (tripPoiHeadWidget != null) {
            tripPoiHeadWidget.LIZLLL();
        }
        PoiContentPlayerView poiContentPlayerView = ((PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0).f8041J;
        if (poiContentPlayerView != null) {
            poiContentPlayerView.LIZJ();
        }
    }

    public static final void onChanged$37(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        ((Number) obj).intValue();
        ((PoiBusinessLifecycleEventPlugin) aObserverS271S0100000_42.l0).LJIJJLI();
        C207611165u.LIZ(new C995430bty(PoiState.OPEN));
    }

    public static final void onChanged$38(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        final PoiBusinessPopupPlugin poiBusinessPopupPlugin = (PoiBusinessPopupPlugin) aObserverS271S0100000_42.l0;
        if (poiBusinessPopupPlugin.e) {
            poiBusinessPopupPlugin.f.postDelayed(new Runnable() { // from class: X.167D
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    poiBusinessPopupPlugin.d.LIZIZ();
                }
            }, poiBusinessPopupPlugin.g);
        } else {
            poiBusinessPopupPlugin.d.LIZIZ();
        }
    }

    public static final void onChanged$39(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        PoiBusinessPopupPlugin poiBusinessPopupPlugin = (PoiBusinessPopupPlugin) aObserverS271S0100000_42.l0;
        poiBusinessPopupPlugin.e = true;
        C167B c167b = poiBusinessPopupPlugin.d;
        c167b.getClass();
        c167b.LJFF.put(Scene.SCENE_SERVICE, "auto_modal_view");
    }

    public static final void onChanged$10(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        CustomBottomBehavior customBottomBehaviorLLIIJLIL;
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0;
        if (!goodsDetailBizContainerFragment.H0) {
            goodsDetailBizContainerFragment.X2().g.setValue(new C15OM("click", ((GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0).i7(), 1));
            InterfaceC1361680lQh<View> interfaceC1361680lQh = ((GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0).H2;
            if (interfaceC1361680lQh != null && (customBottomBehaviorLLIIJLIL = interfaceC1361680lQh.LLIIJLIL()) != null) {
                customBottomBehaviorLLIIJLIL.setState(5);
            }
        }
    }

    public static final void onChanged$11(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject.optInt("current_distance_to_top") != 0 && SystemClock.currentThreadTimeMillis() - ((GoodsDetailBaseLynxView) aObserverS271S0100000_42.l0).T1 < 100) {
            return;
        }
        ((GoodsDetailBaseLynxView) aObserverS271S0100000_42.l0).T1 = SystemClock.currentThreadTimeMillis();
        IPoiLynxKitDelegate delegate = ((GoodsDetailBaseLynxView) aObserverS271S0100000_42.l0).getDelegate();
        if (delegate == null) {
            return;
        }
        delegate.sendEvent("od_goods_detail_modal_view_swipe", jSONObject);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public static final void onChanged$13(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        String str;
        IPoiLynxKitDelegate delegate;
        DitoNode ditoNode;
        Map<String, String> template;
        GoodsDetailBaseLynxView goodsDetailBaseLynxView = (GoodsDetailBaseLynxView) aObserverS271S0100000_42.l0;
        C16PC c16pc = goodsDetailBaseLynxView.L0;
        ?? model = goodsDetailBaseLynxView.getModel();
        if (model != 0 && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        if (c16pc.LIZ(str) && (delegate = ((GoodsDetailBaseLynxView) aObserverS271S0100000_42.l0).getDelegate()) != null) {
            delegate.sendEvent("goods_detail_page_will_refresh", new JSONObject());
        }
    }

    public static final void onChanged$14(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject.optInt("current_distance_to_top") != 0 && SystemClock.currentThreadTimeMillis() - ((GoodsDetailNewLynxView) aObserverS271S0100000_42.l0).x1 < 100) {
            return;
        }
        ((GoodsDetailNewLynxView) aObserverS271S0100000_42.l0).x1 = SystemClock.currentThreadTimeMillis();
        IPoiLynxKitDelegate delegate = ((GoodsDetailNewLynxView) aObserverS271S0100000_42.l0).getDelegate();
        if (delegate == null) {
            return;
        }
        delegate.sendEvent("od_goods_detail_modal_view_swipe", jSONObject);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public static final void onChanged$16(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        String str;
        IPoiLynxKitDelegate delegate;
        DitoNode ditoNode;
        Map<String, String> template;
        GoodsDetailNewLynxView goodsDetailNewLynxView = (GoodsDetailNewLynxView) aObserverS271S0100000_42.l0;
        C16PC c16pc = goodsDetailNewLynxView.C2;
        ?? model = goodsDetailNewLynxView.getModel();
        if (model != 0 && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        if (c16pc.LIZ(str) && (delegate = ((GoodsDetailNewLynxView) aObserverS271S0100000_42.l0).getDelegate()) != null) {
            delegate.sendEvent("goods_detail_page_will_refresh", new JSONObject());
        }
    }

    public static final void onChanged$32(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) throws JSONException {
        Object obj2 = ((JSONObject) obj).get("card_key");
        if (obj2 == null) {
            obj2 = "";
        }
        if (!Intrinsics.areEqual(obj2, ((C15MO) aObserverS271S0100000_42.l0).LJJIJIIJI())) {
            C15MO c15mo = (C15MO) aObserverS271S0100000_42.l0;
            c15mo.z = true;
            BottomBar bottomBar = c15mo.v;
            if (bottomBar != null) {
                bottomBar.LIZ(false);
            }
        }
    }

    public static final void onChanged$8(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        NestedParentRecyclerView nestedParentRecyclerView;
        if (((Boolean) obj).booleanValue()) {
            RecyclerView recyclerView = ((GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0).L1;
            if (recyclerView instanceof SaaSDitoNestedParentRecyclerView) {
                SaaSDitoNestedParentRecyclerView saaSDitoNestedParentRecyclerView = (SaaSDitoNestedParentRecyclerView) recyclerView;
                if (saaSDitoNestedParentRecyclerView != null) {
                    saaSDitoNestedParentRecyclerView.LJJIJIIJI();
                    return;
                }
                return;
            }
            if (!(recyclerView instanceof NestedParentRecyclerView) || (nestedParentRecyclerView = (NestedParentRecyclerView) recyclerView) == null) {
                return;
            }
            nestedParentRecyclerView.LJJIII();
        }
    }

    public static final void onChanged$18(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        List<C20688215qf> listLIZJ;
        C16SN c16snLIZJ;
        int iOptInt = ((JSONObject) obj).optInt("state");
        MenuGoodsHeaderView menuGoodsHeaderView = (MenuGoodsHeaderView) aObserverS271S0100000_42.l0;
        menuGoodsHeaderView.L0 = iOptInt;
        if (menuGoodsHeaderView.V) {
            menuGoodsHeaderView.LJJJJJL(iOptInt);
            MenuGoodsHeaderView menuGoodsHeaderView2 = (MenuGoodsHeaderView) aObserverS271S0100000_42.l0;
            C16P8 model = menuGoodsHeaderView2.getModel();
            if (model != null && (c16snLIZJ = model.LIZJ()) != null) {
                listLIZJ = c16snLIZJ.LIZJ();
            } else {
                listLIZJ = null;
            }
            menuGoodsHeaderView2.LJJJJIZL(iOptInt, listLIZJ);
            if (!Intrinsics.areEqual(((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).F.X2().e.getValue(), Boolean.TRUE)) {
                if (iOptInt != 6 && iOptInt != 7) {
                    ((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).getMAnimator().end();
                    ((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).setAlpha(0.0f);
                } else {
                    if (((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).getAlpha() == 1.0f) {
                        return;
                    }
                    ((MenuGoodsHeaderView) aObserverS271S0100000_42.l0).getMAnimator().start();
                }
            }
        }
    }

    public static final void onChanged$22(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        List<C20688215qf> listLIZJ;
        C16SN c16snLIZJ;
        int iOptInt = ((JSONObject) obj).optInt("state");
        C20816416Rb c20816416Rb = (C20816416Rb) aObserverS271S0100000_42.l0;
        c20816416Rb.C3 = iOptInt;
        if (c20816416Rb.T2) {
            c20816416Rb.LJJJJZI(iOptInt);
            C20816416Rb c20816416Rb2 = (C20816416Rb) aObserverS271S0100000_42.l0;
            C16P8 model = c20816416Rb2.getModel();
            if (model != null && (c16snLIZJ = model.LIZJ()) != null) {
                listLIZJ = c16snLIZJ.LIZJ();
            } else {
                listLIZJ = null;
            }
            c20816416Rb2.LJJJJJ(iOptInt, listLIZJ);
            if (!Intrinsics.areEqual(((C20816416Rb) aObserverS271S0100000_42.l0).S.X2().e.getValue(), Boolean.TRUE)) {
                C20816416Rb c20816416Rb3 = (C20816416Rb) aObserverS271S0100000_42.l0;
                if (c20816416Rb3.P1 == IconDisplayType.NORMAL) {
                    if (iOptInt != 6 && iOptInt != 7) {
                        c20816416Rb3.getMAnimator().end();
                        ((C20816416Rb) aObserverS271S0100000_42.l0).setAlpha(0.0f);
                    } else {
                        if (c20816416Rb3.getAlpha() == 1.0f) {
                            return;
                        }
                        ((C20816416Rb) aObserverS271S0100000_42.l0).getMAnimator().start();
                    }
                }
            }
        }
    }

    public static final void onChanged$24(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        List<C20688215qf> listLIZJ;
        C16SN c16snLIZJ;
        int iOptInt = ((JSONObject) obj).optInt("state");
        OldGoodsHeaderView oldGoodsHeaderView = (OldGoodsHeaderView) aObserverS271S0100000_42.l0;
        oldGoodsHeaderView.H0 = iOptInt;
        if (oldGoodsHeaderView.U) {
            oldGoodsHeaderView.LJJJJJL(iOptInt);
            OldGoodsHeaderView oldGoodsHeaderView2 = (OldGoodsHeaderView) aObserverS271S0100000_42.l0;
            C16P8 model = oldGoodsHeaderView2.getModel();
            if (model != null && (c16snLIZJ = model.LIZJ()) != null) {
                listLIZJ = c16snLIZJ.LIZJ();
            } else {
                listLIZJ = null;
            }
            oldGoodsHeaderView2.LJJJJIZL(iOptInt, listLIZJ);
            if (!Intrinsics.areEqual(((OldGoodsHeaderView) aObserverS271S0100000_42.l0).E.X2().e.getValue(), Boolean.TRUE)) {
                if (iOptInt != 6 && iOptInt != 7) {
                    ((OldGoodsHeaderView) aObserverS271S0100000_42.l0).getMAnimator().end();
                    ((OldGoodsHeaderView) aObserverS271S0100000_42.l0).setAlpha(0.0f);
                } else {
                    if (((OldGoodsHeaderView) aObserverS271S0100000_42.l0).getAlpha() == 1.0f) {
                        return;
                    }
                    ((OldGoodsHeaderView) aObserverS271S0100000_42.l0).getMAnimator().start();
                }
            }
        }
    }

    public static final void onChanged$28(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        C1907990zdq it = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiSimpleLynxView poiSimpleLynxView = ((PoiDetailNavigationBar) aObserverS271S0100000_42.l0).f8038O;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJI(it);
        }
        int i = it.LJ;
        float f = 0.0f;
        if (i < 0) {
            ((PoiDetailNavigationBar) aObserverS271S0100000_42.l0).LJJJJIZL(0.0f, false);
            C1911920zkB.LIZ((PoiDetailNavigationBar) aObserverS271S0100000_42.l0, 0.0f);
            return;
        }
        PoiDetailNavigationBar poiDetailNavigationBar = (PoiDetailNavigationBar) aObserverS271S0100000_42.l0;
        int i2 = poiDetailNavigationBar.x;
        int i3 = poiDetailNavigationBar.w;
        if (i2 >= i3) {
            if (i >= i2) {
                f = 1.0f;
            } else if (i > i3) {
                f = (i - i3) / (i2 - i3);
            }
            poiDetailNavigationBar.LJJJJIZL(f, false);
            C1911920zkB.LIZ(poiDetailNavigationBar, f);
        }
        if (i > poiDetailNavigationBar.y) {
            poiDetailNavigationBar.LJJJJL(true);
        } else {
            poiDetailNavigationBar.LJJJJL(false);
        }
    }

    public static final void onChanged$36(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = it.optString("muted", "0");
        Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"muted\", \"0\")");
        C164B c164b = ((PoiContentPlayerView) aObserverS271S0100000_42.l0).p;
        if (c164b != null) {
            c164b.LLLLIL(Intrinsics.areEqual(strOptString, ProfileManager.VERSION));
        }
        ((PoiContentPlayerView) aObserverS271S0100000_42.l0).n.setVideoMuteRes(Intrinsics.areEqual(strOptString, ProfileManager.VERSION));
        HostServiceUtilsKt.LJJJJZ().LIZIZ("poi_repo", "poi_head_video_play_mute_status", Intrinsics.areEqual(strOptString, ProfileManager.VERSION));
    }

    public static final void onChanged$44(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        boolean z;
        C16Z7 c16z7 = ((GeneralAnchorExtension) aObserverS271S0100000_42.l0).a;
        C16Z7 c16z72 = null;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        boolean z2 = true;
        if (c16z7.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        ((GeneralAnchorExtension) aObserverS271S0100000_42.l0).refreshAnchorShow();
        C16Z7 c16z73 = ((GeneralAnchorExtension) aObserverS271S0100000_42.l0).a;
        if (c16z73 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z73 = null;
        }
        if (c16z73.getVisibility() != 0) {
            z2 = false;
        }
        if (!z && z2) {
            GeneralAnchorExtension generalAnchorExtension = (GeneralAnchorExtension) aObserverS271S0100000_42.l0;
            generalAnchorExtension.c = generalAnchorExtension.LIZJ();
            C16Z7 c16z74 = ((GeneralAnchorExtension) aObserverS271S0100000_42.l0).a;
            if (c16z74 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z74 = null;
            }
            c16z74.LJII(((GeneralAnchorExtension) aObserverS271S0100000_42.l0).c);
            GeneralAnchorExtension generalAnchorExtension2 = (GeneralAnchorExtension) aObserverS271S0100000_42.l0;
            AnchorPublishStruct anchorPublishStruct = generalAnchorExtension2.c;
            if (anchorPublishStruct != null) {
                C16Z7 c16z75 = generalAnchorExtension2.a;
                if (c16z75 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    c16z72 = c16z75;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16z72, new ACListenerS54S0200000_42(anchorPublishStruct, generalAnchorExtension2, 29));
            }
        }
    }

    public static final void onChanged$45(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        Aweme aweme;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = ((IMShareIconFlipPresenter) aObserverS271S0100000_42.l0).g;
        String eventType = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && it == aweme.getAid()) {
            IMModuleTag iMModuleTag = IMModuleTag.SHARE_ICON_FLIP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sharepresenter: complete=");
            sb.append(it);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            VideoItemParams videoItemParams2 = ((IMShareIconFlipPresenter) aObserverS271S0100000_42.l0).g;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            }
            IMShareIconFlipPresenter.LJJJJL(it, eventType);
        }
    }

    public static final void onChanged$46(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        Aweme aweme;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = ((IMShareIconFlipPresenter) aObserverS271S0100000_42.l0).g;
        String eventType = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && it == aweme.getAid()) {
            IMModuleTag iMModuleTag = IMModuleTag.SHARE_ICON_FLIP;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sharepresenter: complete=");
            sb.append(it);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            VideoItemParams videoItemParams2 = ((IMShareIconFlipPresenter) aObserverS271S0100000_42.l0).g;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            }
            IMShareIconFlipPresenter.LJJJJL(it, eventType);
        }
    }

    public static final void onChanged$48(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = it.optString("muted", "0");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        AnonymousClass1646 anonymousClass1646 = ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).o;
        if (anonymousClass1646 != null) {
            anonymousClass1646.LLLLIL(Intrinsics.areEqual(strOptString, ProfileManager.VERSION));
        }
        ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).f11439m.setVideoMuteRes(Intrinsics.areEqual(strOptString, ProfileManager.VERSION));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).storeBoolean("poi_head_video_play_mute_status", Intrinsics.areEqual(strOptString, ProfileManager.VERSION));
    }

    public static final void onChanged$5(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        SimpleLynxView simpleLynxView;
        String traceSessionId;
        String traceSessionId2;
        C20789016Gn c20789016Gn = (C20789016Gn) obj;
        final CustomAlbumActivity customAlbumActivity = (CustomAlbumActivity) aObserverS271S0100000_42.l0;
        String strLIZIZ = c20789016Gn.LIZIZ();
        String strLIZ = c20789016Gn.LIZ();
        if (!customAlbumActivity.b && (simpleLynxView = customAlbumActivity.g) != null) {
            if (strLIZ == null) {
                strLIZ = "{}";
            }
            PoiAlbumParams poiAlbumParams = customAlbumActivity.e;
            String str = "";
            if (poiAlbumParams == null || (traceSessionId = poiAlbumParams.getTraceSessionId()) == null) {
                traceSessionId = "";
            }
            PoiAlbumParams poiAlbumParams2 = customAlbumActivity.e;
            if (poiAlbumParams2 != null && (traceSessionId2 = poiAlbumParams2.getTraceSessionId()) != null) {
                str = traceSessionId2;
            }
            simpleLynxView.LIZ(strLIZIZ, strLIZ, traceSessionId, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str)), new InterfaceC1915310zpe() { // from class: X.16Gl
                @Override // X.InterfaceC1915310zpe
                public final Map<String, Object> getGlobalProps() {
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // X.InterfaceC1915310zpe
                public final Map<String, Object> LIZ() {
                    String poiId;
                    String poiName;
                    String productId;
                    String extraParams;
                    String traceSessionId3;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    CustomAlbumActivity customAlbumActivity2 = customAlbumActivity;
                    PoiAlbumParams poiAlbumParams3 = customAlbumActivity2.e;
                    String str2 = "";
                    if (poiAlbumParams3 == null || (poiId = poiAlbumParams3.getPoiId()) == null) {
                        poiId = "";
                    }
                    linkedHashMap.put("poi_id", poiId);
                    PoiAlbumParams poiAlbumParams4 = customAlbumActivity2.e;
                    if (poiAlbumParams4 == null || (poiName = poiAlbumParams4.getPoiName()) == null) {
                        poiName = "";
                    }
                    linkedHashMap.put("poi_name", poiName);
                    PoiAlbumParams poiAlbumParams5 = customAlbumActivity2.e;
                    if (poiAlbumParams5 == null || (productId = poiAlbumParams5.getProductId()) == null) {
                        productId = "";
                    }
                    linkedHashMap.put("product_id", productId);
                    PoiAlbumParams poiAlbumParams6 = customAlbumActivity2.e;
                    if (poiAlbumParams6 != null && (traceSessionId3 = poiAlbumParams6.getTraceSessionId()) != null) {
                        str2 = traceSessionId3;
                    }
                    linkedHashMap.put("trace_session_id", str2);
                    PoiAlbumParams poiAlbumParams7 = customAlbumActivity2.e;
                    if (poiAlbumParams7 == null || (extraParams = poiAlbumParams7.getExtraParams()) == null) {
                        extraParams = "{}";
                    }
                    linkedHashMap.put("extra_params", extraParams);
                    return linkedHashMap;
                }
            });
        }
    }

    public static final void onChanged$6(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        SimpleLynxView simpleLynxView;
        String traceSessionId;
        String productId;
        String traceSessionId2;
        C20789016Gn c20789016Gn = (C20789016Gn) obj;
        CustomAlbumActivity customAlbumActivity = (CustomAlbumActivity) aObserverS271S0100000_42.l0;
        String strLIZIZ = c20789016Gn.LIZIZ();
        String strLIZ = c20789016Gn.LIZ();
        if (!customAlbumActivity.b && (simpleLynxView = customAlbumActivity.h) != null) {
            if (strLIZ == null) {
                strLIZ = "{}";
            }
            PoiAlbumParams poiAlbumParams = customAlbumActivity.e;
            String str = "";
            if (poiAlbumParams == null || (traceSessionId = poiAlbumParams.getTraceSessionId()) == null) {
                traceSessionId = "";
            }
            Pair[] pairArr = new Pair[3];
            PoiAlbumParams poiAlbumParams2 = customAlbumActivity.e;
            if (poiAlbumParams2 == null || (productId = poiAlbumParams2.getProductId()) == null) {
                productId = "";
            }
            pairArr[0] = TuplesKt.to("activity_id", productId);
            PoiAlbumParams poiAlbumParams3 = customAlbumActivity.e;
            if (poiAlbumParams3 != null && (traceSessionId2 = poiAlbumParams3.getTraceSessionId()) != null) {
                str = traceSessionId2;
            }
            pairArr[1] = TuplesKt.to("trace_session_id", str);
            pairArr[2] = TuplesKt.to("album_bottom_bar", ProfileManager.VERSION);
            simpleLynxView.LIZ(strLIZIZ, strLIZ, traceSessionId, MapsKt__MapsKt.mapOf(pairArr), null);
        }
    }

    public static final void onChanged$7(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        DmtStatusView dmtStatusView;
        if (obj == CustomAlbumViewModel.RequestStatus.FAIL) {
            DmtStatusView dmtStatusView2 = ((CustomAlbumActivity) aObserverS271S0100000_42.l0).i;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setVisibility(0);
            }
            DmtStatusView dmtStatusView3 = ((CustomAlbumActivity) aObserverS271S0100000_42.l0).i;
            if (dmtStatusView3 != null) {
                dmtStatusView3.showError();
                return;
            }
            return;
        }
        if (obj == CustomAlbumViewModel.RequestStatus.LOADING) {
            DmtStatusView dmtStatusView4 = ((CustomAlbumActivity) aObserverS271S0100000_42.l0).i;
            if (dmtStatusView4 != null) {
                dmtStatusView4.setVisibility(0);
            }
            DmtStatusView dmtStatusView5 = ((CustomAlbumActivity) aObserverS271S0100000_42.l0).i;
            if (dmtStatusView5 == null) {
                return;
            }
            dmtStatusView5.showLoading();
            return;
        }
        if (obj != CustomAlbumViewModel.RequestStatus.SUCCESS || (dmtStatusView = ((CustomAlbumActivity) aObserverS271S0100000_42.l0).i) == null) {
            return;
        }
        dmtStatusView.setVisibility(8);
    }

    public static final void onChanged$33(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        int iLIZ;
        CustomBottomBehavior customBottomBehavior;
        PoiSimpleLynxView poiSimpleLynxView;
        C1907990zdq it = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1918360zuZ interfaceC1918360zuZ = ((PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0).v;
        if (interfaceC1918360zuZ != null) {
            interfaceC1918360zuZ.LIZJ(it);
        }
        PoiQuickPageBackgroundView poiQuickPageBackgroundView = (PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0;
        if (poiQuickPageBackgroundView.z && (poiSimpleLynxView = poiQuickPageBackgroundView.E) != null) {
            poiSimpleLynxView.LJI(it);
        }
        Integer value = ((PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0).getDataCenter().LJJJIL().getValue();
        if (value == null) {
            value = Integer.valueOf(C1918330zuW.LIZ());
        }
        int iIntValue = value.intValue();
        PoiQuickPageBackgroundView poiQuickPageBackgroundView2 = (PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0;
        if (poiQuickPageBackgroundView2.V0) {
            if (poiQuickPageBackgroundView2.LJJJJL()) {
                PoiQuickPageBackgroundView poiQuickPageBackgroundView3 = (PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0;
                AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = poiQuickPageBackgroundView3.getDitoViewModel().a.gW();
                if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
                    iLIZ = customBottomBehavior.Q;
                } else {
                    iLIZ = C1918330zuW.LIZ();
                }
                if (it.LJ < iLIZ / 2) {
                    if (!poiQuickPageBackgroundView3.A) {
                        poiQuickPageBackgroundView3.A = true;
                        TripPoiHeadWidget tripPoiHeadWidget = poiQuickPageBackgroundView3.D;
                        if (tripPoiHeadWidget != null) {
                            tripPoiHeadWidget.LJI();
                        }
                        PoiContentPlayerView poiContentPlayerView = poiQuickPageBackgroundView3.f8041J;
                        if (poiContentPlayerView != null) {
                            poiContentPlayerView.LJI();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!poiQuickPageBackgroundView3.A) {
                    return;
                }
                poiQuickPageBackgroundView3.A = false;
                TripPoiHeadWidget tripPoiHeadWidget2 = poiQuickPageBackgroundView3.D;
                if (tripPoiHeadWidget2 != null) {
                    tripPoiHeadWidget2.LJFF();
                }
                PoiContentPlayerView poiContentPlayerView2 = poiQuickPageBackgroundView3.f8041J;
                if (poiContentPlayerView2 == null) {
                    return;
                }
                poiContentPlayerView2.LJFF();
                return;
            }
            int i = it.LJ;
            int i2 = -iIntValue;
            if (i >= i2 && i <= i2 / 2) {
                PoiQuickPageBackgroundView poiQuickPageBackgroundView4 = (PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0;
                if (poiQuickPageBackgroundView4.A) {
                    return;
                }
                poiQuickPageBackgroundView4.A = true;
                TripPoiHeadWidget tripPoiHeadWidget3 = poiQuickPageBackgroundView4.D;
                if (tripPoiHeadWidget3 != null) {
                    tripPoiHeadWidget3.LJI();
                }
                PoiContentPlayerView poiContentPlayerView3 = ((PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0).f8041J;
                if (poiContentPlayerView3 == null) {
                    return;
                }
                poiContentPlayerView3.LJI();
                return;
            }
            PoiQuickPageBackgroundView poiQuickPageBackgroundView5 = (PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0;
            if (!poiQuickPageBackgroundView5.A) {
                return;
            }
            poiQuickPageBackgroundView5.A = false;
            TripPoiHeadWidget tripPoiHeadWidget4 = poiQuickPageBackgroundView5.D;
            if (tripPoiHeadWidget4 != null) {
                tripPoiHeadWidget4.LJFF();
            }
            PoiContentPlayerView poiContentPlayerView4 = ((PoiQuickPageBackgroundView) aObserverS271S0100000_42.l0).f8041J;
            if (poiContentPlayerView4 == null) {
                return;
            }
            poiContentPlayerView4.LJFF();
        }
    }

    public static final void onChanged$4(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) throws Resources.NotFoundException {
        CustomAlbumViewModel.RequestStatus value;
        MutableLiveData<CustomAlbumViewModel.RequestStatus> mutableLiveData;
        final List listMutableListOf = (List) obj;
        final CustomAlbumActivity customAlbumActivity = (CustomAlbumActivity) aObserverS271S0100000_42.l0;
        CustomAlbumViewModel customAlbumViewModel = customAlbumActivity.l;
        if (customAlbumViewModel != null && (mutableLiveData = customAlbumViewModel.f) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value == CustomAlbumViewModel.RequestStatus.SUCCESS) {
            customAlbumActivity.f8022m.clear();
            if (listMutableListOf == null) {
                listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new TabInfo("全部", "", "", "", Integer.valueOf(PhotoPageTabStruct.PHOTO.getValue()), false));
            }
            if (listMutableListOf.size() <= 1) {
                DmtTabLayout dmtTabLayout = customAlbumActivity.j;
                if (dmtTabLayout != null) {
                    dmtTabLayout.setVisibility(8);
                }
            } else {
                DmtTabLayout dmtTabLayout2 = customAlbumActivity.j;
                if (dmtTabLayout2 != null) {
                    dmtTabLayout2.setVisibility(0);
                }
                final DmtTabLayout dmtTabLayout3 = customAlbumActivity.j;
                if (dmtTabLayout3 != null) {
                    if (listMutableListOf.size() <= 3) {
                        dmtTabLayout3.setTabMode(1);
                        dmtTabLayout3.setTabPaddingStart((int) C1878450ysC.LIZ(dmtTabLayout3.getContext(), 8.0f));
                        dmtTabLayout3.setTabPaddingEnd((int) C1878450ysC.LIZ(dmtTabLayout3.getContext(), 8.0f));
                    } else {
                        dmtTabLayout3.setTabPaddingStart((int) C1878450ysC.LIZ(dmtTabLayout3.getContext(), 16.0f));
                        dmtTabLayout3.setTabPaddingStart((int) C1878450ysC.LIZ(dmtTabLayout3.getContext(), 16.0f));
                    }
                    dmtTabLayout3.LJIJJ((int) C1878450ysC.LIZ(dmtTabLayout3.getContext(), 16.0f), (int) C1878450ysC.LIZ(dmtTabLayout3.getContext(), 8.0f));
                    dmtTabLayout3.setCustomTabViewResId(R.layout.__res_0x7f0d2d39);
                    dmtTabLayout3.setupWithViewPager(customAlbumActivity.k);
                    dmtTabLayout3.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.16Gj
                        @Override // X.InterfaceC1214170ham
                        public final void LIZ(DmtTabLayout.Tab tab) {
                            String traceSessionId;
                            String extraMobParams;
                            int i = customAlbumActivity.a;
                            int position = tab.getPosition();
                            if (position >= 0 && position < listMutableListOf.size()) {
                                tab.LIZIZ();
                                PoiAlbumParams poiAlbumParams = customAlbumActivity.e;
                                if (poiAlbumParams == null || (traceSessionId = poiAlbumParams.getTraceSessionId()) == null) {
                                    traceSessionId = "";
                                }
                                PoiAlbumParams poiAlbumParams2 = customAlbumActivity.e;
                                if (poiAlbumParams2 != null) {
                                    extraMobParams = poiAlbumParams2.getExtraMobParams();
                                } else {
                                    extraMobParams = null;
                                }
                                TabInfo fromTabInfo = listMutableListOf.get(i);
                                TabInfo toTabInfo = listMutableListOf.get(position);
                                Intrinsics.checkNotNullParameter(fromTabInfo, "fromTabInfo");
                                Intrinsics.checkNotNullParameter(toTabInfo, "toTabInfo");
                                C1909230zfq c1909230zfq = new C1909230zfq();
                                JSONObject jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(traceSessionId);
                                if (jSONObjectLIZJ != null) {
                                    AnonymousClass1666.LIZ(jSONObjectLIZJ, c1909230zfq);
                                }
                                if (extraMobParams != null) {
                                    try {
                                        AnonymousClass1666.LIZ(new JSONObject(extraMobParams), c1909230zfq);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.al.uti.cus14", "mswtab", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                }
                                c1909230zfq.LIZ(i + 1, "from_tab_index");
                                c1909230zfq.LJ("from_tab", fromTabInfo.getTabName());
                                c1909230zfq.LIZ(position + 1, "to_tab_index");
                                c1909230zfq.LJ("to_tab", toTabInfo.getTabName());
                                c1909230zfq.LJ("tab_pic_num", toTabInfo.getTabCount());
                                Map<String, String> map = c1909230zfq.LIZ;
                                Intrinsics.checkNotNullExpressionValue(map, "builder\n            .app…t)\n            .builder()");
                                C1015280cPz.LIZJ("switch_tab", map);
                            }
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(dmtTabLayout3.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.16Gk
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            String traceSessionId;
                            String extraMobParams;
                            Rect rect = new Rect();
                            int size = listMutableListOf.size();
                            for (int i = 0; i < size; i++) {
                                View viewLJIIL = dmtTabLayout3.LJIIL(i);
                                if (viewLJIIL != null) {
                                    CustomAlbumActivity customAlbumActivity2 = customAlbumActivity;
                                    List<TabInfo> list = listMutableListOf;
                                    if (viewLJIIL.getLocalVisibleRect(rect) && rect.right >= viewLJIIL.getWidth() && !customAlbumActivity2.f8022m.contains(Integer.valueOf(i))) {
                                        customAlbumActivity2.f8022m.add(Integer.valueOf(i));
                                        PoiAlbumParams poiAlbumParams = customAlbumActivity2.e;
                                        if (poiAlbumParams == null || (traceSessionId = poiAlbumParams.getTraceSessionId()) == null) {
                                            traceSessionId = "";
                                        }
                                        PoiAlbumParams poiAlbumParams2 = customAlbumActivity2.e;
                                        if (poiAlbumParams2 != null) {
                                            extraMobParams = poiAlbumParams2.getExtraMobParams();
                                        } else {
                                            extraMobParams = null;
                                        }
                                        TabInfo tabInfo = list.get(i);
                                        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
                                        C1909230zfq c1909230zfq = new C1909230zfq();
                                        JSONObject jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(traceSessionId);
                                        if (jSONObjectLIZJ != null) {
                                            AnonymousClass1666.LIZ(jSONObjectLIZJ, c1909230zfq);
                                        }
                                        if (extraMobParams != null) {
                                            try {
                                                AnonymousClass1666.LIZ(new JSONObject(extraMobParams), c1909230zfq);
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.lo.pd.al.uti.cus14", "mstab", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                        }
                                        c1909230zfq.LIZ(i + 1, "tab_order");
                                        c1909230zfq.LJ("tab_name", tabInfo.getTabName());
                                        c1909230zfq.LJ("tab_pic_num", tabInfo.getTabCount());
                                        Map<String, String> map = c1909230zfq.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(map, "builder\n            .app…t)\n            .builder()");
                                        C1015280cPz.LIZJ("show_tab", map);
                                    }
                                }
                            }
                        }
                    });
                }
            }
            customAlbumActivity.c = false;
            ViewPager viewPager = customAlbumActivity.k;
            if (viewPager != null) {
                FragmentManager supportFragmentManager = customAlbumActivity.getSupportFragmentManager();
                int i = customAlbumActivity.d;
                customAlbumActivity.d = i + 1;
                viewPager.setAdapter(new C0BFS(listMutableListOf, supportFragmentManager, customAlbumActivity, i));
            }
            ViewPager viewPager2 = customAlbumActivity.k;
            if (viewPager2 != null) {
                viewPager2.removeOnPageChangeListener(customAlbumActivity.n);
            }
            ViewPager viewPager3 = customAlbumActivity.k;
            if (viewPager3 != null) {
                viewPager3.addOnPageChangeListener(customAlbumActivity.n);
            }
        }
    }

    public static final void onChanged$9(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        boolean zAreEqual;
        Object obj2;
        Uri uri;
        String str;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() == 2 || ((Number) it.getFirst()).intValue() == 3) {
            C16PI c16pi = C16PK.LIZ;
            if (c16pi != null) {
                zAreEqual = Intrinsics.areEqual(c16pi.LJJLIIIJJI(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                Map<String, String> map = ((GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0).g1;
                if (map != null) {
                    obj2 = ((LinkedHashMap) map).get("enter_from");
                } else {
                    obj2 = null;
                }
                if (!Intrinsics.areEqual(obj2, "livebroadcasting") && (uri = ((GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0).X2().b) != null) {
                    GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0;
                    String queryParameter = uri.getQueryParameter("popup");
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (queryParameter != null && queryParameter.length() != 0 && !Intrinsics.areEqual(queryParameter, "0")) {
                        str = "lynxview_popup";
                    } else {
                        str = "lynxview";
                    }
                    Uri uriBuild = builderBuildUpon.authority(str).path("").build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "nativeUri.buildUpon()\n  …        .path(\"\").build()");
                    HostServiceUtilsKt.LJJJJI().openSchema(goodsDetailBizContainerFragment.getContext(), uriBuild.toString());
                    goodsDetailBizContainerFragment.sW();
                }
            }
            ((GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0).LLLZZIL().LJFF("invoke_disaster_tolerance_log", null, null);
            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment2 = (GoodsDetailBizContainerFragment) aObserverS271S0100000_42.l0;
            if (!goodsDetailBizContainerFragment2.C2) {
                goodsDetailBizContainerFragment2.C2 = true;
                goodsDetailBizContainerFragment2.yW();
            }
        }
    }

    public static final void onChanged$17(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        C1876207Gj c1876207Gj;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GoodsDetailStatusView goodsDetailStatusView = (GoodsDetailStatusView) aObserverS271S0100000_42.l0;
        DmtStatusView dmtStatusView = null;
        if (goodsDetailStatusView.G) {
            DmtStatusView dmtStatusView2 = goodsDetailStatusView.z;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_view");
                dmtStatusView2 = null;
            }
            dmtStatusView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
            if (((GoodsDetailStatusView) aObserverS271S0100000_42.l0).v.X2().d > 0) {
                DmtStatusView dmtStatusView3 = ((GoodsDetailStatusView) aObserverS271S0100000_42.l0).z;
                if (dmtStatusView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status_view");
                    dmtStatusView3 = null;
                }
                ViewGroup.LayoutParams layoutParams = dmtStatusView3.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 80;
                    layoutParams.height = ((GoodsDetailStatusView) aObserverS271S0100000_42.l0).v.X2().d;
                }
                Integer numL6 = ((GoodsDetailStatusView) aObserverS271S0100000_42.l0).v.L6();
                if (numL6 != null) {
                    DmtStatusView dmtStatusView4 = ((GoodsDetailStatusView) aObserverS271S0100000_42.l0).z;
                    if (dmtStatusView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status_view");
                        dmtStatusView4 = null;
                    }
                    dmtStatusView4.setOutlineProvider(new C1828860xaD(numL6.intValue()));
                    DmtStatusView dmtStatusView5 = ((GoodsDetailStatusView) aObserverS271S0100000_42.l0).z;
                    if (dmtStatusView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status_view");
                        dmtStatusView5 = null;
                    }
                    dmtStatusView5.setClipToOutline(true);
                }
            }
        } else {
            DmtStatusView dmtStatusView6 = goodsDetailStatusView.z;
            if (dmtStatusView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_view");
                dmtStatusView6 = null;
            }
            dmtStatusView6.setBackgroundColor(((Number) it.getSecond()).intValue());
        }
        int iIntValue = ((Number) it.getFirst()).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        GoodsDetailStatusView goodsDetailStatusView2 = (GoodsDetailStatusView) aObserverS271S0100000_42.l0;
                        goodsDetailStatusView2.F = false;
                        DmtStatusView dmtStatusView7 = goodsDetailStatusView2.z;
                        if (dmtStatusView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("status_view");
                        } else {
                            dmtStatusView = dmtStatusView7;
                        }
                        dmtStatusView.showEmpty();
                        return;
                    }
                    return;
                }
                GoodsDetailStatusView goodsDetailStatusView3 = (GoodsDetailStatusView) aObserverS271S0100000_42.l0;
                goodsDetailStatusView3.F = true;
                IPoiLynxKitDelegate iPoiLynxKitDelegate = goodsDetailStatusView3.B;
                if (iPoiLynxKitDelegate != null) {
                    IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("rawData", goodsDetailStatusView3.getRawData())), null, 4, null);
                }
                DmtStatusView dmtStatusView8 = ((GoodsDetailStatusView) aObserverS271S0100000_42.l0).z;
                if (dmtStatusView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status_view");
                } else {
                    dmtStatusView = dmtStatusView8;
                }
                dmtStatusView.showError();
                return;
            }
            GoodsDetailStatusView goodsDetailStatusView4 = (GoodsDetailStatusView) aObserverS271S0100000_42.l0;
            goodsDetailStatusView4.F = false;
            C16RL c16rl = goodsDetailStatusView4.E;
            if (c16rl != null) {
                goodsDetailStatusView4.v.Se().LIZJ(c16rl);
            }
            DmtStatusView dmtStatusView9 = goodsDetailStatusView4.z;
            if (dmtStatusView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_view");
            } else {
                dmtStatusView = dmtStatusView9;
            }
            dmtStatusView.reset();
            return;
        }
        GoodsDetailStatusView goodsDetailStatusView5 = (GoodsDetailStatusView) aObserverS271S0100000_42.l0;
        if (goodsDetailStatusView5.D) {
            return;
        }
        DmtStatusView dmtStatusView10 = goodsDetailStatusView5.z;
        if (dmtStatusView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
        } else {
            dmtStatusView = dmtStatusView10;
        }
        dmtStatusView.showLoading();
        if (!C2065507wI.LIZ(((GoodsDetailStatusView) aObserverS271S0100000_42.l0).w.invoke()) || (c1876207Gj = ((GoodsDetailStatusView) aObserverS271S0100000_42.l0).A) == null || c1876207Gj.a.getVisibility() != 0) {
            return;
        }
        c1876207Gj.a.startAnimate();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00f0  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$34(Y.AObserverS271S0100000_42 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS271S0100000_42.onChanged$34(Y.AObserverS271S0100000_42, java.lang.Object):void");
    }

    public static final void onChanged$35(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW;
        InterfaceC207586164v interfaceC207586164v;
        BounceExpandBehavior bounceExpandBehavior;
        DitoViewModel ditoViewModel;
        DitoFragment ditoFragment;
        CustomBottomBehavior customBottomBehavior;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2;
        HeadUnfoldState headUnfoldState;
        int i;
        CustomBottomBehavior customBottomBehavior2;
        DitoViewModel ditoViewModel2;
        DitoFragment ditoFragment2;
        DitoViewModel ditoViewModel3;
        DitoFragment ditoFragment3;
        Object next;
        InterfaceC207586164v interfaceC207586164v2;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = it.optString("tab_id");
        int iOptInt = it.optInt("inner_index");
        if (Intrinsics.areEqual(it.optString("action"), "slide")) {
            PoiContentPlayerView poiContentPlayerView = (PoiContentPlayerView) aObserverS271S0100000_42.l0;
            if (!poiContentPlayerView.C) {
                List<C20646115js> list = poiContentPlayerView.l;
                if (list != null && (interfaceC207586164v2 = poiContentPlayerView.y) != null) {
                    interfaceC207586164v2.LJI(poiContentPlayerView.w, list);
                }
                ((PoiContentPlayerView) aObserverS271S0100000_42.l0).C = true;
            }
        }
        List<C20646115js> list2 = ((PoiContentPlayerView) aObserverS271S0100000_42.l0).l;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW3 = null;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((C20646115js) next).LIZJ(), strOptString)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C20646115js c20646115js = (C20646115js) next;
            if (c20646115js != null) {
                c20646115js.LJIIIIZZ = iOptInt + 1;
            }
        }
        ((PoiContentPlayerView) aObserverS271S0100000_42.l0).LJIIIIZZ(false);
        BaseDitoView<?> baseDitoView = ((PoiContentPlayerView) aObserverS271S0100000_42.l0).i;
        if (baseDitoView != null && (ditoViewModel3 = baseDitoView.getDitoViewModel()) != null && (ditoFragment3 = ditoViewModel3.a) != null) {
            abstractInteractBehaviorGW = ditoFragment3.gW();
        } else {
            abstractInteractBehaviorGW = null;
        }
        if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
            PoiContentPlayerView poiContentPlayerView2 = (PoiContentPlayerView) aObserverS271S0100000_42.l0;
            HeadUnfoldState headUnfoldState2 = customBottomBehavior.B;
            HeadUnfoldState headUnfoldState3 = HeadUnfoldState.STATE_HEAD_UNFOLD;
            if (headUnfoldState2 != headUnfoldState3) {
                poiContentPlayerView2.F = true;
                BaseDitoView<?> baseDitoView2 = poiContentPlayerView2.i;
                if (baseDitoView2 != null && (ditoViewModel2 = baseDitoView2.getDitoViewModel()) != null && (ditoFragment2 = ditoViewModel2.a) != null) {
                    abstractInteractBehaviorGW2 = ditoFragment2.gW();
                } else {
                    abstractInteractBehaviorGW2 = null;
                }
                if ((abstractInteractBehaviorGW2 instanceof CustomBottomBehavior) && (customBottomBehavior2 = (CustomBottomBehavior) abstractInteractBehaviorGW2) != null) {
                    headUnfoldState = customBottomBehavior2.B;
                } else {
                    headUnfoldState = null;
                }
                if (headUnfoldState == headUnfoldState3) {
                    i = 9;
                } else {
                    i = 6;
                }
                poiContentPlayerView2.LIZIZ(Integer.valueOf(i));
                customBottomBehavior.LJIILL();
            }
        }
        BaseDitoView<?> baseDitoView3 = ((PoiContentPlayerView) aObserverS271S0100000_42.l0).i;
        if (baseDitoView3 != null && (ditoViewModel = baseDitoView3.getDitoViewModel()) != null && (ditoFragment = ditoViewModel.a) != null) {
            abstractInteractBehaviorGW3 = ditoFragment.gW();
        }
        if ((abstractInteractBehaviorGW3 instanceof BounceExpandBehavior) && (bounceExpandBehavior = (BounceExpandBehavior) abstractInteractBehaviorGW3) != null) {
            bounceExpandBehavior.LJIILL();
        }
        PoiContentPlayerView poiContentPlayerView3 = (PoiContentPlayerView) aObserverS271S0100000_42.l0;
        if (!poiContentPlayerView3.D) {
            if (!Intrinsics.areEqual(poiContentPlayerView3.E, "click")) {
                ((PoiContentPlayerView) aObserverS271S0100000_42.l0).E = "slide";
            }
            PoiContentPlayerView poiContentPlayerView4 = (PoiContentPlayerView) aObserverS271S0100000_42.l0;
            List<C20646115js> list3 = poiContentPlayerView4.l;
            if (list3 != null && (interfaceC207586164v = poiContentPlayerView4.y) != null) {
                interfaceC207586164v.LJIIIZ(poiContentPlayerView4.E, list3.get(poiContentPlayerView4.x));
            }
            ((PoiContentPlayerView) aObserverS271S0100000_42.l0).D = true;
        }
    }

    public static final void onChanged$47(AObserverS271S0100000_42 aObserverS271S0100000_42, Object obj) {
        com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW;
        C164J c164j;
        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel ditoViewModel;
        com.bytedance.ies.ugc.aweme.dito.core.DitoFragment ditoFragment;
        com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior customBottomBehavior;
        com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW2;
        com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState headUnfoldState;
        int i;
        com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior customBottomBehavior2;
        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel ditoViewModel2;
        com.bytedance.ies.ugc.aweme.dito.core.DitoFragment ditoFragment2;
        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel ditoViewModel3;
        com.bytedance.ies.ugc.aweme.dito.core.DitoFragment ditoFragment3;
        Object next;
        C164J c164j2;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = it.optString("tab_id");
        int iOptInt = it.optInt("inner_index");
        if (Intrinsics.areEqual(it.optString("action"), "slide")) {
            com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView poiContentPlayerView = (com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0;
            if (!poiContentPlayerView.B) {
                List<C20646215jt> list = poiContentPlayerView.k;
                if (list != null && (c164j2 = poiContentPlayerView.x) != null) {
                    c164j2.LJI(poiContentPlayerView.v, list);
                }
                ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).B = true;
            }
        }
        List<C20646215jt> list2 = ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).k;
        com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW3 = null;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((C20646215jt) next).LIZJ(), strOptString)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C20646215jt c20646215jt = (C20646215jt) next;
            if (c20646215jt != null) {
                c20646215jt.LJIIIIZZ = iOptInt + 1;
            }
        }
        ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).LJFF(false);
        com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> baseDitoView = ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).h;
        if (baseDitoView != null && (ditoViewModel3 = baseDitoView.getDitoViewModel()) != null && (ditoFragment3 = ditoViewModel3.a) != null) {
            abstractInteractBehaviorDW = ditoFragment3.dW();
        } else {
            abstractInteractBehaviorDW = null;
        }
        if ((abstractInteractBehaviorDW instanceof com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior) && (customBottomBehavior = (com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior) abstractInteractBehaviorDW) != null) {
            com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView poiContentPlayerView2 = (com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0;
            com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState headUnfoldState2 = customBottomBehavior.B;
            com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState headUnfoldState3 = com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState.STATE_HEAD_UNFOLD;
            if (headUnfoldState2 != headUnfoldState3) {
                poiContentPlayerView2.E = true;
                com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> baseDitoView2 = poiContentPlayerView2.h;
                if (baseDitoView2 != null && (ditoViewModel2 = baseDitoView2.getDitoViewModel()) != null && (ditoFragment2 = ditoViewModel2.a) != null) {
                    abstractInteractBehaviorDW2 = ditoFragment2.dW();
                } else {
                    abstractInteractBehaviorDW2 = null;
                }
                if ((abstractInteractBehaviorDW2 instanceof com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior) && (customBottomBehavior2 = (com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior) abstractInteractBehaviorDW2) != null) {
                    headUnfoldState = customBottomBehavior2.B;
                } else {
                    headUnfoldState = null;
                }
                if (headUnfoldState == headUnfoldState3) {
                    i = 9;
                } else {
                    i = 6;
                }
                poiContentPlayerView2.LIZIZ(Integer.valueOf(i));
            }
        }
        com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> baseDitoView3 = ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).h;
        if (baseDitoView3 != null && (ditoViewModel = baseDitoView3.getDitoViewModel()) != null && (ditoFragment = ditoViewModel.a) != null) {
            abstractInteractBehaviorDW3 = ditoFragment.dW();
        }
        boolean z = abstractInteractBehaviorDW3 instanceof com.bytedance.ies.ugc.aweme.dito.interact.BounceExpandBehavior;
        com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView poiContentPlayerView3 = (com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0;
        if (!poiContentPlayerView3.C) {
            if (!Intrinsics.areEqual(poiContentPlayerView3.D, "click")) {
                ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).D = "slide";
            }
            com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView poiContentPlayerView4 = (com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0;
            List<C20646215jt> list3 = poiContentPlayerView4.k;
            if (list3 != null && (c164j = poiContentPlayerView4.x) != null) {
                c164j.LJIIIZ(poiContentPlayerView4.D, list3.get(poiContentPlayerView4.w));
            }
            ((com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView) aObserverS271S0100000_42.l0).C = true;
        }
    }
}
