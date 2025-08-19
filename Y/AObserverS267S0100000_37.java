package Y;

import X.AbstractC1913470zmg;
import X.C02A7;
import X.C032G;
import X.C0MF5;
import X.C0UMD;
import X.C1014760cP9;
import X.C1015280cPz;
import X.C1015770cQm;
import X.C1279420jI1;
import X.C16BM;
import X.C1758190vkE;
import X.C1882480yyh;
import X.C1882490yyi;
import X.C1903320zWJ;
import X.C1903330zWK;
import X.C1905690za8;
import X.C1906080zal;
import X.C1906130zaq;
import X.C1906310zb8;
import X.C1906330zbA;
import X.C1906350zbC;
import X.C1906390zbG;
import X.C1906490zbQ;
import X.C1906550zbW;
import X.C1906600zbb;
import X.C1906610zbc;
import X.C1906630zbe;
import X.C1906780zbt;
import X.C1906950zcA;
import X.C1907090zcO;
import X.C1907120zcR;
import X.C1907990zdq;
import X.C1908030zdu;
import X.C1908100ze1;
import X.C1908120ze3;
import X.C1908290zeK;
import X.C1908380zeT;
import X.C1908520zeh;
import X.C1908790zf8;
import X.C1908940zfN;
import X.C1909230zfq;
import X.C1909570zgO;
import X.C1909630zgU;
import X.C1909660zgX;
import X.C1909830zgo;
import X.C1909860zgr;
import X.C1909880zgt;
import X.C1909980zh3;
import X.C1910080zhD;
import X.C1910290zhY;
import X.C1910300zhZ;
import X.C1910330zhc;
import X.C1910390zhi;
import X.C1910400zhj;
import X.C1910470zhq;
import X.C1911200zj1;
import X.C1911360zjH;
import X.C1911500zjV;
import X.C1911520zjX;
import X.C1911550zja;
import X.C1911920zkB;
import X.C1912220zkf;
import X.C1912680zlP;
import X.C1912750zlW;
import X.C1912830zle;
import X.C1912860zlh;
import X.C1913500zmj;
import X.C1913540zmn;
import X.C1913560zmp;
import X.C1913680zn1;
import X.C1913720zn5;
import X.C1913900znN;
import X.C1914200znr;
import X.C1914690zoe;
import X.C1914790zoo;
import X.C1915230zpW;
import X.C1915240zpX;
import X.C1915600zq7;
import X.C1915670zqE;
import X.C1915740zqL;
import X.C1915790zqQ;
import X.C1915800zqR;
import X.C1915930zqe;
import X.C1915940zqf;
import X.C1916020zqn;
import X.C1916030zqo;
import X.C1916060zqr;
import X.C1916170zr2;
import X.C1916390zrO;
import X.C1916570zrg;
import X.C1916670zrq;
import X.C1917460zt7;
import X.C1917480zt9;
import X.C1917490ztA;
import X.C1917500ztB;
import X.C1918330zuW;
import X.C2383611ICm;
import X.C639130OvM;
import X.C952350amU;
import X.C965370b7U;
import X.DialogInterfaceOnCancelListenerC1334380kif;
import X.InterfaceC1007180cCv;
import X.InterfaceC1293750jf8;
import X.InterfaceC1908160ze7;
import X.InterfaceC1908640zet;
import X.InterfaceC1913580zmr;
import X.InterfaceC1914010znY;
import X.InterfaceC1914730zoi;
import X.InterfaceC1918360zuZ;
import X.InterfaceC207658167p;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin;
import com.bytedance.locallife.biz.plugin.JatoHardwareBoostPlugin;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.dito.common.data.DitoPageStatusData;
import com.bytedance.locallife.dito.common.experiment.PoiLynxOptExperiment;
import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import com.bytedance.locallife.dito.common.plugin.DitoBtmV2Plugin;
import com.bytedance.locallife.dito.common.plugin.DitoEventPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoFpsPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoImagePrefetchPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoMobPlugin;
import com.bytedance.locallife.dito.common.plugin.DitoTopShadowPlugin;
import com.bytedance.locallife.dito.common.view.DitoLoadMoreModel;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DialogWithWindowVisibility;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.DitoFragment$initDataCenter$10$1;
import com.bytedance.locallife.dito.core.DitoFragment$initDataCenter$11$1;
import com.bytedance.locallife.dito.core.DitoLayoutManager;
import com.bytedance.locallife.dito.core.manager.DitoUpdateData;
import com.bytedance.locallife.dito.core.update.Op;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoEvent;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.data.LayoutTypology;
import com.bytedance.locallife.dito.exception.DitoNetworkException;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.log.error.API_REQUEST_CLIENT_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_OTHER_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_SERVER_ERROR;
import com.bytedance.locallife.dito.log.error.BACKGROUND_UPDATE_ERROR;
import com.bytedance.locallife.dito.log.error.BODY_UPDATE_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_COMPONENT_DATA_EMPTY;
import com.bytedance.locallife.dito.log.error.DATA_CONTAINER_UPDATE_CONTAINER_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_GSON_PARSE_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_PARSE_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_PROVIDER_NOT_REGISTER;
import com.bytedance.locallife.dito.log.error.DITO_VIEW_HAS_PARENT;
import com.bytedance.locallife.dito.log.error.DITO_VIEW_NULL;
import com.bytedance.locallife.dito.log.error.FLOAT_UPDATE_ERROR;
import com.bytedance.locallife.dito.log.error.FOOTER_UPDATE_ERROR;
import com.bytedance.locallife.dito.log.error.HEADER_UPDATE_ERROR;
import com.bytedance.locallife.dito.log.error.NESTED_SCROLLER_ERROR;
import com.bytedance.locallife.dito.log.error.PRE_RENDER_ERROR;
import com.bytedance.locallife.dito.log.error.REFRESH_BODY_EMPTY;
import com.bytedance.locallife.dito.log.error.REFRESH_FOOTER_EMPTY;
import com.bytedance.locallife.dito.log.error.REFRESH_HEADER_EMPTY;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.performance.AbsComponentLifecyclePlugin;
import com.bytedance.locallife.dito.performance.DitoComponentPerformancePlugin;
import com.bytedance.locallife.dito.performance.DitoPagePerformancePlugin;
import com.bytedance.locallife.dito.plugin.DitoComponentStage;
import com.bytedance.locallife.dito.plugin.DitoComponentStaticsPlugin;
import com.bytedance.locallife.dito.plugin.DitoExceptionPlugin;
import com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin;
import com.bytedance.locallife.dito.plugin.DitoStickPlugin;
import com.bytedance.locallife.dito.plugin.DitoStickSpaceViewPlugin;
import com.bytedance.locallife.dito.view.DitoViewPagerView;
import com.bytedance.locallife.host.tempo2.view.PoiTempo2View;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.pdp.biz.common.plugin.GoodsDetailLifecyclePlugin;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.mob.GoodsDetailNoActionPlugin;
import com.bytedance.locallife.pdp.plugin.GoodsFmpPlugin;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageBackgroundView;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar;
import com.bytedance.locallife.poi.newdetail.widget.PoiInDoorBottomBar;
import com.bytedance.locallife.poi.newdetail.widget.lynx.PoiSimpleLynxView;
import com.bytedance.locallife.poi.poidetail.comment.plugin.PoiBusinessUgcSameUserRequestErrorHandlerPlugin;
import com.bytedance.locallife.poi.poidetail.container.component.PoiBaseLynxView;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessAutoScrollPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessCoiPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessHomedLiveFloatPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessLifecyclePlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessNoActionPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessQuickPageFeedPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessStatisticsPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.lynx.PoiLynxLifecycleEventPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.lynx.PoiLynxTabDitoPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitor0vvPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorChunkMonitorPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorContainerErrorPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorQuitMobPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfLynxPrefetchPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.ui.PoiUISkinPlugin;
import com.bytedance.locallife.poi.preload.PoiCardPreloadManager;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.gyf.barlibrary.ImmersionBar;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.poi.bean.PoiRouterExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS0S1501000_37;
import kotlin.jvm.internal.ALambdaS20S1500000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS35S0000100_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS71S0301000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class AObserverS267S0100000_37 implements Observer {
    public final int $t;
    public Object l0;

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
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
            case 65:
                onChanged$65(this, obj);
                break;
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
            case 68:
                onChanged$68(this, obj);
                break;
            case 69:
                onChanged$69(this, obj);
                break;
            case 70:
                onChanged$70(this, obj);
                break;
            case 71:
                onChanged$71(this, obj);
                break;
            case 72:
                onChanged$72(this, obj);
                break;
            case 73:
                onChanged$73(this, obj);
                break;
            case 74:
                onChanged$74(this, obj);
                break;
            case 75:
                onChanged$75(this, obj);
                break;
            case 76:
                onChanged$76(this, obj);
                break;
            case 77:
                onChanged$77(this, obj);
                break;
            case 78:
                onChanged$78(this, obj);
                break;
            case 79:
                onChanged$79(this, obj);
                break;
            case 80:
                onChanged$80(this, obj);
                break;
            case 81:
                onChanged$81(this, obj);
                break;
            case 82:
                onChanged$82(this, obj);
                break;
            case 83:
                onChanged$83(this, obj);
                break;
            case 84:
                onChanged$84(this, obj);
                break;
            case 85:
                onChanged$85(this, obj);
                break;
            case 86:
                onChanged$86(this, obj);
                break;
            case 87:
                onChanged$87(this, obj);
                break;
            case 88:
                onChanged$88(this, obj);
                break;
            case 89:
                onChanged$89(this, obj);
                break;
            case 90:
                onChanged$90(this, obj);
                break;
            case 91:
                onChanged$91(this, obj);
                break;
            case 92:
                onChanged$92(this, obj);
                break;
            case 93:
                onChanged$93(this, obj);
                break;
            case 94:
                onChanged$94(this, obj);
                break;
            case 95:
                onChanged$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onChanged$96(this, obj);
                break;
            case 97:
                onChanged$97(this, obj);
                break;
            case 98:
                onChanged$98(this, obj);
                break;
            case 99:
                onChanged$99(this, obj);
                break;
            case 100:
                onChanged$100(this, obj);
                break;
            case 101:
                onChanged$101(this, obj);
                break;
            case 102:
                onChanged$102(this, obj);
                break;
            case 103:
                onChanged$103(this, obj);
                break;
            case 104:
                onChanged$104(this, obj);
                break;
            case 105:
                onChanged$105(this, obj);
                break;
            case 106:
                onChanged$106(this, obj);
                break;
            case 107:
                onChanged$107(this, obj);
                break;
            case 108:
                onChanged$108(this, obj);
                break;
            case 109:
                onChanged$109(this, obj);
                break;
            case 110:
                onChanged$110(this, obj);
                break;
            case 111:
                onChanged$111(this, obj);
                break;
            case 112:
                onChanged$112(this, obj);
                break;
            case 113:
                onChanged$113(this, obj);
                break;
            case 114:
                onChanged$114(this, obj);
                break;
            case 115:
                onChanged$115(this, obj);
                break;
            case 116:
                onChanged$116(this, obj);
                break;
            case 117:
                onChanged$117(this, obj);
                break;
            case 118:
                onChanged$118(this, obj);
                break;
            case 119:
                onChanged$119(this, obj);
                break;
            case 120:
                onChanged$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onChanged$121(this, obj);
                break;
            case 122:
                onChanged$122(this, obj);
                break;
            case 123:
                onChanged$123(this, obj);
                break;
            case 124:
                onChanged$124(this, obj);
                break;
            case 125:
                onChanged$125(this, obj);
                break;
            case 126:
                onChanged$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                onChanged$127(this, obj);
                break;
            case 128:
                onChanged$128(this, obj);
                break;
            case 129:
                onChanged$129(this, obj);
                break;
            case 130:
                onChanged$130(this, obj);
                break;
            case 131:
                onChanged$131(this, obj);
                break;
            case 132:
                onChanged$132(this, obj);
                break;
            case 133:
                onChanged$133(this, obj);
                break;
            case 134:
                onChanged$134(this, obj);
                break;
            case 135:
                onChanged$135(this, obj);
                break;
            case 136:
                onChanged$136(this, obj);
                break;
            case 137:
                onChanged$137(this, obj);
                break;
            case 138:
                onChanged$138(this, obj);
                break;
            case 139:
                onChanged$139(this, obj);
                break;
            case 140:
                onChanged$140(this, obj);
                break;
            case 141:
                onChanged$141(this, obj);
                break;
            case 142:
                onChanged$142(this, obj);
                break;
            case 143:
                onChanged$143(this, obj);
                break;
            case 144:
                onChanged$144(this, obj);
                break;
            case 145:
                onChanged$145(this, obj);
                break;
            case 146:
                onChanged$146(this, obj);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                onChanged$147(this, obj);
                break;
            case 148:
                onChanged$148(this, obj);
                break;
            case 149:
                onChanged$149(this, obj);
                break;
            case 150:
                onChanged$150(this, obj);
                break;
            case 151:
                onChanged$151(this, obj);
                break;
            case 152:
                onChanged$152(this, obj);
                break;
            case 153:
                onChanged$153(this, obj);
                break;
            case 154:
                onChanged$154(this, obj);
                break;
            case 155:
                onChanged$155(this, obj);
                break;
            case 156:
                onChanged$156(this, obj);
                break;
            case 157:
                onChanged$157(this, obj);
                break;
            case 158:
                onChanged$158(this, obj);
                break;
            case 159:
                onChanged$159(this, obj);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                onChanged$160(this, obj);
                break;
            case 161:
                onChanged$161(this, obj);
                break;
            case 162:
                onChanged$162(this, obj);
                break;
            case 163:
                onChanged$163(this, obj);
                break;
            case 164:
                onChanged$164(this, obj);
                break;
            case 165:
                onChanged$165(this, obj);
                break;
            case 166:
                onChanged$166(this, obj);
                break;
            case 167:
                onChanged$167(this, obj);
                break;
            case 168:
                onChanged$168(this, obj);
                break;
            case 169:
                onChanged$169(this, obj);
                break;
            case 170:
                onChanged$170(this, obj);
                break;
            case 171:
                onChanged$171(this, obj);
                break;
            case 172:
                onChanged$172(this, obj);
                break;
            case 173:
                onChanged$173(this, obj);
                break;
            case 174:
                onChanged$174(this, obj);
                break;
        }
    }

    public AObserverS267S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$103(AObserverS267S0100000_37 aObserverS267S0100000_37, Object ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        GoodsDetailLifecyclePlugin goodsDetailLifecyclePlugin = (GoodsDetailLifecyclePlugin) aObserverS267S0100000_37.l0;
        ditoParams.getClass();
        goodsDetailLifecyclePlugin.getClass();
    }

    public static final void onChanged$109(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).LJJIIJ();
    }

    public static final void onChanged$11(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoBaseLynxView) aObserverS267S0100000_37.l0).LJJLIIIJLLLLLLLZ();
    }

    public static final void onChanged$114(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).r.LIZIZ("gotDitoResp");
    }

    public static final void onChanged$12(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsDitoBaseLynxView) aObserverS267S0100000_37.l0).LJJLIIJ();
    }

    public static final void onChanged$131(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        ((PoiBaseLynxView) aObserverS267S0100000_37.l0).LJLZ("poi_page_fmp_finish", (JSONObject) obj);
    }

    public static final void onChanged$138(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PoiBusinessAutoScrollPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL();
    }

    public static final void onChanged$140(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909880zgt ditoParams = (C1909880zgt) obj;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        ((PoiBusinessLifecyclePlugin) aObserverS267S0100000_37.l0).d = ditoParams.LIZ;
    }

    public static final void onChanged$153(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1914790zoo c1914790zoo = ((PoiMonitor0vvPlugin) aObserverS267S0100000_37.l0).d;
        if (c1914790zoo != null) {
            c1914790zoo.LJFF = true;
        }
    }

    public static final void onChanged$21(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909880zgt ditoParams = (C1909880zgt) obj;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        ((DitoFpsPlugin) aObserverS267S0100000_37.l0).e = ditoParams.LIZ;
    }

    public static final void onChanged$61(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseDitoModel) aObserverS267S0100000_37.l0).LJII();
    }

    public static final void onChanged$1(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).d;
        if (poiChainDurationMonitor != null) {
            C1906330zbA.LJ(poiChainDurationMonitor);
        }
    }

    public static final void onChanged$113(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).r.LIZIZ("updateBodyContainer");
    }

    public static final void onChanged$115(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).r.LIZIZ("updateBodyData");
    }

    public static final void onChanged$120(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW;
        C1911500zjV it = (C1911500zjV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ != null && (abstractInteractBehaviorGW = ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).gW()) != null) {
            abstractInteractBehaviorGW.LJIIIZ();
        }
    }

    public static final void onChanged$121(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        CustomBottomBehavior customBottomBehavior;
        int iOptInt = ((JSONObject) obj).optInt("half_expand_offset", 0);
        if (iOptInt >= 0) {
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).gW();
            if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
                customBottomBehavior.LJIIZILJ(iOptInt);
            }
        }
    }

    public static final void onChanged$132(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            ((PoiDetailBizContainerPlugin) aObserverS267S0100000_37.l0).LJJI(it);
        }
    }

    public static final void onChanged$133(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            ((PoiDetailBizContainerPlugin) aObserverS267S0100000_37.l0).LJJII(it);
        }
    }

    public static final void onChanged$135(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1907990zdq listScrollMessage = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(listScrollMessage, "listScrollMessage");
        PoiBusinessAutoScrollPlugin poiBusinessAutoScrollPlugin = (PoiBusinessAutoScrollPlugin) aObserverS267S0100000_37.l0;
        if (!poiBusinessAutoScrollPlugin.d && listScrollMessage.LIZIZ != 0) {
            poiBusinessAutoScrollPlugin.d = true;
        }
    }

    public static final void onChanged$136(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.LIZ) {
            ((PoiBusinessAutoScrollPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL();
        }
    }

    public static final void onChanged$137(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.LIZ) {
            ((PoiBusinessAutoScrollPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL();
        }
    }

    public static final void onChanged$150(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 4) {
            if (iIntValue == 6) {
                ((PoiLynxLifecycleEventPlugin) aObserverS267S0100000_37.l0).LJJIIZ("full_page");
                return;
            }
            return;
        }
        ((PoiLynxLifecycleEventPlugin) aObserverS267S0100000_37.l0).LJJIIZ("half_page");
    }

    public static final void onChanged$156(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "API_REQUEST_START")) {
            ((PoiMonitorContainerErrorPlugin) aObserverS267S0100000_37.l0).d = true;
        }
    }

    public static final void onChanged$169(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        PoiPerfFmpPlugin poiPerfFmpPlugin = (PoiPerfFmpPlugin) aObserverS267S0100000_37.l0;
        PoiChainDurationMonitor poiChainDurationMonitor = poiPerfFmpPlugin.d;
        if (poiChainDurationMonitor != null) {
            C1903320zWJ.LIZ.LIZIZ(poiChainDurationMonitor, poiPerfFmpPlugin.LJI().f);
        }
    }

    public static final void onChanged$173(AObserverS267S0100000_37 aObserverS267S0100000_37, Object preloadData) {
        Intrinsics.checkNotNullParameter(preloadData, "preloadData");
        PoiUISkinPlugin poiUISkinPlugin = (PoiUISkinPlugin) aObserverS267S0100000_37.l0;
        if (!poiUISkinPlugin.f) {
            poiUISkinPlugin.f = true;
            poiUISkinPlugin.LJJIIJZLJL();
        }
    }

    public static final void onChanged$2(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).g = ((JSONObject) obj).optString("router_mode");
        AbsDitoFmpPlugin absDitoFmpPlugin = (AbsDitoFmpPlugin) aObserverS267S0100000_37.l0;
        PoiChainDurationMonitor poiChainDurationMonitor = absDitoFmpPlugin.d;
        if (poiChainDurationMonitor != null) {
            poiChainDurationMonitor.LJII("router_mode", absDitoFmpPlugin.g);
        }
    }

    public static final void onChanged$30(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((BaseDitoView) aObserverS267S0100000_37.l0).getAutoDestroy()) {
            ((BaseDitoView) aObserverS267S0100000_37.l0).onDestroy();
        }
    }

    public static final void onChanged$31(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws Throwable {
        C1912220zkf.LJIILLIIL(((DitoFragment) aObserverS267S0100000_37.l0).eW(), HEADER_UPDATE_ERROR.LIZ, new ALambdaS562S0200000_37((DitoFragment) aObserverS267S0100000_37.l0, (DitoFragment) obj, (List<BaseDitoModel<?>>) 66));
    }

    public static final void onChanged$32(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws Throwable {
        C1912220zkf.LJIILLIIL(((DitoFragment) aObserverS267S0100000_37.l0).eW(), FLOAT_UPDATE_ERROR.LIZ, new ALambdaS562S0200000_37((DitoFragment) aObserverS267S0100000_37.l0, (DitoFragment) obj, (List<BaseDitoModel<?>>) 67));
    }

    public static final void onChanged$33(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws Throwable {
        C1912220zkf.LJIILLIIL(((DitoFragment) aObserverS267S0100000_37.l0).eW(), FOOTER_UPDATE_ERROR.LIZ, new ALambdaS562S0200000_37((DitoFragment) aObserverS267S0100000_37.l0, (DitoFragment) obj, (List<BaseDitoModel<?>>) 68));
    }

    public static final void onChanged$34(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws Throwable {
        C1912220zkf.LJIILLIIL(((DitoFragment) aObserverS267S0100000_37.l0).eW(), BACKGROUND_UPDATE_ERROR.LIZ, new ALambdaS562S0200000_37((DitoFragment) aObserverS267S0100000_37.l0, (DitoFragment) obj, (List<BaseDitoModel<?>>) 69));
    }

    public static final void onChanged$36(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1911500zjV it = (C1911500zjV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoFragment) aObserverS267S0100000_37.l0).BW(it, 6L, new DitoFragment$initDataCenter$10$1((DitoFragment) aObserverS267S0100000_37.l0));
    }

    public static final void onChanged$38(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1911500zjV it = (C1911500zjV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoFragment) aObserverS267S0100000_37.l0).BW(it, 6L, new DitoFragment$initDataCenter$11$1((DitoFragment) aObserverS267S0100000_37.l0));
    }

    public static final void onChanged$5(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        boolean zOptBoolean = ((JSONObject) obj).optBoolean("isNew", false);
        PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).d;
        if (poiChainDurationMonitor != null) {
            C1906330zbA.LJI(poiChainDurationMonitor, SystemClock.elapsedRealtime(), zOptBoolean, -1, -1L, -1L, null);
        }
    }

    public static final void onChanged$55(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        ((Boolean) obj).booleanValue();
        C1909980zh3 c1909980zh3 = (C1909980zh3) aObserverS267S0100000_37.l0;
        c1909980zh3.LIZ.g.LJJJ().setValue(new ALambdaS921S0100000_37(c1909980zh3, 249));
    }

    public static final void onChanged$57(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoViewModel ditoViewModel;
        InterfaceC1908640zet interfaceC1908640zet;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() == 2 && (interfaceC1908640zet = (ditoViewModel = (DitoViewModel) aObserverS267S0100000_37.l0).x) != null) {
            interfaceC1908640zet.LIZ(ditoViewModel);
        }
    }

    public static final void onChanged$58(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        C1910330zhc c1910330zhc;
        BaseDitoModel baseDitoModel = (BaseDitoModel) obj;
        DitoViewModel ditoViewModel = (DitoViewModel) aObserverS267S0100000_37.l0;
        if (baseDitoModel != null && (c1910330zhc = baseDitoModel.LIZIZ) != null) {
            str = c1910330zhc.LIZIZ;
        } else {
            str = null;
        }
        C1912220zkf.LJIILIIL(ditoViewModel, str);
    }

    public static final void onChanged$7(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((JatoHardwareBoostPlugin) aObserverS267S0100000_37.l0).getClass();
        HostServiceUtilsKt.LJJIII().LJI();
    }

    public static final void onChanged$77(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).LJIIIIZZ("component_bind_data", it);
    }

    public static final void onChanged$78(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1913720zn5.LIZ(it.LIZ)) {
            ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).LJIIIIZZ("component_show", it);
        }
    }

    public static final void onChanged$79(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1913720zn5.LIZ(it.LIZ)) {
            ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).LJIIIIZZ("component_complete_show", it);
        }
    }

    public static final void onChanged$80(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1913720zn5.LIZ(it.LIZ)) {
            ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).LJIIIIZZ("component_complete_show", it);
        }
    }

    public static final void onChanged$82(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "API_REQUEST_START")) {
            ((DitoExceptionPlugin) aObserverS267S0100000_37.l0).d = true;
        }
    }

    public static final void onChanged$96(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        ((DitoViewPagerView) aObserverS267S0100000_37.l0).getViewPager().setCurrentItem(JSONObjectProtectorUtils.getInt((JSONObject) obj, "position"));
    }

    public static final void onChanged$102(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        TempoView tempo2View;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiTempo2View poiTempo2View = (PoiTempo2View) aObserverS267S0100000_37.l0;
        if (poiTempo2View.U && (tempo2View = poiTempo2View.getTempo2View()) != null) {
            tempo2View.LJIJI(new C639130OvM(C02A7.LJ(it), "poiHeadShowPics", false, false));
        }
    }

    public static final void onChanged$105(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Window window;
        Intrinsics.checkNotNullParameter(it, "it");
        GoodsDetailNoActionPlugin goodsDetailNoActionPlugin = (GoodsDetailNoActionPlugin) aObserverS267S0100000_37.l0;
        DitoFragment ditoFragmentLJFF = goodsDetailNoActionPlugin.LJFF();
        if (ditoFragmentLJFF != null && (window = ditoFragmentLJFF.getWindow()) != null) {
            final String[] strArr = {"body", "header", "footer"};
            final ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(goodsDetailNoActionPlugin, window, 41);
            final ArrayList arrayList = new ArrayList();
            goodsDetailNoActionPlugin.LJI().g.LJJIZ().setValue(new Function1<Map<String, ? extends View>, Unit>() { // from class: com.bytedance.locallife.pdp.mob.GoodsDetailNoActionPlugin$getContainerList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends View> map) {
                    Map<String, ? extends View> it2 = map;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    for (String str : strArr) {
                        View view = it2.get(str);
                        if (view != null) {
                            arrayList.add(view);
                        }
                    }
                    aLambdaS510S0200000_37.invoke(arrayList);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void onChanged$106(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1907120zcR c1907120zcR = ((GoodsDetailNoActionPlugin) aObserverS267S0100000_37.l0).g;
        if (c1907120zcR != null) {
            c1907120zcR.LIZ.setCallback(c1907120zcR.LJFF);
        }
        C1907120zcR c1907120zcR2 = ((GoodsDetailNoActionPlugin) aObserverS267S0100000_37.l0).g;
        if (c1907120zcR2 != null) {
            c1907120zcR2.LIZJ.LJI();
        }
    }

    public static final void onChanged$107(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1907120zcR c1907120zcR;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            HashMap<String, String> mapInvoke = ((GoodsDetailNoActionPlugin) aObserverS267S0100000_37.l0).d.invoke();
            if (mapInvoke != null && (c1907120zcR = ((GoodsDetailNoActionPlugin) aObserverS267S0100000_37.l0).g) != null) {
                C1907090zcO c1907090zcO = c1907120zcR.LIZJ;
                c1907090zcO.getClass();
                c1907090zcO.LJ.putAll(mapInvoke);
            }
            C1907120zcR c1907120zcR2 = ((GoodsDetailNoActionPlugin) aObserverS267S0100000_37.l0).g;
            if (c1907120zcR2 != null) {
                c1907120zcR2.LIZJ.LJI();
            }
        }
    }

    public static final void onChanged$119(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DialogWithWindowVisibility dialog;
        boolean zOptBoolean = ((JSONObject) obj).optBoolean("status_bar_font_dark");
        FragmentActivity activity = ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).getActivity();
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif = ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).M;
        if (dialogInterfaceOnCancelListenerC1334380kif != null) {
            dialog = dialogInterfaceOnCancelListenerC1334380kif.getDialog();
        } else {
            dialog = null;
        }
        if (activity != null && dialog != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity, dialog);
            immersionBarWith.statusBarDarkFont(zOptBoolean);
            immersionBarWith.init();
        }
    }

    public static final void onChanged$124(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        IPoiLynxKitDelegate delegate;
        int iIntValue = ((Number) obj).intValue();
        PoiSimpleLynxView poiSimpleLynxView = ((PoiQuickPageNavigationBar) aObserverS267S0100000_37.l0).F;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJII(iIntValue);
        }
        PoiQuickPageNavigationBar poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) aObserverS267S0100000_37.l0;
        if (!poiQuickPageNavigationBar.f8044O && iIntValue == 6) {
            PoiSimpleLynxView poiSimpleLynxView2 = poiQuickPageNavigationBar.F;
            if (poiSimpleLynxView2 != null && (delegate = poiSimpleLynxView2.getDelegate()) != null) {
                delegate.sendEvent("modalview_did_enter_fullscreen", new JSONObject());
            }
            ((PoiQuickPageNavigationBar) aObserverS267S0100000_37.l0).f8044O = true;
        }
    }

    public static final void onChanged$125(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) aObserverS267S0100000_37.l0;
        try {
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "peek_height");
            if (poiQuickPageNavigationBar.Q != i) {
                poiQuickPageNavigationBar.Q = i;
                Function1<? super Integer, Unit> function1 = poiQuickPageNavigationBar.R;
                if (function1 != null) {
                    poiQuickPageNavigationBar.getDataCenter().LJJJI().observe(poiQuickPageNavigationBar, new C1882490yyi(function1));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.PoiQuickPageNavigationBar$observePageInteract$4", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onChanged$126(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws JSONException {
        Object obj2 = ((JSONObject) obj).get("card_key");
        if (obj2 == null) {
            obj2 = "";
        }
        if (!Intrinsics.areEqual(obj2, ((C1908290zeK) aObserverS267S0100000_37.l0).LJJIJIIJI())) {
            ((C1908290zeK) aObserverS267S0100000_37.l0).setVisibility(8);
        }
    }

    public static final void onChanged$128(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        PoiQuickPageBackgroundView poiQuickPageBackgroundView = (PoiQuickPageBackgroundView) aObserverS267S0100000_37.l0;
        try {
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "peek_height");
            if (poiQuickPageBackgroundView.V != i) {
                poiQuickPageBackgroundView.V = i;
                Function1<? super Integer, Unit> function1 = poiQuickPageBackgroundView.W;
                if (function1 != null) {
                    poiQuickPageBackgroundView.getDataCenter().LJJJI().observe(poiQuickPageBackgroundView, new C1882480yyh(function1));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.PoiQuickPageBackgroundView$registerConfigurationChange$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onChanged$129(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZLLL.LJFF, "same_user_rate")) {
            String str = it.LIZ;
            if (Intrinsics.areEqual(str, "REQUEST_ERROR") || Intrinsics.areEqual(str, "API_REQUEST_ERROR")) {
                final PoiBusinessUgcSameUserRequestErrorHandlerPlugin poiBusinessUgcSameUserRequestErrorHandlerPlugin = (PoiBusinessUgcSameUserRequestErrorHandlerPlugin) aObserverS267S0100000_37.l0;
                C952350amU.LIZLLL(new Runnable() { // from class: X.165F
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context = poiBusinessUgcSameUserRequestErrorHandlerPlugin.LJI().a.getContext();
                        if (context != null) {
                            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getText(R.string.__res_0x7f1169ab), null, null, 0, false, null, false, 252, null);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public static final void onChanged$13(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        if (((Boolean) obj).booleanValue()) {
            ((AbsDitoBaseLynxView) aObserverS267S0100000_37.l0).LJJLIIIIJ();
            return;
        }
        AbsDitoBaseLynxView absDitoBaseLynxView = (AbsDitoBaseLynxView) aObserverS267S0100000_37.l0;
        absDitoBaseLynxView.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppEnterForeground ");
        ?? model = absDitoBaseLynxView.getModel();
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        absDitoBaseLynxView.LJJLIIIJLJLI(false, true);
    }

    public static final void onChanged$134(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "DATA_REFRESH")) {
            ((PoiDetailBizContainerPlugin) aObserverS267S0100000_37.l0).LJJIII(it);
        } else if (Intrinsics.areEqual(it.LIZ, "DATA_UPDATE")) {
            ((PoiDetailBizContainerPlugin) aObserverS267S0100000_37.l0).LJJIIJ(it);
        } else {
            if (!Intrinsics.areEqual(it.LIZ, "REQUEST_COMPLETE")) {
                return;
            }
            ((PoiDetailBizContainerPlugin) aObserverS267S0100000_37.l0).LJJ(it);
        }
    }

    public static final void onChanged$14(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        List<DitoActionModel> actions;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null) {
            DitoViewModel ditoViewModelLJI = ((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI();
            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
            if (ditoNode != null) {
                actions = ditoNode.getActions("component_data_show");
            } else {
                actions = null;
            }
            DitoViewModel.LIZIZ(ditoViewModelLJI, actions, null, baseDitoModel.LIZIZ.LIZIZ, null, new ALambdaS921S0100000_37((DitoEventPlugin) aObserverS267S0100000_37.l0, 242), 10);
        }
    }

    public static final void onChanged$144(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW;
        C1913900znN c1913900znNLJIJJ = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJIJJ();
        if (c1913900znNLJIJJ != null && c1913900znNLJIJJ.LIZ()) {
            return;
        }
        ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJI().A.put("quitMobStatus", "click_blank");
        PoiDetailBizContainerFragment poiDetailBizContainerFragmentLJJIIJZLJL = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL();
        if (poiDetailBizContainerFragmentLJJIIJZLJL == null || (abstractInteractBehaviorGW = poiDetailBizContainerFragmentLJJIIJZLJL.gW()) == null) {
            return;
        }
        abstractInteractBehaviorGW.setState(5);
    }

    public static final void onChanged$145(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        FragmentActivity activity;
        int iHashCode;
        if (((Number) obj).intValue() == 5) {
            C16BM c16bmLIZIZ = HostServiceUtilsKt.LIZIZ();
            PoiDetailBizContainerFragment poiDetailBizContainerFragmentLJJIIJZLJL = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL();
            if (poiDetailBizContainerFragmentLJJIIJZLJL != null) {
                activity = poiDetailBizContainerFragmentLJJIIJZLJL.getActivity();
            } else {
                activity = null;
            }
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            c16bmLIZIZ.LJ(iHashCode, false);
        }
    }

    public static final void onChanged$147(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Integer value = ((PoiBusinessStatisticsPlugin) aObserverS267S0100000_37.l0).LJ().LJJJIL().getValue();
        if (value == null) {
            value = Integer.valueOf(C1918330zuW.LIZ());
        }
        if (iIntValue <= value.intValue()) {
            ((PoiBusinessStatisticsPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL("full");
        }
    }

    public static final void onChanged$151(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Integer value = ((PoiLynxLifecycleEventPlugin) aObserverS267S0100000_37.l0).LJ().LJJJIL().getValue();
        if (value == null) {
            value = Integer.valueOf(C1918330zuW.LIZ());
        }
        if (iIntValue <= value.intValue()) {
            ((PoiLynxLifecycleEventPlugin) aObserverS267S0100000_37.l0).LJJIIZ("full_page");
        }
    }

    public static final void onChanged$152(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908100ze1 c1908100ze1 = (C1908100ze1) obj;
        if (c1908100ze1 != null && c1908100ze1.LIZJ) {
            return;
        }
        ((LinkedHashMap) ((PoiLynxTabDitoPlugin) aObserverS267S0100000_37.l0).d).clear();
        ((LinkedHashMap) ((PoiLynxTabDitoPlugin) aObserverS267S0100000_37.l0).e).clear();
    }

    public static final void onChanged$155(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "REQUEST_COMPLETE")) {
            ((PoiMonitorChunkMonitorPlugin) aObserverS267S0100000_37.l0).LJI().g.LJJIJIIJI().removeObserver(((PoiMonitorChunkMonitorPlugin) aObserverS267S0100000_37.l0).f8060m);
        }
    }

    public static final void onChanged$158(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "API_REQUEST_ERROR") || Intrinsics.areEqual(it.LIZ, "API_REQUEST_SUCCESS")) {
            PoiMonitorQuitMobPlugin poiMonitorQuitMobPlugin = (PoiMonitorQuitMobPlugin) aObserverS267S0100000_37.l0;
            String result = it.LIZ;
            poiMonitorQuitMobPlugin.getClass();
            Intrinsics.checkNotNullParameter(result, "result");
            if (poiMonitorQuitMobPlugin.g) {
                poiMonitorQuitMobPlugin.e = true;
                poiMonitorQuitMobPlugin.f = result;
                poiMonitorQuitMobPlugin.g = false;
            }
        }
    }

    public static final void onChanged$160(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoPageInfo ditoPageInfo;
        Map<String, Object> data;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiChainDurationMonitor poiChainDurationMonitor = ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).d;
        if (poiChainDurationMonitor != null && (ditoPageInfo = (DitoPageInfo) C1908940zfN.LIZ(it, DitoPageInfo.class)) != null && (data = ditoPageInfo.getData()) != null && Intrinsics.areEqual(data.get("end_chunk_for_FMP"), Boolean.TRUE)) {
            C1906330zbA.LJ(poiChainDurationMonitor);
        }
    }

    public static final void onChanged$165(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        C1906550zbW c1906550zbW = ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).s.LIZ().get(jSONObject.optString("node_tag"));
        if (c1906550zbW != null) {
            Map<String, Object> mapLIZIZ = c1906550zbW.LIZIZ();
            if (mapLIZIZ != null) {
                mapLIZIZ.putAll(C02A7.LJ(jSONObject));
            } else {
                mapLIZIZ = C02A7.LJ(jSONObject);
            }
            c1906550zbW.LJFF(mapLIZIZ);
        }
    }

    public static final void onChanged$166(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        String nodeTag = jSONObject.optString("node_tag");
        String strOptString = jSONObject.optString("node_url");
        String strOptString2 = jSONObject.optString("node_subtype");
        PoiPerfFmpPlugin poiPerfFmpPlugin = (PoiPerfFmpPlugin) aObserverS267S0100000_37.l0;
        Intrinsics.checkNotNullExpressionValue(nodeTag, "nodeTag");
        poiPerfFmpPlugin.LJJIIJ(nodeTag, strOptString, strOptString2);
    }

    public static final void onChanged$167(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1910330zhc c1910330zhc;
        String str;
        String str2;
        DitoNode ditoNode;
        Map<String, String> template;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null && (str = (c1910330zhc = baseDitoModel.LIZIZ).LIZIZ) != null) {
            DitoNode ditoNode2 = c1910330zhc.LIZ;
            String subType = null;
            if (ditoNode2 != null && (template = ditoNode2.getTemplate()) != null) {
                str2 = template.get("url");
            } else {
                str2 = null;
            }
            BaseDitoModel<?> baseDitoModel2 = it.LIZIZ;
            if (baseDitoModel2 != null && (ditoNode = baseDitoModel2.LIZIZ.LIZ) != null) {
                subType = ditoNode.getSubType();
            }
            ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).LJJIIJ(str, str2, subType);
        }
    }

    public static final void onChanged$20(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        InterfaceC1908160ze7 interfaceC1908160ze7;
        JSONObject jSONObject = (JSONObject) obj;
        String key = jSONObject.optString("key");
        String value = jSONObject.optString("value");
        if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value) && (interfaceC1908160ze7 = ((DitoFpsPlugin) aObserverS267S0100000_37.l0).d) != null) {
            Intrinsics.checkNotNullExpressionValue(key, "key");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            interfaceC1908160ze7.LIZ(value, key);
        }
    }

    public static final void onChanged$37(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoStickLayout ditoStickLayoutDW;
        C1911200zj1 it = (C1911200zj1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZ;
        if (str != null && (ditoStickLayoutDW = ((DitoFragment) aObserverS267S0100000_37.l0).dW()) != null && ditoStickLayoutDW.a.containsKey(str)) {
            it.LIZIZ.invoke();
        }
    }

    public static final void onChanged$50(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String string;
        C1908380zeT it = (C1908380zeT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Bundle arguments = ((DitoFragment) aObserverS267S0100000_37.l0).getArguments();
        if (arguments != null) {
            string = arguments.getString("ditom_extra_biz_params");
        } else {
            string = null;
        }
        Map<? extends String, ? extends Object> linkedHashMap = (Map) GsonProtectorUtils.fromJson(((DitoFragment) aObserverS267S0100000_37.l0).eW().f7976m, string, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sx
        }.getType());
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        it.LIZIZ.putAll(linkedHashMap);
    }

    public static final void onChanged$51(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909660zgX it = (C1909660zgX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            ((DitoFragment) aObserverS267S0100000_37.l0).CV(it);
        } else {
            ((DitoFragment) aObserverS267S0100000_37.l0).EV(it);
        }
        RoundLinearLayout roundLinearLayoutYV = ((DitoFragment) aObserverS267S0100000_37.l0).YV();
        final DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
        TimonTransmit.android_view_View_post(roundLinearLayoutYV, new Runnable() { // from class: X.0ziv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DitoFragment ditoFragment2 = ditoFragment;
                ditoFragment2.I = ditoFragment2.YV().getHeight();
                ditoFragment.HW();
            }
        });
    }

    public static final void onChanged$54(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        if (((Number) obj).intValue() == 0) {
            Pair<String, Integer> value = ((C1909980zh3) aObserverS267S0100000_37.l0).LIZ.g.LJZI().getValue();
            if (value != null && value.getSecond().intValue() == 0) {
                return;
            }
            C1909980zh3 c1909980zh3 = (C1909980zh3) aObserverS267S0100000_37.l0;
            c1909980zh3.LIZ.g.LJJJ().setValue(new ALambdaS921S0100000_37(c1909980zh3, 249));
        }
    }

    public static final void onChanged$6(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
        AbsDitoFmpPlugin absDitoFmpPlugin = (AbsDitoFmpPlugin) aObserverS267S0100000_37.l0;
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            PoiChainDurationMonitor poiChainDurationMonitor = absDitoFmpPlugin.d;
            if (poiChainDurationMonitor != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                C1906330zbA.LJIIJJI(poiChainDurationMonitor, key, jSONObject.optString(key, ""));
            }
        }
    }

    public static final void onChanged$65(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).c.LJIIJJI(Long.valueOf(System.currentTimeMillis()));
        } else {
            ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).c.LJIIIZ(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public static final void onChanged$70(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String subType;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) ((AbsComponentLifecyclePlugin) aObserverS267S0100000_37.l0);
        ditoComponentPerformancePlugin.getClass();
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null) {
            String strLJFF = C1915800zqR.LJFF(baseDitoModel);
            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
            if (ditoNode != null) {
                subType = ditoNode.getSubType();
            } else {
                subType = null;
            }
            ditoComponentPerformancePlugin.LJII(strLJFF, subType, new ALambdaS921S0100000_37(ditoComponentPerformancePlugin, 250));
        }
    }

    public static final void onChanged$71(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String subType;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) ((AbsComponentLifecyclePlugin) aObserverS267S0100000_37.l0);
        ditoComponentPerformancePlugin.getClass();
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null) {
            String strLJFF = C1915800zqR.LJFF(baseDitoModel);
            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
            if (ditoNode != null) {
                subType = ditoNode.getSubType();
            } else {
                subType = null;
            }
            ditoComponentPerformancePlugin.LJII(strLJFF, subType, AFLambdaS395S0000000_37.get$arr$(30));
        }
    }

    public static final void onChanged$72(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String subType;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) ((AbsComponentLifecyclePlugin) aObserverS267S0100000_37.l0);
        ditoComponentPerformancePlugin.getClass();
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null) {
            String strLJFF = C1915800zqR.LJFF(baseDitoModel);
            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
            if (ditoNode != null) {
                subType = ditoNode.getSubType();
            } else {
                subType = null;
            }
            ditoComponentPerformancePlugin.LJII(strLJFF, subType, new ALambdaS510S0200000_37(ditoComponentPerformancePlugin, it, 37));
        }
    }

    public static final void onChanged$8(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((JatoHardwareBoostPlugin) aObserverS267S0100000_37.l0).getClass();
        if (Intrinsics.areEqual(it.LIZ, "DATA_REFRESH")) {
            HostServiceUtilsKt.LJJIII().LIZJ(2000L);
        }
    }

    public static final void onChanged$81(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).LJIIIIZZ("component_pause", it);
        DitoComponentStaticsPlugin ditoComponentStaticsPlugin = (DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0;
        BaseDitoView<?> baseDitoView = it.LIZ;
        View.OnLayoutChangeListener onLayoutChangeListenerRemove = ditoComponentStaticsPlugin.g.remove(baseDitoView);
        if (onLayoutChangeListenerRemove != null) {
            baseDitoView.removeOnLayoutChangeListener(onLayoutChangeListenerRemove);
        }
    }

    public static final void onChanged$85(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((DitoPresetSizePlugin) aObserverS267S0100000_37.l0).d.size() > 0) {
            ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
            final DitoPresetSizePlugin ditoPresetSizePlugin = (DitoPresetSizePlugin) aObserverS267S0100000_37.l0;
            defaultExecutor.submit(new Runnable() { // from class: X.0zi1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String pageId;
                    try {
                        DitoPageInfo ditoPageInfoLIZ = C1912220zkf.LIZ(ditoPresetSizePlugin.LJI());
                        if (ditoPageInfoLIZ != null) {
                            pageId = ditoPageInfoLIZ.getPageId();
                        } else {
                            pageId = null;
                        }
                        if (C1912220zkf.LJIIIZ(pageId) && ditoPresetSizePlugin.d.size() > 0) {
                            Dito dito = Dito.LIZ;
                            InterfaceC1910710ziE interfaceC1910710ziELJ = C1912680zlP.LJ();
                            if (interfaceC1910710ziELJ != null) {
                                Intrinsics.checkNotNull(pageId);
                                String json = ditoPresetSizePlugin.LJI().f7976m.toJson(ditoPresetSizePlugin.d.snapshot());
                                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("save cache ");
                                sb.append(json);
                                c1916390zrO.i("DitoPresetSizePlugin", StringBuilderCache.release(sb));
                                Intrinsics.checkNotNullExpressionValue(json, "viewModel.ditoGson.toJso…                        }");
                                ((C1913770znA) interfaceC1910710ziELJ).LIZLLL(pageId, json);
                            }
                            ditoPresetSizePlugin.d.evictAll();
                            return;
                        }
                        C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("not save cache, cause invalid pageId(");
                        sb2.append(pageId);
                        sb2.append("), or empty cache(");
                        sb2.append(ditoPresetSizePlugin.d.size());
                        sb2.append(')');
                        c1916390zrO2.e("DitoPresetSizePlugin", StringBuilderCache.release(sb2));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.dit.plu.DitoPresetSizePlugin$register$3$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("save cache error ");
                        sb3.append(th);
                        c1916390zrO3.e("DitoPresetSizePlugin", StringBuilderCache.release(sb3));
                    }
                }
            });
        }
    }

    public static final void onChanged$9(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1910330zhc c1910330zhc;
        String str;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null && (c1910330zhc = baseDitoModel.LIZIZ) != null && (str = c1910330zhc.LIZIZ) != null) {
            ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).l.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    public static final void onChanged$94(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "API_REQUEST_START")) {
            C1908030zdu c1908030zdu = (C1908030zdu) aObserverS267S0100000_37.l0;
            boolean z = C1910470zhq.LIZ;
            c1908030zdu.LJJJJIZL(C1910470zhq.LJI(c1908030zdu.getDitoViewModel()), true);
        }
    }

    public static final void onChanged$99(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TempoView tempo2View = ((PoiTempo2View) aObserverS267S0100000_37.l0).getTempo2View();
        if (tempo2View != null) {
            tempo2View.LJIJI(new C639130OvM(C02A7.LJ(it), "poi_page_fmp_finish", false, false));
        }
    }

    public static final void onChanged$10(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        BaseDitoModel<?> baseDitoModel;
        C1910330zhc c1910330zhc;
        String str;
        PoiChainDurationMonitor poiChainDurationMonitor;
        long jElapsedRealtime;
        String subType;
        DitoNode ditoNode;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).LJJIII(it) && (baseDitoModel = it.LIZIZ) != null && (c1910330zhc = baseDitoModel.LIZIZ) != null && (str = c1910330zhc.LIZIZ) != null && (poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).d) != null) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            Long l = (Long) ((LinkedHashMap) ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).l).get(str);
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            long j = jElapsedRealtime2 - jElapsedRealtime;
            BaseDitoModel<?> baseDitoModel2 = it.LIZIZ;
            if (baseDitoModel2 != null && (ditoNode = baseDitoModel2.LIZIZ.LIZ) != null) {
                subType = ditoNode.getSubType();
            } else {
                subType = null;
            }
            C1906330zbA.LIZLLL(poiChainDurationMonitor, str, "0", j, ProfileManager.VERSION, "", -1L, subType, new HashMap());
        }
    }

    public static final void onChanged$101(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        TempoView tempo2View;
        int iIntValue = ((Number) obj).intValue();
        PoiTempo2View poiTempo2View = (PoiTempo2View) aObserverS267S0100000_37.l0;
        poiTempo2View.H0 = iIntValue;
        if (iIntValue == 4 || iIntValue == 6) {
            poiTempo2View.L0 = iIntValue;
        }
        if (poiTempo2View.T && poiTempo2View.LJJJJZI("poi_page_scroll_state") > 0 && (tempo2View = ((PoiTempo2View) aObserverS267S0100000_37.l0).getTempo2View()) != null) {
            tempo2View.LJIJI(new C639130OvM(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", Integer.valueOf(iIntValue))), "poi_page_scroll_state", false, false));
        }
    }

    public static final void onChanged$108(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1907120zcR c1907120zcR;
        JSONObject jSONObject = (JSONObject) obj;
        int iOptInt = jSONObject.optInt("top", -1);
        int iOptInt2 = jSONObject.optInt("bottom", -1);
        int iOptInt3 = jSONObject.optInt("left", -1);
        int iOptInt4 = jSONObject.optInt("right", -1);
        if (iOptInt != -1 && iOptInt2 != -1 && iOptInt3 != -1 && iOptInt4 != -1 && (c1907120zcR = ((GoodsDetailNoActionPlugin) aObserverS267S0100000_37.l0).g) != null) {
            List<Rect> rects = CollectionsKt__CollectionsJVMKt.listOf(new Rect(iOptInt3, iOptInt, iOptInt4, iOptInt2));
            Intrinsics.checkNotNullParameter(rects, "rects");
            C1907090zcO c1907090zcO = c1907120zcR.LIZJ;
            c1907090zcO.getClass();
            c1907090zcO.LIZIZ = rects;
        }
    }

    public static final void onChanged$111(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoPageInfo pageInfo;
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "API_REQUEST_START")) {
            TraceEvent.instant("GoodsDetail", "productDetailRequestStart");
            PoiChainDurationMonitor poiChainDurationMonitor = ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).d;
            if (poiChainDurationMonitor != null) {
                C1903330zWK c1903330zWK = C1903330zWK.LIZ;
                DitoPage ditoPage = it.LIZIZ;
                if (ditoPage != null) {
                    pageInfo = ditoPage.getPageInfo();
                } else {
                    pageInfo = null;
                }
                synchronized (c1903330zWK) {
                    String str = poiChainDurationMonitor.LIZ;
                    Map<String, C1014760cP9> map = C1903330zWK.LIZLLL;
                    if (map.containsKey(str)) {
                        C1903330zWK.LIZ(str, poiChainDurationMonitor, (C1014760cP9) ((LinkedHashMap) map).get(str), null, pageInfo);
                    } else {
                        C1903330zWK.LIZJ.put(str, poiChainDurationMonitor);
                    }
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(it.LIZ, "REQUEST_SUCCESS")) {
            TraceEvent.instant("GoodsDetail", "productDetailRequestEnd");
        }
    }

    public static final void onChanged$116(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        boolean zOptBoolean = jSONObject.optBoolean("cache_and_hook_life_cycle", false);
        String strOptString = jSONObject.optString("cache_page_scene", "");
        String strOptString2 = jSONObject.optString("cache_page_secondary_source", "");
        PoiChainDurationMonitor poiChainDurationMonitor = ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).d;
        if (poiChainDurationMonitor != null) {
            poiChainDurationMonitor.LJII("cache_page_scene", strOptString);
            poiChainDurationMonitor.LJII("cache_page_secondary_source", strOptString2);
        }
        if (!zOptBoolean) {
            GoodsFmpPlugin goodsFmpPlugin = (GoodsFmpPlugin) aObserverS267S0100000_37.l0;
            goodsFmpPlugin.q = true;
            PoiChainDurationMonitor poiChainDurationMonitor2 = goodsFmpPlugin.d;
            if (poiChainDurationMonitor2 != null) {
                poiChainDurationMonitor2.LJII("has_render_by_cache", ProfileManager.VERSION);
                DitoPageInfo ditoPageInfo = goodsFmpPlugin.LJI().f;
                C1906330zbA.LJIIJ(poiChainDurationMonitor2);
                C1906330zbA.LJIIIIZZ(poiChainDurationMonitor2, "", "", "", "", MapsKt__MapsKt.hashMapOf(TuplesKt.to("server_task_duration", "0"), TuplesKt.to("network_duration", "0")), ditoPageInfo);
                C1906330zbA.LJIIIZ(poiChainDurationMonitor2, "0", "");
                C1906330zbA.LJ(poiChainDurationMonitor2);
            }
        }
    }

    public static final void onChanged$117(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZ;
        DitoPageInfo pageInfo = null;
        if (Intrinsics.areEqual(str, "DATA_REFRESH")) {
            PoiDetailBizContainerFragment poiDetailBizContainerFragment = (PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0;
            DitoPage ditoPage = it.LIZIZ;
            if (ditoPage != null) {
                pageInfo = ditoPage.getPageInfo();
            }
            poiDetailBizContainerFragment.getClass();
            if (!PoiDetailBizContainerFragment.RW(pageInfo)) {
                C1906130zaq.LIZ(((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).eW(), it);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "API_REQUEST_SUCCESS") || !it.LJFF) {
            return;
        }
        PoiDetailBizContainerFragment poiDetailBizContainerFragment2 = (PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0;
        DitoPage ditoPage2 = it.LIZIZ;
        if (ditoPage2 != null) {
            pageInfo = ditoPage2.getPageInfo();
        }
        poiDetailBizContainerFragment2.getClass();
        if (!PoiDetailBizContainerFragment.RW(pageInfo)) {
            return;
        }
        C1906130zaq.LIZ(((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).eW(), it);
    }

    public static final void onChanged$118(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() == 1) {
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2 = ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).gW();
            if (abstractInteractBehaviorGW2 != null) {
                abstractInteractBehaviorGW2.d = 1;
                return;
            }
            return;
        }
        if ((((Number) it.getFirst()).intValue() != 2 && ((Number) it.getFirst()).intValue() != 3) || (abstractInteractBehaviorGW = ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).gW()) == null) {
            return;
        }
        abstractInteractBehaviorGW.d = 3;
    }

    public static final void onChanged$123(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        boolean z;
        C1907990zdq scrollMessage = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(scrollMessage, "scrollMessage");
        int i = scrollMessage.LJ;
        PoiSimpleLynxView poiSimpleLynxView = ((PoiQuickPageNavigationBar) aObserverS267S0100000_37.l0).F;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJI(scrollMessage);
        }
        InterfaceC1918360zuZ interfaceC1918360zuZ = ((PoiQuickPageNavigationBar) aObserverS267S0100000_37.l0).v;
        if (interfaceC1918360zuZ != null) {
            interfaceC1918360zuZ.LIZJ(scrollMessage);
        }
        PoiQuickPageNavigationBar poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) aObserverS267S0100000_37.l0;
        if (poiQuickPageNavigationBar.f8043J == 3) {
            if (i <= 0) {
                z = true;
                i = -i;
            } else {
                z = false;
            }
            int iLJFF = C1918330zuW.LJFF(poiQuickPageNavigationBar.getContext());
            if (z) {
                if (i <= iLJFF) {
                    poiQuickPageNavigationBar.P = iLJFF - i;
                } else {
                    poiQuickPageNavigationBar.P = 0;
                }
            } else {
                poiQuickPageNavigationBar.P += i;
            }
            if (poiQuickPageNavigationBar.P < 0) {
                poiQuickPageNavigationBar.P = 0;
            }
            float f = poiQuickPageNavigationBar.P / iLJFF;
            if (f < 0.01d) {
                f = 0.0f;
            }
            C1911920zkB.LIZ(poiQuickPageNavigationBar, f);
        }
    }

    public static final void onChanged$127(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        C1907990zdq scrollMessage = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(scrollMessage, "scrollMessage");
        PoiInDoorBottomBar poiInDoorBottomBar = (PoiInDoorBottomBar) aObserverS267S0100000_37.l0;
        if (scrollMessage.LIZIZ > 0) {
            if (poiInDoorBottomBar.k) {
                poiInDoorBottomBar.k = false;
                QmiHandler.removeCallbacks2(poiInDoorBottomBar.l, poiInDoorBottomBar.f8046m);
                poiInDoorBottomBar.l.postDelayed(poiInDoorBottomBar.f8046m, 300L);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = poiInDoorBottomBar.animate();
                if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(poiInDoorBottomBar.getHeight())) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null) {
                    duration.start();
                    return;
                }
                return;
            }
            return;
        }
        poiInDoorBottomBar.LIZ();
    }

    public static final void onChanged$139(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoFragment ditoFragmentLJFF;
        FrameLayout frameLayout;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 1 && iIntValue != 2 && iIntValue != 3) {
            if (iIntValue != 6 && iIntValue != 7) {
                PoiBusinessHomedLiveFloatPlugin poiBusinessHomedLiveFloatPlugin = (PoiBusinessHomedLiveFloatPlugin) aObserverS267S0100000_37.l0;
                poiBusinessHomedLiveFloatPlugin.f = false;
                poiBusinessHomedLiveFloatPlugin.k = true;
                if (poiBusinessHomedLiveFloatPlugin.g && (ditoFragmentLJFF = poiBusinessHomedLiveFloatPlugin.LJFF()) != null && (frameLayout = poiBusinessHomedLiveFloatPlugin.d) != null) {
                    HostServiceUtilsKt.LJJLIIIJILLIZJL().LJIIL(frameLayout, ditoFragmentLJFF);
                    poiBusinessHomedLiveFloatPlugin.g = false;
                    return;
                }
                return;
            }
            PoiBusinessHomedLiveFloatPlugin poiBusinessHomedLiveFloatPlugin2 = (PoiBusinessHomedLiveFloatPlugin) aObserverS267S0100000_37.l0;
            poiBusinessHomedLiveFloatPlugin2.f = true;
            poiBusinessHomedLiveFloatPlugin2.k = false;
            poiBusinessHomedLiveFloatPlugin2.LJJIIZ();
        }
    }

    public static final void onChanged$141(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1907120zcR c1907120zcR;
        JSONObject jSONObject = (JSONObject) obj;
        int iOptInt = jSONObject.optInt("top", -1);
        int iOptInt2 = jSONObject.optInt("bottom", -1);
        int iOptInt3 = jSONObject.optInt("left", -1);
        int iOptInt4 = jSONObject.optInt("right", -1);
        if (iOptInt != -1 && iOptInt2 != -1 && iOptInt3 != -1 && iOptInt4 != -1 && (c1907120zcR = ((PoiBusinessNoActionPlugin) aObserverS267S0100000_37.l0).d) != null) {
            List<Rect> rects = CollectionsKt__CollectionsJVMKt.listOf(new Rect(iOptInt3, iOptInt, iOptInt4, iOptInt2));
            Intrinsics.checkNotNullParameter(rects, "rects");
            C1907090zcO c1907090zcO = c1907120zcR.LIZJ;
            c1907090zcO.getClass();
            c1907090zcO.LIZIZ = rects;
        }
    }

    public static final void onChanged$143(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        InterfaceC1914730zoi interfaceC1914730zoi;
        InterfaceC1914730zoi interfaceC1914730zoi2;
        JSONObject jSONObject = (JSONObject) obj;
        C1913900znN c1913900znNLJIJJ = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJIJJ();
        if (c1913900znNLJIJJ != null && c1913900znNLJIJJ.LIZ()) {
            return;
        }
        ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).f = JSONObjectProtectorUtils.getBoolean(jSONObject, "focus");
        PoiBusinessQuickPageFeedPlugin poiBusinessQuickPageFeedPlugin = (PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0;
        boolean z = poiBusinessQuickPageFeedPlugin.d;
        PoiDetailNewPageManager.LIZJ = !z;
        if (!poiBusinessQuickPageFeedPlugin.f || !z || poiBusinessQuickPageFeedPlugin.e) {
            return;
        }
        if (HostServiceUtilsKt.LJIJJ().LIZ("poi_enable_force_play_feed_video", 0) == 1) {
            C1913900znN c1913900znNLJIJJ2 = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJIJJ();
            if (c1913900znNLJIJJ2 == null || (interfaceC1914730zoi2 = c1913900znNLJIJJ2.LJFF) == null) {
                return;
            }
            interfaceC1914730zoi2.LIZLLL();
            return;
        }
        C1913900znN c1913900znNLJIJJ3 = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJIJJ();
        if (c1913900znNLJIJJ3 == null || (interfaceC1914730zoi = c1913900znNLJIJJ3.LJFF) == null) {
            return;
        }
        interfaceC1914730zoi.LIZJ();
    }

    public static final void onChanged$148(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String subType;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiBusinessCoiPlugin poiBusinessCoiPlugin = (PoiBusinessCoiPlugin) aObserverS267S0100000_37.l0;
        int i = -1;
        if (poiBusinessCoiPlugin.e == -1 && !it.LIZ && poiBusinessCoiPlugin.LJI().a.l != null) {
            PoiBusinessCoiPlugin poiBusinessCoiPlugin2 = (PoiBusinessCoiPlugin) aObserverS267S0100000_37.l0;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) poiBusinessCoiPlugin2.LJI().q).get("body");
            if (copyOnWriteArrayList != null) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    BaseDitoModel baseDitoModel = (BaseDitoModel) it2.next();
                    if (Intrinsics.areEqual(baseDitoModel.getClass(), C1906950zcA.class)) {
                        DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
                        if (ditoNode != null) {
                            subType = ditoNode.getSubType();
                        } else {
                            subType = null;
                        }
                        if (Intrinsics.areEqual(subType, "poi_detail_coi_single_feed")) {
                            i = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            poiBusinessCoiPlugin2.e = i;
        }
    }

    public static final void onChanged$149(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws JSONException {
        PoiBusinessCoiPlugin poiBusinessCoiPlugin;
        int i;
        C1907990zdq it = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ != 0 && (i = (poiBusinessCoiPlugin = (PoiBusinessCoiPlugin) aObserverS267S0100000_37.l0).e) != -1) {
            if (it.LJI >= i - 1) {
                MutableLiveData mutableLiveDataLJJJJZI = poiBusinessCoiPlugin.LJ().LJJJJZI(1, "coi_part_show");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("show", true);
                mutableLiveDataLJJJJZI.setValue(jSONObject);
                ((PoiBusinessCoiPlugin) aObserverS267S0100000_37.l0).LJJIIZ(1);
            } else {
                MutableLiveData mutableLiveDataLJJJJZI2 = poiBusinessCoiPlugin.LJ().LJJJJZI(1, "coi_part_show");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("show", false);
                mutableLiveDataLJJJJZI2.setValue(jSONObject2);
                ((PoiBusinessCoiPlugin) aObserverS267S0100000_37.l0).LJJIIZ(0);
            }
            int i2 = it.LJFF;
            PoiBusinessCoiPlugin poiBusinessCoiPlugin2 = (PoiBusinessCoiPlugin) aObserverS267S0100000_37.l0;
            if (i2 >= poiBusinessCoiPlugin2.e) {
                poiBusinessCoiPlugin2.LJJIIJZLJL(1);
            } else {
                poiBusinessCoiPlugin2.LJJIIJZLJL(0);
            }
        }
    }

    public static final void onChanged$15(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        Map linkedHashMap;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null) {
            Object obj2 = it.LIZJ.get("component_mob_map");
            if (!(obj2 instanceof Map) || (linkedHashMap = (Map) obj2) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            DitoViewModel.LIZIZ(((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI(), baseDitoModel.LIZIZ("dito_component_will_show"), linkedHashMap, baseDitoModel.LIZIZ.LIZIZ, baseDitoModel, null, 16);
            DitoViewModel.LIZIZ(((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI(), baseDitoModel.LIZIZ("show"), linkedHashMap, baseDitoModel.LIZIZ.LIZIZ, baseDitoModel, null, 16);
        }
    }

    public static final void onChanged$16(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        Map linkedHashMap;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null) {
            Object obj2 = it.LIZJ.get("component_mob_map");
            if (!(obj2 instanceof Map) || (linkedHashMap = (Map) obj2) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            DitoViewModel.LIZIZ(((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI(), baseDitoModel.LIZIZ("dito_component_did_completed_show"), linkedHashMap, baseDitoModel.LIZIZ.LIZIZ, baseDitoModel, null, 16);
            DitoViewModel.LIZIZ(((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI(), baseDitoModel.LIZIZ("completeShow"), linkedHashMap, baseDitoModel.LIZIZ.LIZIZ, baseDitoModel, null, 16);
        }
    }

    public static final void onChanged$163(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1906610zbc c1906610zbc;
        PoiPerfFmpPlugin poiPerfFmpPlugin = (PoiPerfFmpPlugin) aObserverS267S0100000_37.l0;
        poiPerfFmpPlugin.getClass();
        String str = null;
        if ((obj instanceof C1906610zbc) && (c1906610zbc = (C1906610zbc) obj) != null) {
            if (!c1906610zbc.LIZ.LJJIJIIJIL()) {
                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("==> info.view no meaningfulSize,");
                BaseDitoModel model = c1906610zbc.LIZ.getModel();
                if (model != null) {
                    str = model.LIZIZ.LIZIZ;
                }
                sb.append(str);
                c1916390zrO.d("PoiPerfFmpPlugin", StringBuilderCache.release(sb));
                return;
            }
            BaseDitoModel model2 = c1906610zbc.LIZ.getModel();
            if (model2 == null) {
                return;
            }
            ((ArrayList) poiPerfFmpPlugin.r).add(new C1906600zbb(model2.LIZIZ.LIZIZ, c1906610zbc));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$168(Y.AObserverS267S0100000_37 r5, java.lang.Object r6) {
        /*
            X.0zgO r6 = (X.C1909570zgO) r6
            java.lang.String r0 = "componentLifeData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.locallife.dito.model.BaseDitoModel<?> r0 = r6.LIZIZ
            r4 = 0
            if (r0 == 0) goto L10
            X.0zhc r0 = r0.LIZIZ
            java.lang.String r4 = r0.LIZIZ
        L10:
            X.0zmQ r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIIZILJ()
            r0.LJIIJJI()
            java.lang.Object r0 = r5.l0
            com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin r0 = (com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin) r0
            X.0zbX r0 = r0.s
            java.util.Map r0 = r0.LIZ()
            java.lang.Object r3 = r0.get(r4)
            X.0zbW r3 = (X.C1906550zbW) r3
            if (r3 == 0) goto L46
            X.0zbV r0 = r3.LIZJ()
            if (r0 == 0) goto L35
            java.util.List<X.0bEB> r0 = r0.LIZJ
            if (r0 != 0) goto L62
            if (r3 == 0) goto L46
        L35:
            X.0zbV r2 = r3.LIZJ()
            if (r2 == 0) goto L46
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LJII(r0)
        L46:
            com.bytedance.locallife.dito.core.BaseDitoView<?> r2 = r6.LIZ
            java.util.List r1 = X.C1007200cCx.LIZ(r2)
            if (r3 == 0) goto L56
            X.0zbV r0 = r3.LIZJ()
            if (r0 == 0) goto L56
            r0.LIZJ = r1
        L56:
            X.0zbY r1 = new X.0zbY
            java.lang.Object r0 = r5.l0
            com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin r0 = (com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin) r0
            r1.<init>()
            r2.addOnLayoutChangeListener(r1)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS267S0100000_37.onChanged$168(Y.AObserverS267S0100000_37, java.lang.Object):void");
    }

    public static final void onChanged$17(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        DitoEvent ditoEvent;
        List<DitoEvent> events;
        Object next;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoPageInfo ditoPageInfo = ((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI().f;
        List<DitoActionModel> actions = null;
        if (ditoPageInfo != null && (events = ditoPageInfo.getEvents()) != null) {
            Iterator<T> it2 = events.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((DitoEvent) next).getName(), "locate_dispatch")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ditoEvent = (DitoEvent) next;
        } else {
            ditoEvent = null;
        }
        DitoViewModel ditoViewModelLJI = ((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI();
        if (ditoEvent != null) {
            actions = ditoEvent.getActions();
        }
        DitoViewModel.LIZIZ(ditoViewModelLJI, actions, null, null, null, null, 30);
    }

    public static final void onChanged$170(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        DitoPageInfo ditoPageInfo;
        Object obj;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiPerfFmpPlugin poiPerfFmpPlugin = (PoiPerfFmpPlugin) aObserverS267S0100000_37.l0;
        if (!poiPerfFmpPlugin.o) {
            C1909660zgX value = poiPerfFmpPlugin.LJ().LJJIJ().getValue();
            Object obj2 = null;
            if (value != null) {
                ditoPageInfo = value.LIZIZ;
            } else {
                ditoPageInfo = null;
            }
            PoiPerfFmpPlugin poiPerfFmpPlugin2 = (PoiPerfFmpPlugin) aObserverS267S0100000_37.l0;
            if (ditoPageInfo != null && (data = ditoPageInfo.getData()) != null) {
                obj = data.get("end_chunk_for_FMP");
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                obj2 = obj;
            }
            poiPerfFmpPlugin2.o = Intrinsics.areEqual(obj2, Boolean.TRUE);
        }
    }

    public static final void onChanged$172(AObserverS267S0100000_37 aObserverS267S0100000_37, Object ditoParams) {
        FragmentActivity activity;
        PoiPerfLynxPrefetchPlugin poiPerfLynxPrefetchPlugin;
        PoiCardPreloadManager poiCardPreloadManager;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        DitoFragment ditoFragmentLJFF = ((PoiPerfLynxPrefetchPlugin) aObserverS267S0100000_37.l0).LJFF();
        if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null && (poiCardPreloadManager = (poiPerfLynxPrefetchPlugin = (PoiPerfLynxPrefetchPlugin) aObserverS267S0100000_37.l0).d) != null) {
            PoiBundle poiBundleLJIJJLI = poiPerfLynxPrefetchPlugin.LJIJJLI();
            String str3 = null;
            if (poiBundleLJIJJLI != null) {
                str = poiBundleLJIJJLI.bizCode;
            } else {
                str = null;
            }
            PoiBundle poiBundleLJIJJLI2 = ((PoiPerfLynxPrefetchPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
            if (poiBundleLJIJJLI2 != null && (str2 = poiBundleLJIJJLI2.backendType) != null) {
                str3 = str2;
            } else {
                PoiBundle poiBundleLJIJJLI3 = ((PoiPerfLynxPrefetchPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
                if (poiBundleLJIJJLI3 != null) {
                    str3 = poiBundleLJIJJLI3.poiBackendTypeCode;
                }
            }
            poiCardPreloadManager.LJ(activity, str, str3);
        }
    }

    public static final void onChanged$18(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        DitoEvent ditoEvent;
        List<DitoEvent> events;
        Object next;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoPageInfo ditoPageInfo = ((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI().f;
        List<DitoActionModel> actions = null;
        if (ditoPageInfo != null && (events = ditoPageInfo.getEvents()) != null) {
            Iterator<T> it2 = events.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((DitoEvent) next).getName(), "dito_quit_page")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ditoEvent = (DitoEvent) next;
        } else {
            ditoEvent = null;
        }
        DitoViewModel ditoViewModelLJI = ((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI();
        if (ditoEvent != null) {
            actions = ditoEvent.getActions();
        }
        DitoViewModel.LIZIZ(ditoViewModelLJI, actions, null, null, null, null, 30);
    }

    public static final void onChanged$19(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoEvent ditoEvent;
        List<DitoEvent> events;
        Object next;
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "REQUEST_READY_REFRESH")) {
            DitoPageInfo ditoPageInfo = ((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI().f;
            List<DitoActionModel> actions = null;
            if (ditoPageInfo != null && (events = ditoPageInfo.getEvents()) != null) {
                Iterator<T> it2 = events.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((DitoEvent) next).getName(), "dito_did_end_request")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ditoEvent = (DitoEvent) next;
            } else {
                ditoEvent = null;
            }
            DitoViewModel ditoViewModelLJI = ((DitoEventPlugin) aObserverS267S0100000_37.l0).LJI();
            if (ditoEvent != null) {
                actions = ditoEvent.getActions();
            }
            DitoViewModel.LIZIZ(ditoViewModelLJI, actions, null, null, null, null, 30);
        }
    }

    public static final void onChanged$23(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoPageInfo ditoPageInfoLIZ = C1912220zkf.LIZ(((DitoMobPlugin) aObserverS267S0100000_37.l0).LJI());
        if ((Intrinsics.areEqual(it.LIZ, "REQUEST_SUCCESS") || Intrinsics.areEqual(it.LIZ, "REQUEST_COMPLETE")) && !((DitoMobPlugin) aObserverS267S0100000_37.l0).d && ditoPageInfoLIZ != null) {
            Dito dito = Dito.LIZ;
            AbstractC1913470zmg abstractC1913470zmg = (AbstractC1913470zmg) Dito.LIZ().LIZ(AbstractC1913470zmg.class);
            if (abstractC1913470zmg != null) {
                abstractC1913470zmg.LIZLLL(((DitoMobPlugin) aObserverS267S0100000_37.l0).LJI().LJIILL(), C1912220zkf.LIZLLL(((DitoMobPlugin) aObserverS267S0100000_37.l0).LJI()), ditoPageInfoLIZ);
            }
            ((DitoMobPlugin) aObserverS267S0100000_37.l0).d = true;
        }
    }

    public static final void onChanged$24(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        C1910390zhi c1910390zhi;
        Map<String, Integer> map;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoViewModel ditoViewModelLJI = ((DitoMobPlugin) aObserverS267S0100000_37.l0).LJI();
        if (ditoViewModelLJI != null && (c1910390zhi = ditoViewModelLJI.h) != null && (map = MapsKt__MapsKt.toMap(c1910390zhi.LJIIJ)) != null) {
            DitoMobPlugin ditoMobPlugin = (DitoMobPlugin) aObserverS267S0100000_37.l0;
            Dito dito = Dito.LIZ;
            AbstractC1913470zmg abstractC1913470zmg = (AbstractC1913470zmg) Dito.LIZ().LIZ(AbstractC1913470zmg.class);
            if (abstractC1913470zmg != null) {
                abstractC1913470zmg.LJIIJ(map, ditoMobPlugin.LJI().LJIILL(), C1912220zkf.LIZ(ditoMobPlugin.LJI()));
            }
        }
    }

    public static final void onChanged$25(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        boolean asBoolean;
        DitoNode ditoNode;
        C1279420jI1 data;
        JsonObject jsonObject;
        JsonElement jsonElement;
        C1908100ze1 c1908100ze1 = (C1908100ze1) obj;
        if (c1908100ze1 != null) {
            String str = c1908100ze1.LIZLLL;
            C1910330zhc c1910330zhcLJIIIIZZ = ((DitoTopShadowPlugin) aObserverS267S0100000_37.l0).LJI().LJIIIIZZ(str);
            if (c1910330zhcLJIIIIZZ != null && (ditoNode = c1910330zhcLJIIIIZZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (jsonElement = jsonObject.get("stick_need_shadow")) != null) {
                asBoolean = jsonElement.getAsBoolean();
            } else {
                asBoolean = false;
            }
            if (c1908100ze1.LIZJ) {
                ((DitoTopShadowPlugin) aObserverS267S0100000_37.l0).f.push(new Pair<>(str, Boolean.valueOf(asBoolean)));
            } else {
                Stack<Pair<String, Boolean>> stack = ((DitoTopShadowPlugin) aObserverS267S0100000_37.l0).f;
                if ((!stack.empty()) && Intrinsics.areEqual(stack.peek().getFirst(), str)) {
                    stack.pop();
                }
            }
            ((DitoTopShadowPlugin) aObserverS267S0100000_37.l0).LJIJJ();
        }
    }

    public static final void onChanged$26(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1912750zlW subStickSate = (C1912750zlW) obj;
        Intrinsics.checkNotNullParameter(subStickSate, "subStickSate");
        if (subStickSate.LIZIZ) {
            Stack<Pair<String, Boolean>> stack = ((DitoTopShadowPlugin) aObserverS267S0100000_37.l0).f;
            if (true ^ stack.empty()) {
                DitoTopShadowPlugin ditoTopShadowPlugin = (DitoTopShadowPlugin) aObserverS267S0100000_37.l0;
                Pair<String, Boolean> pairPeek = stack.peek();
                if (Intrinsics.areEqual(pairPeek.getFirst(), subStickSate.LIZJ) && !ditoTopShadowPlugin.h.containsKey(pairPeek.getFirst())) {
                    Map<String, Pair<String, Boolean>> map = ditoTopShadowPlugin.h;
                    String first = pairPeek.getFirst();
                    Pair<String, Boolean> pairPop = stack.pop();
                    Intrinsics.checkNotNullExpressionValue(pairPop, "it.pop()");
                    map.put(first, pairPop);
                }
            }
        } else if (((DitoTopShadowPlugin) aObserverS267S0100000_37.l0).h.containsKey(subStickSate.LIZJ)) {
            DitoTopShadowPlugin ditoTopShadowPlugin2 = (DitoTopShadowPlugin) aObserverS267S0100000_37.l0;
            ditoTopShadowPlugin2.f.push(ditoTopShadowPlugin2.h.remove(subStickSate.LIZJ));
        }
        final DitoTopShadowPlugin ditoTopShadowPlugin3 = (DitoTopShadowPlugin) aObserverS267S0100000_37.l0;
        ditoTopShadowPlugin3.g.post(new Runnable() { // from class: X.0zlY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ditoTopShadowPlugin3.LJIJJ();
            }
        });
    }

    public static final void onChanged$28(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        DmtStatusView dmtStatusView;
        C1917490ztA c1917490ztA = (C1917490ztA) aObserverS267S0100000_37.l0;
        DitoLoadMoreModel model = c1917490ztA.getModel();
        if (model != null && (mutableLiveData = model.LJIIIZ) != null && (value = mutableLiveData.getValue()) != null) {
            if (value.intValue() == 0) {
                DmtStatusView dmtStatusView2 = c1917490ztA.y;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showLoading();
                    return;
                }
                return;
            }
            if (value.intValue() == 2) {
                DmtStatusView dmtStatusView3 = c1917490ztA.y;
                if (dmtStatusView3 == null) {
                    return;
                }
                dmtStatusView3.showError();
                return;
            }
            if (value.intValue() != 1 || (dmtStatusView = c1917490ztA.y) == null) {
                return;
            }
            dmtStatusView.reset();
        }
    }

    public static final void onChanged$3(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909880zgt ditoParams = (C1909880zgt) obj;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        AbsDitoFmpPlugin absDitoFmpPlugin = (AbsDitoFmpPlugin) aObserverS267S0100000_37.l0;
        String str = ditoParams.LIZ;
        C1906350zbC c1906350zbC = ditoParams.LJFF;
        String str2 = c1906350zbC.LIZ;
        long j = c1906350zbC.LIZIZ;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        AbsDitoFmpPlugin absDitoFmpPlugin2 = (AbsDitoFmpPlugin) aObserverS267S0100000_37.l0;
        concurrentHashMap.putAll(ditoParams.LJIIJ);
        concurrentHashMap.put("is_first_open", String.valueOf(AbsDitoFmpPlugin.n ? 1 : 0));
        String str3 = absDitoFmpPlugin2.f;
        if (str3 == null) {
            str3 = "";
        }
        concurrentHashMap.put("biz_code", str3);
        String str4 = absDitoFmpPlugin2.g;
        if (str4 == null) {
            str4 = "0";
        }
        concurrentHashMap.put("router_mode", str4);
        concurrentHashMap.putAll(absDitoFmpPlugin2.LJIL());
        PoiChainDurationMonitor poiChainDurationMonitor = new PoiChainDurationMonitor(str, str2, j, concurrentHashMap);
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("activity_create", String.valueOf(ditoParams.LJFF.LIZJ));
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("lynxview_preload", String.valueOf(ditoParams.LJFF.LJ));
        AbsDitoFmpPlugin.n = false;
        absDitoFmpPlugin.d = poiChainDurationMonitor;
    }

    public static final void onChanged$39(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        int height;
        C1911520zjX it = (C1911520zjX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
        RecyclerView recyclerView = ditoFragment.l;
        if (recyclerView != null) {
            if (ditoFragment.h) {
                height = ditoFragment.YV().getHeight();
            } else {
                height = 0;
            }
            ((DitoFragment) aObserverS267S0100000_37.l0).xV();
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = ((DitoFragment) aObserverS267S0100000_37.l0).gW();
            if (abstractInteractBehaviorGW != null) {
                abstractInteractBehaviorGW.LJIIJ();
            }
            if (it.LIZIZ) {
                float f = it.LIZ;
                DitoViewModel ditoViewModelEW = ((DitoFragment) aObserverS267S0100000_37.l0).eW();
                DitoStickLayout ditoStickLayoutLIZIZ = C1911360zjH.LIZIZ((DitoFragment) aObserverS267S0100000_37.l0);
                ((DitoFragment) aObserverS267S0100000_37.l0).getClass();
                new C2383611ICm(recyclerView, 0, height, f, true, ditoViewModelEW, ditoStickLayoutLIZIZ, false, null, null).LIZIZ();
                return;
            }
            new C1911550zja(recyclerView.getLayoutManager()).LIZ(0, height);
        }
    }

    public static final void onChanged$40(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1910330zhc c1910330zhc;
        String strLJIIIIZZ;
        String subType;
        BaseDitoModel<?> baseDitoModel = (BaseDitoModel) obj;
        if (baseDitoModel != null && (c1910330zhc = baseDitoModel.LIZIZ) != null && (strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc)) != null) {
            if (Intrinsics.areEqual(strLJIIIIZZ, "body")) {
                int iIndexOf = C1912220zkf.LJ(((DitoFragment) aObserverS267S0100000_37.l0).eW()).indexOf(baseDitoModel);
                if (iIndexOf >= 0 && iIndexOf < C1912220zkf.LJ(((DitoFragment) aObserverS267S0100000_37.l0).eW()).size()) {
                    ((DitoFragment) aObserverS267S0100000_37.l0).KV().notifyItemChanged(iIndexOf);
                    return;
                }
                return;
            }
            C1910390zhi c1910390zhi = ((DitoFragment) aObserverS267S0100000_37.l0).eW().h;
            c1910390zhi.getClass();
            if (baseDitoModel == null) {
                return;
            }
            Map<String, View> mapLIZJ = c1910390zhi.LIZJ(strLJIIIIZZ);
            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
            if (ditoNode == null || (subType = ditoNode.getSubType()) == null) {
                subType = "";
            }
            View view = mapLIZJ.get(subType);
            if (!(view instanceof BaseDitoView)) {
                return;
            }
            BaseDitoView baseDitoView = (BaseDitoView) view;
            baseDitoView.LJJIII(baseDitoModel, baseDitoView.getHolderPosition());
        }
    }

    public static final void onChanged$41(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C965370b7U extraConfig;
        Integer numLIZJ;
        LayoutTypology layoutTypology;
        CoordinatorLayout.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        DitoPageInfo ditoPageInfo = (DitoPageInfo) obj;
        DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
        ditoFragment.getClass();
        if (ditoPageInfo != null && (extraConfig = ditoPageInfo.getExtraConfig()) != null && (numLIZJ = extraConfig.LIZJ()) != null) {
            int iIntValue = numLIZJ.intValue();
            ViewGroup.LayoutParams layoutParams2 = null;
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    layoutTypology = LayoutTypology.FULL_PAGE_AS_POPUP;
                } else {
                    return;
                }
            } else {
                layoutTypology = LayoutTypology.BODY_AS_POPUP;
            }
            if (layoutTypology != null && layoutTypology != ditoFragment.PV().LJJJJLI().getValue() && ditoFragment.eW().LJIIJ()) {
                Integer value = ditoFragment.PV().LJJJJIZL().getValue();
                if (value != null && value.intValue() == 1) {
                    return;
                }
                FrameLayout frameLayoutNV = ditoFragment.NV();
                if (frameLayoutNV != null) {
                    layoutParams2 = frameLayoutNV.getLayoutParams();
                }
                if (!(layoutParams2 instanceof CoordinatorLayout.LayoutParams) || (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) == null || (behavior = layoutParams.getBehavior()) == null || !(behavior instanceof CustomBottomBehavior)) {
                    return;
                }
                ditoFragment.AW(layoutTypology);
            }
        }
    }

    public static final void onChanged$42(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        Function1 it = (Function1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
        RoundFrameLayout roundFrameLayoutAW = ditoFragment.aW();
        if (roundFrameLayoutAW != null) {
            linkedHashMap.put("body", roundFrameLayoutAW);
        }
        RoundLinearLayout roundLinearLayoutYV = ditoFragment.YV();
        if (roundLinearLayoutYV != null) {
            linkedHashMap.put("header", roundLinearLayoutYV);
        }
        RoundLinearLayout roundLinearLayoutWV = ditoFragment.WV();
        if (roundLinearLayoutWV != null) {
            linkedHashMap.put("footer", roundLinearLayoutWV);
        }
        FrameLayout frameLayoutVV = ditoFragment.VV();
        if (frameLayoutVV != null) {
            linkedHashMap.put("float", frameLayoutVV);
        }
        FrameLayout frameLayoutTV = ditoFragment.TV();
        if (frameLayoutTV != null) {
            linkedHashMap.put("background", frameLayoutTV);
        }
        it.invoke(linkedHashMap);
    }

    public static final void onChanged$43(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        RecyclerView.Adapter adapter;
        RecyclerView.LayoutManager layoutManager;
        int iIntValue;
        int iIntValue2;
        Function1 it = (Function1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = C1910470zhq.LIZ;
        RecyclerView recyclerView = ((DitoFragment) aObserverS267S0100000_37.l0).l;
        ArrayList arrayList = new ArrayList();
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            androidx.core.util.Pair<Integer, Integer> pairLIZ = C0MF5.LIZ(recyclerView);
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVisibleItemList: itemRange = ");
            sb.append(pairLIZ);
            c1916390zrO.i("DitoUIUtils", StringBuilderCache.release(sb));
            Integer num = pairLIZ.first;
            if (num == null) {
                iIntValue = -1;
            } else {
                iIntValue = num.intValue();
            }
            Integer num2 = pairLIZ.second;
            if (num2 == null) {
                iIntValue2 = 0;
            } else {
                iIntValue2 = num2.intValue();
            }
            if (iIntValue >= 0 && iIntValue2 >= iIntValue && iIntValue2 < adapter.getItemCount() && iIntValue <= iIntValue2) {
                int i = iIntValue;
                while (true) {
                    View childAt = layoutManager.getChildAt(i - iIntValue);
                    if ((childAt instanceof ViewGroup) && childAt != null) {
                        arrayList.add(childAt);
                    }
                    if (i == iIntValue2) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        it.invoke(arrayList);
    }

    public static final void onChanged$45(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws Throwable {
        C1910300zhZ it = (C1910300zhZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1910290zhY) {
            DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
            Op op = it.LIZ;
            C1910290zhY c1910290zhY = (C1910290zhY) it;
            int i = c1910290zhY.LIZJ;
            List<BaseDitoModel<?>> list = c1910290zhY.LIZLLL;
            ditoFragment.getClass();
            Intrinsics.checkNotNullParameter(op, "op");
            if (C0UMD.LIZ[op.ordinal()] == 1 && list != null) {
                CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayListLJIIJJI = ditoFragment.eW().LJIIJJI("header");
                copyOnWriteArrayListLJIIJJI.addAll(i, list);
                C1912220zkf.LJIILLIIL(ditoFragment.eW(), HEADER_UPDATE_ERROR.LIZ, new ALambdaS562S0200000_37(ditoFragment, (DitoFragment) copyOnWriteArrayListLJIIJJI, (CopyOnWriteArrayList<BaseDitoModel<?>>) 73));
            }
        }
    }

    public static final void onChanged$46(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws Throwable {
        C1910300zhZ it = (C1910300zhZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1910290zhY) {
            DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
            Op op = it.LIZ;
            C1910290zhY c1910290zhY = (C1910290zhY) it;
            int i = c1910290zhY.LIZJ;
            List<BaseDitoModel<?>> list = c1910290zhY.LIZLLL;
            ditoFragment.getClass();
            Intrinsics.checkNotNullParameter(op, "op");
            if (C0UMD.LIZ[op.ordinal()] == 1 && list != null) {
                CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayListLJIIJJI = ditoFragment.eW().LJIIJJI("footer");
                copyOnWriteArrayListLJIIJJI.addAll(i, list);
                C1912220zkf.LJIILLIIL(ditoFragment.eW(), FOOTER_UPDATE_ERROR.LIZ, new ALambdaS562S0200000_37(ditoFragment, (DitoFragment) copyOnWriteArrayListLJIIJJI, (CopyOnWriteArrayList<BaseDitoModel<?>>) 72));
            }
        }
    }

    public static final void onChanged$48(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws Throwable {
        C1910300zhZ it = (C1910300zhZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1910290zhY) {
            DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
            Op op = it.LIZ;
            C1910290zhY c1910290zhY = (C1910290zhY) it;
            int i = c1910290zhY.LIZJ;
            List<BaseDitoModel<?>> list = c1910290zhY.LIZLLL;
            ditoFragment.getClass();
            Intrinsics.checkNotNullParameter(op, "op");
            if (C0UMD.LIZ[op.ordinal()] == 1 && list != null) {
                CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayListLJIIJJI = ditoFragment.eW().LJIIJJI("float");
                copyOnWriteArrayListLJIIJJI.addAll(i, list);
                C1912220zkf.LJIILLIIL(ditoFragment.eW(), FLOAT_UPDATE_ERROR.LIZ, new ALambdaS562S0200000_37(ditoFragment, (DitoFragment) copyOnWriteArrayListLJIIJJI, (CopyOnWriteArrayList<BaseDitoModel<?>>) 71));
            }
        }
    }

    public static final void onChanged$49(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws Throwable {
        C1910300zhZ it = (C1910300zhZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1910290zhY) {
            DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
            Op op = it.LIZ;
            C1910290zhY c1910290zhY = (C1910290zhY) it;
            int i = c1910290zhY.LIZJ;
            List<BaseDitoModel<?>> list = c1910290zhY.LIZLLL;
            ditoFragment.getClass();
            Intrinsics.checkNotNullParameter(op, "op");
            if (C0UMD.LIZ[op.ordinal()] == 1 && list != null) {
                CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayListLJIIJJI = ditoFragment.eW().LJIIJJI("background");
                copyOnWriteArrayListLJIIJJI.addAll(i, list);
                C1912220zkf.LJIILLIIL(ditoFragment.eW(), BACKGROUND_UPDATE_ERROR.LIZ, new ALambdaS562S0200000_37(ditoFragment, (DitoFragment) copyOnWriteArrayListLJIIJJI, (CopyOnWriteArrayList<BaseDitoModel<?>>) 70));
            }
        }
    }

    public static final void onChanged$52(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1758190vkE it = (C1758190vkE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        for (C1910300zhZ c1910300zhZ : it.LIZ) {
            if (c1910300zhZ instanceof C1910290zhY) {
                DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
                C1910290zhY c1910290zhY = (C1910290zhY) c1910300zhZ;
                C1915940zqf<C1910300zhZ> c1915940zqf = ditoFragment.f7972J.get(c1910290zhY.LIZIZ);
                if (c1915940zqf != null) {
                    c1915940zqf.setValue(c1910290zhY);
                    if (Unit.INSTANCE == null) {
                    }
                }
                DitoViewModel ditoViewModelEW = ditoFragment.eW();
                DATA_CONTAINER_UPDATE_CONTAINER_ERROR data_container_update_container_error = DATA_CONTAINER_UPDATE_CONTAINER_ERROR.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not support this containerType:");
                sb.append(c1910290zhY.LIZIZ);
                C1912220zkf.LJIIJ(ditoViewModelEW, data_container_update_container_error, StringBuilderCache.release(sb), new LinkedHashMap(), null, null);
            }
        }
    }

    public static final void onChanged$56(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        List<BaseDitoModel> list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        C1910080zhD c1910080zhD = ((C1909980zh3) aObserverS267S0100000_37.l0).LIZ.LJIIL().LJIILLIIL;
        if (c1910080zhD != null && c1910080zhD.LIZ) {
            ((C1909980zh3) aObserverS267S0100000_37.l0).LIZLLL.clear();
            ((ArrayList) ((C1909980zh3) aObserverS267S0100000_37.l0).LIZJ).clear();
            C1909980zh3 c1909980zh3 = (C1909980zh3) aObserverS267S0100000_37.l0;
            for (BaseDitoModel baseDitoModel : list) {
                ArrayList arrayList = new ArrayList();
                c1909980zh3.LIZ(baseDitoModel.LIZIZ, arrayList);
                ((ArrayList) c1909980zh3.LIZJ).addAll(CollectionsKt___CollectionsKt.reversed(arrayList));
            }
        }
    }

    public static final void onChanged$59(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909830zgo it = (C1909830zgo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) ((DitoViewModel) aObserverS267S0100000_37.l0).p).get(it.LIZIZ);
        if (c1910330zhc != null) {
            DitoNode ditoNode = c1910330zhc.LIZ;
            if (ditoNode != null) {
                ditoNode.setUpdateType("refresh");
            }
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("缓存");
            sb.append(it.LIZ);
            sb.append(" 下的数据");
            c1916390zrO.i("dito_log", StringBuilderCache.release(sb));
            ((DitoViewModel) aObserverS267S0100000_37.l0).H.put(it.LIZ, c1910330zhc);
        }
    }

    public static final void onChanged$63(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String subType = null;
        if (it.LIZ) {
            C1910330zhc c1910330zhc = (C1910330zhc) C1908940zfN.LIZ(it, C1910330zhc.class);
            if (c1910330zhc != null) {
                DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) aObserverS267S0100000_37.l0;
                String strLJ = C1915800zqR.LJ(c1910330zhc);
                DitoNode ditoNode = c1910330zhc.LIZ;
                if (ditoNode != null) {
                    subType = ditoNode.getSubType();
                }
                ditoComponentPerformancePlugin.LJII(strLJ, subType, AFLambdaS395S0000000_37.get$arr$(31));
                return;
            }
            return;
        }
        C1910330zhc c1910330zhc2 = (C1910330zhc) C1908940zfN.LIZ(it, C1910330zhc.class);
        if (c1910330zhc2 == null) {
            return;
        }
        DitoComponentPerformancePlugin ditoComponentPerformancePlugin2 = (DitoComponentPerformancePlugin) aObserverS267S0100000_37.l0;
        String strLJ2 = C1915800zqR.LJ(c1910330zhc2);
        DitoNode ditoNode2 = c1910330zhc2.LIZ;
        if (ditoNode2 != null) {
            subType = ditoNode2.getSubType();
        }
        ditoComponentPerformancePlugin2.LJII(strLJ2, subType, AFLambdaS395S0000000_37.get$arr$(32));
    }

    public static final void onChanged$64(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String subType;
        C1909570zgO componentLifeData = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(componentLifeData, "componentLifeData");
        BaseDitoView<?> baseDitoView = componentLifeData.LIZ;
        DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) aObserverS267S0100000_37.l0;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("==>fcp ditoTag:");
        sb.append(baseDitoView.LJJIJIIJI());
        sb.append(",fcp:");
        sb.append(baseDitoView.getFcpTs());
        c1916390zrO.i("DitoPerformance", StringBuilderCache.release(sb));
        Long fcpTs = baseDitoView.getFcpTs();
        if (fcpTs != null) {
            long jLongValue = fcpTs.longValue();
            BaseDitoModel model = baseDitoView.getModel();
            if (model != null) {
                String strLJFF = C1915800zqR.LJFF(model);
                DitoNode ditoNode = model.LIZIZ.LIZ;
                if (ditoNode != null) {
                    subType = ditoNode.getSubType();
                } else {
                    subType = null;
                }
                ditoComponentPerformancePlugin.LJII(strLJFF, subType, new ALambdaS35S0000100_37(jLongValue, 0));
            }
        }
    }

    public static final void onChanged$66(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1916170zr2 c1916170zr2LIZIZ;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            C1916060zqr c1916060zqrLIZ = ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).d.LIZ();
            if (c1916060zqrLIZ != null) {
                c1916060zqrLIZ.LJFF(new C1916170zr2(Long.valueOf(System.currentTimeMillis())));
                return;
            }
            return;
        }
        C1916060zqr c1916060zqrLIZ2 = ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).d.LIZ();
        if (c1916060zqrLIZ2 == null || (c1916170zr2LIZIZ = c1916060zqrLIZ2.LIZIZ()) == null) {
            return;
        }
        c1916170zr2LIZIZ.LJI(C1915800zqR.LIZ(c1916170zr2LIZIZ.LIZLLL(), Long.valueOf(System.currentTimeMillis())));
    }

    public static final void onChanged$67(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1916170zr2 c1916170zr2LIZIZ;
        C1916170zr2 c1916170zr2LIZIZ2;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            C1916060zqr c1916060zqrLIZ = ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).d.LIZ();
            if (c1916060zqrLIZ != null && (c1916170zr2LIZIZ2 = c1916060zqrLIZ.LIZIZ()) != null) {
                c1916170zr2LIZIZ2.LJFF(Long.valueOf(System.currentTimeMillis()));
                return;
            }
            return;
        }
        C1916060zqr c1916060zqrLIZ2 = ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).d.LIZ();
        if (c1916060zqrLIZ2 == null || (c1916170zr2LIZIZ = c1916060zqrLIZ2.LIZIZ()) == null) {
            return;
        }
        c1916170zr2LIZIZ.LJ(C1915800zqR.LIZ(c1916170zr2LIZIZ.LIZ(), Long.valueOf(System.currentTimeMillis())));
    }

    public static final void onChanged$68(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1916170zr2 c1916170zr2LIZIZ;
        C1916170zr2 c1916170zr2LIZIZ2;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            C1916060zqr c1916060zqrLIZ = ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).d.LIZ();
            if (c1916060zqrLIZ != null && (c1916170zr2LIZIZ2 = c1916060zqrLIZ.LIZIZ()) != null) {
                c1916170zr2LIZIZ2.LJIIIZ(Long.valueOf(System.currentTimeMillis()));
                return;
            }
            return;
        }
        C1916060zqr c1916060zqrLIZ2 = ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).d.LIZ();
        if (c1916060zqrLIZ2 == null || (c1916170zr2LIZIZ = c1916060zqrLIZ2.LIZIZ()) == null) {
            return;
        }
        c1916170zr2LIZIZ.LJII(C1915800zqR.LIZ(c1916170zr2LIZIZ.LIZJ(), Long.valueOf(System.currentTimeMillis())));
    }

    public static final void onChanged$69(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1916170zr2 c1916170zr2LIZIZ;
        C1916170zr2 c1916170zr2LIZIZ2;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            C1916060zqr c1916060zqrLIZ = ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).d.LIZ();
            if (c1916060zqrLIZ != null && (c1916170zr2LIZIZ2 = c1916060zqrLIZ.LIZIZ()) != null) {
                c1916170zr2LIZIZ2.LJIIIIZZ(Long.valueOf(System.currentTimeMillis()));
                return;
            }
            return;
        }
        C1916060zqr c1916060zqrLIZ2 = ((DitoPagePerformancePlugin) aObserverS267S0100000_37.l0).d.LIZ();
        if (c1916060zqrLIZ2 == null || (c1916170zr2LIZIZ = c1916060zqrLIZ2.LIZIZ()) == null) {
            return;
        }
        c1916170zr2LIZIZ.LJII(C1915800zqR.LIZ(c1916170zr2LIZIZ.LIZIZ(), Long.valueOf(System.currentTimeMillis())));
    }

    public static final void onChanged$74(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        C1913680zn1 c1913680zn1;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseDitoModel<?> baseDitoModel = it.LIZIZ;
        if (baseDitoModel != null && (str = baseDitoModel.LIZIZ.LIZIZ) != null && str.length() != 0 && (c1913680zn1 = ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).d.get(str)) != null) {
            DitoComponentStage ditoComponentStage = c1913680zn1.LJI;
            DitoComponentStage ditoComponentStage2 = DitoComponentStage.COMPLETE_SHOW;
            if (ditoComponentStage != ditoComponentStage2) {
                C1910330zhc c1910330zhc = it.LIZIZ.LIZIZ;
                c1910330zhc.getClass();
                if (!Intrinsics.areEqual(C1910330zhc.LJIIIIZZ(c1910330zhc), "body")) {
                    if (C1913720zn5.LIZ(it.LIZ)) {
                        c1913680zn1.LIZ(ditoComponentStage2);
                    } else {
                        if (((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).g.containsKey(it.LIZ)) {
                            return;
                        }
                        final DitoComponentStaticsPlugin ditoComponentStaticsPlugin = (DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0;
                        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0zn3
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                String str2;
                                if (view != null && C1913720zn5.LIZ(view) && (view instanceof BaseDitoView)) {
                                    ConcurrentHashMap<String, C1913680zn1> concurrentHashMap = ditoComponentStaticsPlugin.d;
                                    BaseDitoView baseDitoView = (BaseDitoView) view;
                                    BaseDitoModel model = baseDitoView.getModel();
                                    if (model != null) {
                                        str2 = model.LIZIZ.LIZIZ;
                                    } else {
                                        str2 = null;
                                    }
                                    C1913680zn1 c1913680zn12 = concurrentHashMap.get(str2);
                                    if (c1913680zn12 != null) {
                                        c1913680zn12.LIZ(DitoComponentStage.COMPLETE_SHOW);
                                    }
                                    View.OnLayoutChangeListener onLayoutChangeListenerRemove = ditoComponentStaticsPlugin.g.remove(baseDitoView);
                                    if (onLayoutChangeListenerRemove != null) {
                                        baseDitoView.removeOnLayoutChangeListener(onLayoutChangeListenerRemove);
                                    }
                                }
                            }
                        };
                        ditoComponentStaticsPlugin.g.put(it.LIZ, onLayoutChangeListener);
                        it.LIZ.addOnLayoutChangeListener(onLayoutChangeListener);
                    }
                }
            }
        }
    }

    public static final void onChanged$75(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Collection<C1913680zn1> collectionValues = ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).d.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "allComponentStats.values");
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            ((C1913680zn1) it2.next()).LIZIZ();
        }
        final DitoComponentStaticsPlugin ditoComponentStaticsPlugin = (DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0;
        final DitoPageInfo ditoPageInfo = ditoComponentStaticsPlugin.LJI().f;
        final Collection<C1913680zn1> collectionValues2 = ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).d.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "allComponentStats.values");
        Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0zmz
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:100:0x020e  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x0263 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:131:0x000a A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0120  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0149  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0154  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x015f  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01aa  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x01bb  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x01c2  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x01d9  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x01f0  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x0204  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0206  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x0208  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 628
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1913660zmz.run():void");
            }
        });
    }

    public static final void onChanged$76(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        Map<String, DitoNode> nodes;
        C1913680zn1 c1913680zn1PutIfAbsent;
        C1908520zeh requestProcess = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(requestProcess, "requestProcess");
        if (Intrinsics.areEqual(requestProcess.LIZ, "API_REQUEST_SUCCESS")) {
            String str = ((DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0).LJI().F.get("x-tt-logid");
            DitoPage ditoPage = requestProcess.LIZIZ;
            if (ditoPage != null && (nodes = ditoPage.getNodes()) != null) {
                DitoComponentStaticsPlugin ditoComponentStaticsPlugin = (DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0;
                for (Map.Entry<String, DitoNode> entry : nodes.entrySet()) {
                    String key = entry.getKey();
                    DitoNode value = entry.getValue();
                    if (Intrinsics.areEqual(value.getType(), "component")) {
                        ConcurrentHashMap<String, C1913680zn1> concurrentHashMap = ditoComponentStaticsPlugin.d;
                        C1913680zn1 c1913680zn1LIZ = concurrentHashMap.get(key);
                        if (c1913680zn1LIZ == null && (c1913680zn1PutIfAbsent = concurrentHashMap.putIfAbsent(key, (c1913680zn1LIZ = C1913540zmn.LIZ(key, value)))) != null) {
                            c1913680zn1LIZ = c1913680zn1PutIfAbsent;
                        }
                        C1913680zn1 c1913680zn1 = c1913680zn1LIZ;
                        c1913680zn1.LIZ(DitoComponentStage.PARSE);
                        c1913680zn1.LJIIIIZZ = str;
                    }
                }
            }
        }
    }

    public static final void onChanged$88(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        int sign;
        int i;
        C1912860zlh it = (C1912860zlh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1907990zdq value = ((DitoStickPlugin) aObserverS267S0100000_37.l0).LJ().LJJJJLL().getValue();
        if (value != null && (i = value.LIZIZ) != 0) {
            sign = MathKt__MathJVMKt.getSign(i) * Math.abs(it.LIZLLL);
        } else {
            sign = it.LIZLLL;
        }
        DitoStickPlugin ditoStickPlugin = (DitoStickPlugin) aObserverS267S0100000_37.l0;
        if (ditoStickPlugin.d) {
            ditoStickPlugin.LJIIJJI(it.LIZ, it.LIZIZ, it.LIZJ, Integer.valueOf(sign));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #0 {all -> 0x0049, blocks: (B:12:0x0030, B:14:0x0038, B:16:0x003e, B:18:0x0044), top: B:30:0x0030 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$89(Y.AObserverS267S0100000_37 r6, java.lang.Object r7) {
        /*
            X.0ze2 r7 = (X.C1908110ze2) r7
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r6 = r6.l0
            com.bytedance.locallife.dito.plugin.DitoStickPlugin r6 = (com.bytedance.locallife.dito.plugin.DitoStickPlugin) r6
            r6.getClass()
            java.lang.String r5 = r7.LIZ
            java.lang.String r3 = r7.LIZIZ
            if (r3 == 0) goto L55
            int r0 = r3.length()
            if (r0 == 0) goto L55
            com.bytedance.locallife.dito.core.DitoFragment r0 = r6.LJFF()
            if (r0 == 0) goto L55
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L55
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r6.LJI()
            java.util.Map r0 = r0.LIZ()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L49
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L44
            java.lang.String r0 = X.C1910160zhL.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L44
            android.graphics.drawable.Drawable r2 = X.C1910160zhL.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> L49
            if (r2 != 0) goto L56
        L44:
            android.graphics.drawable.Drawable r2 = X.C1910160zhL.LIZIZ(r1, r3)     // Catch: java.lang.Throwable -> L49
            goto L56
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.dit.plu.dit45"
            java.lang.String r0 = "usti2con4bg"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L55:
            r2 = 0
        L56:
            com.bytedance.locallife.dito.baseview.DitoStickLayout r1 = r6.LJIIIIZZ()
            if (r1 == 0) goto L72
            java.lang.String r0 = "nodeTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.LinkedHashMap<java.lang.String, X.0zjI> r0 = r1.a
            java.lang.Object r0 = r0.get(r5)
            X.0zjI r0 = (X.C1911370zjI) r0
            if (r0 == 0) goto L72
            android.view.ViewGroup r0 = r0.LIZIZ
            if (r0 == 0) goto L72
            r0.setBackground(r2)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS267S0100000_37.onChanged$89(Y.AObserverS267S0100000_37, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$90(Y.AObserverS267S0100000_37 r3, java.lang.Object r4) {
        /*
            X.0zeh r4 = (X.C1908520zeh) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r1 = r4.LIZ
            java.lang.String r0 = "REQUEST_READY_REFRESH"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L62
            java.lang.Object r4 = r3.l0
            com.bytedance.locallife.dito.plugin.DitoStickPlugin r4 = (com.bytedance.locallife.dito.plugin.DitoStickPlugin) r4
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r4.LJI()
            com.bytedance.locallife.dito.data.DitoPageInfo r3 = X.C1912220zkf.LIZ(r0)
            com.bytedance.locallife.dito.Dito r0 = com.bytedance.locallife.dito.Dito.LIZ
            com.bytedance.locallife.dito.host.settings.DitoSettings r0 = X.C1912680zlP.LJIIJ()
            boolean r0 = r0.getEnableStickSubViewVariableHeight()
            r2 = 0
            if (r0 == 0) goto L55
            if (r3 == 0) goto L55
            java.util.Map r1 = r3.getData()
            if (r1 == 0) goto L42
            java.lang.String r0 = "dito_enable_stick_sub_view_variable_height"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L54
            if (r3 == 0) goto L55
        L42:
            X.0b7U r0 = r3.getExtraConfig()
            if (r0 == 0) goto L55
            java.lang.Boolean r1 = r0.LIZIZ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L55
        L54:
            r2 = 1
        L55:
            r4.e = r2
            com.bytedance.locallife.dito.baseview.DitoStickLayout r1 = r4.LJIIIIZZ()
            if (r1 == 0) goto L62
            boolean r0 = r4.e
            r1.setEnableStickSubViewVariableHeight(r0)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS267S0100000_37.onChanged$90(Y.AObserverS267S0100000_37, java.lang.Object):void");
    }

    public static final void onChanged$91(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        Object next;
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "REQUEST_COMPLETE")) {
            Iterator<T> it2 = C1912220zkf.LJ(((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJI()).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    DitoNode ditoNode = ((BaseDitoModel) next).LIZIZ.LIZ;
                    if (ditoNode != null && ditoNode.isStickNode()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next == null) {
                C1912220zkf.LJIILIIL(((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJI(), "dito_stick_space_view");
                ((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).e = false;
            } else {
                if (((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJI().p.containsKey("dito_stick_space_view")) {
                    return;
                }
                C1912220zkf.LJIILJJIL(((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJI(), 0L, new ALambdaS868S0100000_37((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0, 179));
            }
        }
    }

    public static final void onChanged$95(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1907990zdq it = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ >= 0) {
            C1908030zdu c1908030zdu = (C1908030zdu) aObserverS267S0100000_37.l0;
            if (c1908030zdu.v) {
                int height = c1908030zdu.getHeight();
                boolean z = C1910470zhq.LIZ;
                if (height == C1910470zhq.LJI(((C1908030zdu) aObserverS267S0100000_37.l0).getDitoViewModel())) {
                    ((C1908030zdu) aObserverS267S0100000_37.l0).v = false;
                } else {
                    return;
                }
            }
            C1908100ze1 value = ((C1908030zdu) aObserverS267S0100000_37.l0).getDataCenter().LJLILLLLZI().getValue();
            if (value != null && value.LIZJ) {
                Rect rect = new Rect();
                ((C1908030zdu) aObserverS267S0100000_37.l0).getGlobalVisibleRect(rect);
                if (rect.bottom - rect.top < ((C1908030zdu) aObserverS267S0100000_37.l0).getHeight()) {
                    ((C1908030zdu) aObserverS267S0100000_37.l0).LJJJJIZL(rect.bottom - rect.top, false);
                }
            }
        }
    }

    public static final void onChanged$100(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        int iLIZ;
        int iIntValue;
        int i;
        C1907990zdq it = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJ < 0) {
            PoiTempo2View poiTempo2View = (PoiTempo2View) aObserverS267S0100000_37.l0;
            if (poiTempo2View.T && poiTempo2View.LJJJJZI("poi_page_direction") > 0) {
                PoiTempo2View poiTempo2View2 = (PoiTempo2View) aObserverS267S0100000_37.l0;
                int i2 = -it.LJ;
                Integer value = poiTempo2View2.getDataCenter().LJJJIL().getValue();
                if (value != null) {
                    iLIZ = value.intValue();
                } else {
                    iLIZ = C1918330zuW.LIZ();
                }
                int i3 = i2 - poiTempo2View2.W;
                poiTempo2View2.W = i2;
                Integer value2 = poiTempo2View2.getDataCenter().LJJJI().getValue();
                if (value2 != null && (iIntValue = value2.intValue()) > 0) {
                    if (i3 < 0 && i2 < iIntValue && !poiTempo2View2.V && poiTempo2View2.L0 == 4) {
                        poiTempo2View2.LJJJLIIL(true);
                        return;
                    }
                    if (i3 > 0) {
                        if (i2 > iLIZ && poiTempo2View2.V && ((i = poiTempo2View2.H0) == 2 || i == 3)) {
                            poiTempo2View2.LJJJLIIL(false);
                            return;
                        }
                    } else if (i3 < 0 && i2 < iIntValue && !poiTempo2View2.V && poiTempo2View2.H0 == 3) {
                        poiTempo2View2.LJJJLIIL(true);
                        return;
                    }
                    if (i2 >= iLIZ || poiTempo2View2.V) {
                        return;
                    }
                    poiTempo2View2.LJJJLIIL(true);
                }
            }
        }
    }

    public static final void onChanged$104(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1916570zrg c1916570zrg;
        String str;
        String pageKey;
        C1914690zoe c1914690zoe;
        DitoPage ditoPage;
        DitoPageInfo pageInfo;
        C1913500zmj it = (C1913500zmj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).eW().A.get("goods_detail_request_response");
        if (obj2 instanceof C1916570zrg) {
            c1916570zrg = (C1916570zrg) obj2;
        } else {
            c1916570zrg = null;
        }
        Object obj3 = ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).eW().A.get("goods_detail_error_stack_trace");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        InterfaceC1913580zmr interfaceC1913580zmr = it.LIZ;
        if (interfaceC1913580zmr instanceof REFRESH_HEADER_EMPTY) {
            ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).JW("empty_header", c1916570zrg, str, null);
            return;
        }
        if (interfaceC1913580zmr instanceof REFRESH_BODY_EMPTY) {
            ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).JW("empty_body", c1916570zrg, str, null);
            return;
        }
        if (interfaceC1913580zmr instanceof REFRESH_FOOTER_EMPTY) {
            if (c1916570zrg != null && (c1914690zoe = c1916570zrg.LJ) != null && (ditoPage = c1914690zoe.LIZ) != null && (pageInfo = ditoPage.getPageInfo()) != null) {
                pageKey = pageInfo.getPageKey();
            } else {
                pageKey = null;
            }
            if (Intrinsics.areEqual(pageKey, "grouyBuyDetailForceLogin")) {
                return;
            }
            ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).JW("empty_footer", c1916570zrg, str, null);
            return;
        }
        if (interfaceC1913580zmr instanceof DATA_COMPONENT_DATA_EMPTY) {
            ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).JW("card_empty_data", c1916570zrg, str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("node_tag", it.LIZJ.get("dito_node_tag"))));
            return;
        }
        if (interfaceC1913580zmr instanceof DATA_GSON_PARSE_ERROR) {
            ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).JW("card_invalid_data", c1916570zrg, str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("node_tag", it.LIZJ.get("dito_node_tag"))));
        } else if (interfaceC1913580zmr instanceof DITO_VIEW_NULL) {
            ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).JW("card_invalid_component", c1916570zrg, str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("node_tag", it.LIZJ.get("dito_node_tag"))));
        } else {
            if (!(interfaceC1913580zmr instanceof NESTED_SCROLLER_ERROR)) {
                return;
            }
            ((GoodsDetailBizContainerFragment) aObserverS267S0100000_37.l0).JW("dito_layout_manager_crash", null, str, it.LIZJ);
        }
    }

    public static final void onChanged$110(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject = (JSONObject) obj;
        PoiChainDurationMonitor poiChainDurationMonitor = ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).d;
        if (poiChainDurationMonitor != null) {
            String str5 = "";
            String strOptString = jSONObject.optString("viewTag", "");
            long jOptLong = jSONObject.optLong("duration", 0L);
            HashMap<String, String> mapInvoke = ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).o.invoke();
            String strOptString2 = jSONObject.optString("isSuccess", "");
            String strOptString3 = jSONObject.optString("bundle", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "it.optString(\"bundle\", \"\")");
            long jOptLong2 = jSONObject.optLong("geckoId", 0L);
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("position", jSONObject.optString("position", ""));
            pairArr[1] = TuplesKt.to("fromCache", jSONObject.optString("fromCache", "0"));
            if (mapInvoke == null || (str = mapInvoke.get("poi_id")) == null) {
                str = "";
            }
            pairArr[2] = TuplesKt.to("poi_id", str);
            if (mapInvoke == null || (str2 = mapInvoke.get("product_id")) == null) {
                str2 = "";
            }
            pairArr[3] = TuplesKt.to("product_id", str2);
            if (mapInvoke == null || (str3 = mapInvoke.get("enter_from")) == null) {
                str3 = "";
            }
            pairArr[4] = TuplesKt.to("enter_from", str3);
            if (mapInvoke != null && (str4 = mapInvoke.get("detail_enter_page")) != null) {
                str5 = str4;
            }
            pairArr[5] = TuplesKt.to("detail_enter_page", str5);
            C1906330zbA.LIZLLL(poiChainDurationMonitor, strOptString, ProfileManager.VERSION, jOptLong, strOptString2, strOptString3, jOptLong2, "lynx", MapsKt__MapsKt.hashMapOf(pairArr));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void onChanged$112(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1910330zhc c1910330zhc;
        String strLJIIIIZZ;
        C1909570zgO lifeData = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        BaseDitoModel<?> baseDitoModel = lifeData.LIZIZ;
        if (baseDitoModel == null || (c1910330zhc = baseDitoModel.LIZIZ) == null || (strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc)) == null) {
            return;
        }
        switch (strLJIIIIZZ.hashCode()) {
            case -1268861541:
                if (strLJIIIIZZ.equals("footer")) {
                    ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).r.LIZIZ("startLoadFooter");
                    break;
                }
                break;
            case -1221270899:
                if (strLJIIIIZZ.equals("header")) {
                    ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).r.LIZIZ("startLoadHeader");
                    break;
                }
                break;
            case 3029410:
                if (strLJIIIIZZ.equals("body")) {
                    ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).r.LIZIZ("startLoadBody");
                    break;
                }
                break;
            case 97526364:
                if (strLJIIIIZZ.equals("float")) {
                    C1906490zbQ c1906490zbQ = ((GoodsFmpPlugin) aObserverS267S0100000_37.l0).r;
                    c1906490zbQ.getClass();
                    if (!c1906490zbQ.LIZIZ && ((ConcurrentHashMap) c1906490zbQ.LIZ).containsKey("gotDitoResp")) {
                        c1906490zbQ.LIZIZ("startLoadFloat");
                        break;
                    }
                }
                break;
        }
    }

    public static final void onChanged$122(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        int i = JSONObjectProtectorUtils.getInt(jSONObject, "height");
        String bundleName = jSONObject.optString("bundleName", "");
        C1914200znr c1914200znr = ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).P1.LIZIZ;
        synchronized (c1914200znr) {
            c1914200znr.LJ = true;
            c1914200znr.LJI = false;
            c1914200znr.LJII = false;
            QmiHandler.removeMessages2(c1914200znr.LJIIIIZZ, 1);
        }
        ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).getClass();
        if (i == 0) {
            Set<String> set = ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).H1;
            Intrinsics.checkNotNullExpressionValue(bundleName, "bundleName");
            if (set.add(bundleName)) {
                ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).x1++;
                return;
            }
        } else if (i == 1) {
            PoiDetailBizContainerFragment poiDetailBizContainerFragment = (PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0;
            Intrinsics.checkNotNullExpressionValue(bundleName, "bundleName");
            poiDetailBizContainerFragment.getClass();
            poiDetailBizContainerFragment.L1 = bundleName;
            return;
        }
        PoiDetailBizContainerFragment poiDetailBizContainerFragment2 = (PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0;
        if (poiDetailBizContainerFragment2.y1 == 0) {
            poiDetailBizContainerFragment2.y1 = poiDetailBizContainerFragment2.x1;
        }
        if (!poiDetailBizContainerFragment2.H1.contains(bundleName)) {
            return;
        }
        ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).H1.remove(bundleName);
        PoiDetailBizContainerFragment poiDetailBizContainerFragment3 = (PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0;
        int i2 = poiDetailBizContainerFragment3.x1 - 1;
        poiDetailBizContainerFragment3.x1 = i2;
        int i3 = poiDetailBizContainerFragment3.C1 + i;
        poiDetailBizContainerFragment3.C1 = i3;
        if (i2 != 0 && i3 <= poiDetailBizContainerFragment3.getPeekHeight()) {
            return;
        }
        C1015280cPz.LIZJ("PoiChunkLoadNormal", new LinkedHashMap());
        ((PoiDetailBizContainerFragment) aObserverS267S0100000_37.l0).getClass();
    }

    public static final void onChanged$146(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                if (iIntValue == 6) {
                    ((PoiBusinessStatisticsPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL("full");
                    return;
                }
                return;
            }
            PoiBusinessStatisticsPlugin poiBusinessStatisticsPlugin = (PoiBusinessStatisticsPlugin) aObserverS267S0100000_37.l0;
            Object obj2 = poiBusinessStatisticsPlugin.LJI().A.get("quitMobStatus");
            String str10 = null;
            if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                str = "pull";
                poiBusinessStatisticsPlugin.LJI().A.put("quitMobStatus", "pull");
            }
            InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
            PoiBundle poiBundleLJIJJLI = poiBusinessStatisticsPlugin.LJIJJLI();
            if (poiBundleLJIJJLI != null) {
                str2 = poiBundleLJIJJLI.cityCode;
            } else {
                str2 = null;
            }
            if (interfaceC207658167pLJIILL.LIZ(str2)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", "poi_page");
            PoiBundle poiBundleLJIJJLI2 = poiBusinessStatisticsPlugin.LJIJJLI();
            if (poiBundleLJIJJLI2 != null) {
                str10 = poiBundleLJIJJLI2.poiId;
            }
            String str11 = "";
            if (str10 == null) {
                str10 = "";
            }
            c1909230zfq.LJ("poi_id", str10);
            PoiBundle poiBundleLJIJJLI3 = poiBusinessStatisticsPlugin.LJIJJLI();
            if (poiBundleLJIJJLI3 == null || (str4 = poiBundleLJIJJLI3.backendType) == null) {
                str4 = "";
            }
            c1909230zfq.LJ("poi_backend_type", str4);
            c1909230zfq.LJ("poi_device_samecity", str3);
            PoiBundle poiBundleLJIJJLI4 = poiBusinessStatisticsPlugin.LJIJJLI();
            if (poiBundleLJIJJLI4 == null || (str5 = poiBundleLJIJJLI4.serviceType) == null) {
                str5 = "";
            }
            c1909230zfq.LJ("service_type", str5);
            PoiBundle poiBundleLJIJJLI5 = poiBusinessStatisticsPlugin.LJIJJLI();
            if (poiBundleLJIJJLI5 == null || (str6 = poiBundleLJIJJLI5.from) == null) {
                str6 = "";
            }
            c1909230zfq.LJ("poi_enter_page", str6);
            PoiBundle poiBundleLJIJJLI6 = poiBusinessStatisticsPlugin.LJIJJLI();
            if (poiBundleLJIJJLI6 == null || (str7 = poiBundleLJIJJLI6.awemeid) == null) {
                str7 = "";
            }
            c1909230zfq.LJ("group_id", str7);
            PoiBundle poiBundleLJIJJLI7 = poiBusinessStatisticsPlugin.LJIJJLI();
            if (poiBundleLJIJJLI7 == null || (str8 = poiBundleLJIJJLI7.authorId) == null) {
                str8 = "";
            }
            c1909230zfq.LJ("author_id", str8);
            PoiBundle poiBundleLJIJJLI8 = poiBusinessStatisticsPlugin.LJIJJLI();
            if (poiBundleLJIJJLI8 != null && (str9 = poiBundleLJIJJLI8.enterId) != null) {
                str11 = str9;
            }
            c1909230zfq.LJ("poi_enter_id", str11);
            c1909230zfq.LJ("enter_method", str);
            Map<String, String> params = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(params, "params");
            C1015280cPz.LIZJ("quit_poi_detail", params);
            return;
        }
        ((PoiBusinessStatisticsPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL("75");
    }

    public static final void onChanged$154(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        int i;
        C1909880zgt ditoParams = (C1909880zgt) obj;
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin = (PoiMonitorChunkMonitorPlugin) aObserverS267S0100000_37.l0;
        PoiChainDurationMonitor poiChainDurationMonitorLJJIIJZLJL = poiMonitorChunkMonitorPlugin.LJJIIJZLJL(poiMonitorChunkMonitorPlugin.h, poiMonitorChunkMonitorPlugin.LJI().LJIILIIL().LIZIZ, ditoParams.LJFF.LIZ, ditoParams.LIZ);
        PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin2 = (PoiMonitorChunkMonitorPlugin) aObserverS267S0100000_37.l0;
        PoiMonitorChunkMonitorPlugin.o = poiChainDurationMonitorLJJIIJZLJL.LIZ;
        poiMonitorChunkMonitorPlugin2.k = UUID.randomUUID().toString();
        ((ConcurrentHashMap) poiChainDurationMonitorLJJIIJZLJL.LJ).put("activity_create", String.valueOf(ditoParams.LJFF.LIZJ));
        ((ConcurrentHashMap) poiChainDurationMonitorLJJIIJZLJL.LJ).put("lynxview_preload", String.valueOf(ditoParams.LJFF.LJ));
        PoiBundle poiBundleLJIJJLI = ((PoiMonitorChunkMonitorPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
        if (poiBundleLJIJJLI == null || (str = poiBundleLJIJJLI.bizCode) == null) {
            str = "";
        }
        poiChainDurationMonitorLJJIIJZLJL.LJII("biz_code", str);
        PoiBundle poiBundleLJIJJLI2 = ((PoiMonitorChunkMonitorPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
        if (poiBundleLJIJJLI2 != null) {
            i = poiBundleLJIJJLI2.routerMode;
        } else {
            i = PoiRouterExtra.DEFAULT.routerMode;
        }
        poiChainDurationMonitorLJJIIJZLJL.LJII("router_mode", String.valueOf(i));
        PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin3 = (PoiMonitorChunkMonitorPlugin) aObserverS267S0100000_37.l0;
        poiMonitorChunkMonitorPlugin3.j.put(poiMonitorChunkMonitorPlugin3.h, poiChainDurationMonitorLJJIIJZLJL);
    }

    public static final void onChanged$161(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        Map<String, Object> data;
        List<String> list;
        ArrayList arrayList;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoPageInfo ditoPageInfo = (DitoPageInfo) C1908940zfN.LIZ(it, DitoPageInfo.class);
        if (ditoPageInfo != null && (data = ditoPageInfo.getData()) != null && Intrinsics.areEqual(data.get("end_chunk_for_FMP"), Boolean.TRUE)) {
            PoiChainDurationMonitor poiChainDurationMonitor = ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).d;
            if (poiChainDurationMonitor != null) {
                C1906330zbA.LJ(poiChainDurationMonitor);
            }
            CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayListLJIIJJI = ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).LJI().LJIIJJI("body");
            ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).u = new ArrayList();
            if (C1906310zb8.LIZJ == null) {
                List list2 = (List) HostServiceUtilsKt.LJIJJ().LIZJ("poi_wake_up_ignore_cards", List.class, C1906310zb8.LIZ);
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        if (obj2 instanceof String) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                C1906310zb8.LIZJ = arrayList;
            }
            List<String> list3 = C1906310zb8.LIZJ;
            if (list3 == null) {
                list3 = C1906310zb8.LIZ;
            }
            PoiPerfFmpPlugin poiPerfFmpPlugin = (PoiPerfFmpPlugin) aObserverS267S0100000_37.l0;
            Iterator<BaseDitoModel<?>> it2 = copyOnWriteArrayListLJIIJJI.iterator();
            while (it2.hasNext()) {
                BaseDitoModel<?> next = it2.next();
                DitoNode ditoNode = next.LIZIZ.LIZ;
                if (ditoNode == null || !ditoNode.isInflateViewStubAfterFmp()) {
                    if (!Intrinsics.areEqual(((LinkedHashMap) next.LJ).get("fmp_invalid_tag"), Boolean.TRUE) && !list3.contains(next.LIZIZ.LIZIZ) && (list = poiPerfFmpPlugin.u) != null) {
                        ((ArrayList) list).add(next.LIZIZ.LIZIZ);
                    }
                }
            }
        }
    }

    public static final void onChanged$162(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        String str;
        String str2;
        String str3;
        String str4;
        C1913900znN c1913900znN;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiPerfFmpPlugin poiPerfFmpPlugin = (PoiPerfFmpPlugin) aObserverS267S0100000_37.l0;
        PoiChainDurationMonitor poiChainDurationMonitor = poiPerfFmpPlugin.d;
        if (poiChainDurationMonitor != null) {
            DitoPoiApi.LJFF = poiChainDurationMonitor.LIZ;
            PoiBundle poiBundleLJJIIZ = poiPerfFmpPlugin.LJJIIZ();
            if (poiBundleLJJIIZ != null) {
                str = poiBundleLJJIIZ.from;
            } else {
                str = null;
            }
            String str7 = "";
            if (str == null) {
                str = "";
            }
            C1906330zbA.LJIIJJI(poiChainDurationMonitor, "enter_from", str);
            PoiBundle poiBundleLJJIIZ2 = poiPerfFmpPlugin.LJJIIZ();
            if (poiBundleLJJIIZ2 == null || (str2 = poiBundleLJJIIZ2.enterMethod) == null) {
                str2 = "";
            }
            C1906330zbA.LJIIJJI(poiChainDurationMonitor, "enter_method", str2);
            PoiBundle poiBundleLJJIIZ3 = poiPerfFmpPlugin.LJJIIZ();
            if (poiBundleLJJIIZ3 == null || (str3 = poiBundleLJJIIZ3.poiId) == null) {
                str3 = "";
            }
            C1906330zbA.LJIIJJI(poiChainDurationMonitor, "poi_id", str3);
            C1906330zbA.LJIIJJI(poiChainDurationMonitor, "is_location_permission_open", String.valueOf(((Boolean) poiPerfFmpPlugin.p.getValue()).booleanValue()));
            PoiBundle poiBundleLJJIIZ4 = poiPerfFmpPlugin.LJJIIZ();
            if (poiBundleLJJIIZ4 == null || (str4 = poiBundleLJJIIZ4.sessionId) == null) {
                str4 = "";
            }
            C1906330zbA.LJIIJJI(poiChainDurationMonitor, "dito_trace_session_id", str4);
            Object obj = poiPerfFmpPlugin.LJI().A.get("PoiDetailNewPageParams");
            if (obj instanceof C1913900znN) {
                c1913900znN = (C1913900znN) obj;
            } else {
                c1913900znN = null;
            }
            if (c1913900znN != null && c1913900znN.LIZ()) {
                str5 = "full";
            } else {
                str5 = "75";
            }
            C1906330zbA.LJIIJJI(poiChainDurationMonitor, "page_style", str5);
            PoiBundle poiBundleLJJIIZ5 = poiPerfFmpPlugin.LJJIIZ();
            if (poiBundleLJJIIZ5 != null && (str6 = poiBundleLJJIIZ5.bizCode) != null) {
                str7 = str6;
            }
            C1906330zbA.LJIIJJI(poiChainDurationMonitor, "biz_code", str7);
            C1906330zbA.LJIIJJI(poiChainDurationMonitor, "is_poi_first_open", String.valueOf(PoiPerfFmpPlugin.x ? 1 : 0));
            PoiBundle poiBundleLJJIIZ6 = poiPerfFmpPlugin.LJJIIZ();
            if (poiBundleLJJIIZ6 != null && poiBundleLJJIIZ6.shouldOpenGoodsDetailAuto()) {
                C1906330zbA.LJIIJJI(poiChainDurationMonitor, "is_auto_mv_delay_poi", String.valueOf(C1906630zbe.LIZ()));
            }
            PoiPerfFmpPlugin.x = false;
        }
    }

    public static final void onChanged$164(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        long jElapsedRealtime;
        JSONObject jSONObject = (JSONObject) obj;
        PoiChainDurationMonitor poiChainDurationMonitor = ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).d;
        if (poiChainDurationMonitor != null) {
            String strOptString = jSONObject.optString("viewTag", "");
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            Long l = (Long) ((LinkedHashMap) ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).l).get(strOptString);
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            String strOptString2 = jSONObject.optString("isSuccess", ProfileManager.VERSION);
            String strOptString3 = jSONObject.optString("bundleName", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "it.optString(\"bundleName\", \"\")");
            C1906330zbA.LIZLLL(poiChainDurationMonitor, strOptString, ProfileManager.VERSION, jElapsedRealtime2 - jElapsedRealtime, strOptString2, strOptString3, jSONObject.optLong("geckoId", 0L), "lynx", MapsKt__MapsKt.hashMapOf(TuplesKt.to("dataSize", String.valueOf(jSONObject.optLong("dataSize", 0L))), TuplesKt.to("lynxPreload", String.valueOf(jSONObject.optBoolean("lynxPreload", false))), TuplesKt.to("lynxPrecreate", String.valueOf(jSONObject.optBoolean("lynxPrecreate", false))), TuplesKt.to("lynxPredecode", String.valueOf(jSONObject.optBoolean("lynxPredecode", false))), TuplesKt.to("lynxCodecache", String.valueOf(jSONObject.optBoolean("lynxCodecache", false))), TuplesKt.to("resFrom", jSONObject.optString("resFrom", "")), TuplesKt.to("channelName", jSONObject.optString("channelName", "")), TuplesKt.to("sizeChangeCount", String.valueOf(jSONObject.optLong("sizeChangeCount", 0L)))));
        }
    }

    public static final void onChanged$171(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String pageKey;
        String string;
        DitoPageInfo ditoPageInfo;
        Map<String, Object> globalTrackParams;
        Object obj2;
        String str;
        PoiDetail poiDetail;
        PoiStruct poiStruct;
        C1908940zfN it = (C1908940zfN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            PoiPerfFmpPlugin poiPerfFmpPlugin = (PoiPerfFmpPlugin) aObserverS267S0100000_37.l0;
            PoiChainDurationMonitor poiChainDurationMonitor = poiPerfFmpPlugin.d;
            if (poiChainDurationMonitor != null) {
                Object obj3 = poiPerfFmpPlugin.LJI().A.get("poi_detail");
                String backendTypeCode = null;
                if ((obj3 instanceof PoiDetail) && (poiDetail = (PoiDetail) obj3) != null && (poiStruct = poiDetail.poiStruct) != null) {
                    backendTypeCode = poiStruct.getBackendTypeCode();
                }
                String str2 = "";
                if (backendTypeCode == null) {
                    backendTypeCode = "";
                }
                C1906330zbA.LJIIJJI(poiChainDurationMonitor, "poi_backend_type", backendTypeCode);
                DitoPageInfo ditoPageInfo2 = poiPerfFmpPlugin.LJI().f;
                if (ditoPageInfo2 == null || (pageKey = ditoPageInfo2.getPageKey()) == null) {
                    pageKey = "";
                }
                C1906330zbA.LJIIJJI(poiChainDurationMonitor, "sub_page", pageKey);
                PoiBundle poiBundleLJJIIZ = poiPerfFmpPlugin.LJJIIZ();
                if (poiBundleLJJIIZ != null && (str = poiBundleLJJIIZ.bizCode) != null) {
                    str2 = str;
                }
                C1906330zbA.LJIIJJI(poiChainDurationMonitor, "biz_code", str2);
                C1908940zfN value = poiPerfFmpPlugin.LJ().LJJ().getValue();
                if (value == null || (ditoPageInfo = (DitoPageInfo) C1908940zfN.LIZ(value, DitoPageInfo.class)) == null || (globalTrackParams = ditoPageInfo.getGlobalTrackParams()) == null || (obj2 = globalTrackParams.get("is_customized")) == null || (string = obj2.toString()) == null) {
                    string = "0";
                }
                C1906330zbA.LJIIJJI(poiChainDurationMonitor, "is_customized", string);
            }
            ((ArrayList) ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).v).clear();
        }
    }

    public static final void onChanged$174(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1906780zbt c1906780zbt;
        String str;
        String subType;
        String str2 = null;
        if ((obj instanceof C1906780zbt) && (c1906780zbt = (C1906780zbt) obj) != null) {
            com.ss.android.ugc.aweme.dito.performance.DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (com.ss.android.ugc.aweme.dito.performance.DitoComponentPerformancePlugin) aObserverS267S0100000_37.l0;
            if (!c1906780zbt.LIZ.LJJJ()) {
                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("==> info.view no meaningfulSize,");
                com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel model = c1906780zbt.LIZ.getModel();
                if (model != null) {
                    str2 = model.LIZIZ.LIZIZ;
                }
                sb.append(str2);
                c1916670zrq.d("DitoPerformance", StringBuilderCache.release(sb));
                return;
            }
            C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("==>fmp ");
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel model2 = c1906780zbt.LIZ.getModel();
            if (model2 != null) {
                str = model2.LIZIZ.LIZIZ;
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append(",sizeStable:");
            sb2.append(c1906780zbt.LIZIZ);
            sb2.append(",positionStable:");
            sb2.append(c1906780zbt.LIZJ);
            c1916670zrq2.d("DitoPerformance", StringBuilderCache.release(sb2));
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel model3 = c1906780zbt.LIZ.getModel();
            if (model3 == null) {
                return;
            }
            if (!ditoComponentPerformancePlugin.c.containsKey(C1915790zqQ.LJFF(model3)) && !c1906780zbt.LIZIZ) {
                return;
            }
            String strLJFF = C1915790zqQ.LJFF(model3);
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode ditoNode = model3.LIZIZ.LIZ;
            if (ditoNode != null) {
                subType = ditoNode.getSubType();
            } else {
                subType = null;
            }
            C1916030zqo c1916030zqoLJII = ditoComponentPerformancePlugin.LJII(strLJFF, subType, null);
            long jCurrentTimeMillis = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - c1906780zbt.LIZLLL);
            if (!c1906780zbt.LIZIZ) {
                c1916030zqoLJII.LJIIJJI(null);
            } else if (c1916030zqoLJII.LIZJ() == null) {
                c1916030zqoLJII.LJIIJJI(Long.valueOf(jCurrentTimeMillis));
                model3.LJFF.LJFF = c1906780zbt.LIZ.getHeight();
            }
            if (c1906780zbt.LIZIZ && c1906780zbt.LIZJ) {
                if (c1916030zqoLJII.LIZIZ() != null) {
                    return;
                }
                c1916030zqoLJII.LJIIIIZZ(Long.valueOf(jCurrentTimeMillis));
                return;
            }
            c1916030zqoLJII.LJIIIIZZ(null);
        }
    }

    public static final void onChanged$22(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoPage ditoPage;
        final C1915600zq7 c1915600zq7;
        List listLIZ;
        Object objCreateFailure;
        List<String> listLIZ2;
        List<String> listLIZIZ;
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((Intrinsics.areEqual(it.LIZ, "DATA_REFRESH") || Intrinsics.areEqual(it.LIZ, "DATA_UPDATE")) && !((DitoImagePrefetchPlugin) aObserverS267S0100000_37.l0).f && (ditoPage = it.LIZIZ) != null) {
            final DitoImagePrefetchPlugin ditoImagePrefetchPlugin = (DitoImagePrefetchPlugin) aObserverS267S0100000_37.l0;
            C1915670zqE c1915670zqE = ditoImagePrefetchPlugin.d;
            DitoViewModel viewModel = ditoImagePrefetchPlugin.LJI();
            c1915670zqE.getClass();
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            C1915600zq7 c1915600zq7LIZLLL = C1915230zpW.LIZLLL(viewModel.d);
            if (c1915600zq7LIZLLL != null && c1915600zq7LIZLLL.LIZJ() && (listLIZIZ = c1915600zq7LIZLLL.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                Regex regex = C1915670zqE.LIZ;
                c1915600zq7 = new C1915600zq7(true, C1915740zqL.LIZ(ditoPage, c1915600zq7LIZLLL.LIZIZ()), c1915600zq7LIZLLL.LIZ());
            } else {
                c1915600zq7 = null;
            }
            C1915670zqE c1915670zqE2 = ditoImagePrefetchPlugin.d;
            DitoViewModel viewModel2 = ditoImagePrefetchPlugin.LJI();
            c1915670zqE2.getClass();
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
            String page = viewModel2.d;
            C1915240zpX c1915240zpX = new PoiLynxOptExperiment<C032G>() { // from class: X.0zpX
                @Override // com.bytedance.locallife.dito.common.experiment.PoiLynxOptExperiment
                public final String LIZJ() {
                    return "poi_dito_image_prefetch";
                }
            };
            Intrinsics.checkNotNullParameter(page, "page");
            C032G c032gLIZIZ = new PoiLynxOptExperiment<C032G>() { // from class: X.0zpX
                @Override // com.bytedance.locallife.dito.common.experiment.PoiLynxOptExperiment
                public final String LIZJ() {
                    return "poi_dito_image_prefetch";
                }
            }.LIZIZ(page, null);
            if (c032gLIZIZ != null && (listLIZ2 = c032gLIZIZ.LIZ()) != null) {
                Regex regex2 = C1915670zqE.LIZ;
                listLIZ = C1915740zqL.LIZ(ditoPage, listLIZ2);
            } else {
                listLIZ = null;
            }
            if (c1915600zq7 != null && c1915600zq7.LIZJ()) {
                if (c1915600zq7.LIZ()) {
                    ditoImagePrefetchPlugin.e = TTExecutors.getIOThreadPool().submit(new Runnable() { // from class: X.0zqC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DitoImagePrefetchPlugin ditoImagePrefetchPlugin2 = ditoImagePrefetchPlugin;
                            ditoImagePrefetchPlugin2.e = null;
                            ditoImagePrefetchPlugin2.LJIJI(c1915600zq7);
                        }
                    });
                } else {
                    ditoImagePrefetchPlugin.LJIJI(c1915600zq7);
                }
            }
            if (listLIZ != null) {
                Iterator it2 = listLIZ.iterator();
                while (it2.hasNext()) {
                    try {
                        objCreateFailure = ImageRequest.fromUri((String) it2.next());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.plu.DitoImagePrefetchPlugin$onFragmentCreate$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    ImageRequest imageRequest = (ImageRequest) objCreateFailure;
                    if (imageRequest != null) {
                        Fresco.getImagePipeline().prefetchToDiskCache(imageRequest, null);
                    }
                }
            }
        }
    }

    public static final void onChanged$27(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        final C1910330zhc c1910330zhc;
        DitoNode ditoNode;
        Map<String, Object> btmParams;
        final Map mutableMap;
        final String str;
        String str2;
        final C1909570zgO componentLifeData = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(componentLifeData, "componentLifeData");
        BaseDitoModel<?> baseDitoModel = componentLifeData.LIZIZ;
        String str3 = null;
        if (baseDitoModel != null) {
            c1910330zhc = baseDitoModel.LIZIZ;
        } else {
            c1910330zhc = null;
        }
        DitoBtmV2Plugin ditoBtmV2Plugin = (DitoBtmV2Plugin) aObserverS267S0100000_37.l0;
        if (ditoBtmV2Plugin.g) {
            Set set = (Set) ditoBtmV2Plugin.h.getValue();
            if (c1910330zhc != null) {
                str2 = c1910330zhc.LIZIZ;
            } else {
                str2 = null;
            }
            if (CollectionsKt___CollectionsKt.contains(set, str2)) {
                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("componentShow has upload, nodeTag:");
                if (c1910330zhc != null) {
                    str3 = c1910330zhc.LIZIZ;
                }
                sb.append(str3);
                c1916390zrO.i("DitoBtmV2Plugin", StringBuilderCache.release(sb));
                return;
            }
        }
        if (c1910330zhc != null && (ditoNode = c1910330zhc.LIZ) != null && (btmParams = ditoNode.getBtmParams()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(btmParams)) != null) {
            Object obj2 = mutableMap.get("btm");
            if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                final BaseDitoView<?> baseDitoView = componentLifeData.LIZ;
                final DitoBtmV2Plugin ditoBtmV2Plugin2 = (DitoBtmV2Plugin) aObserverS267S0100000_37.l0;
                OneShotPreDrawListener.add(baseDitoView, new Runnable() { // from class: X.0zo9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        if (ditoBtmV2Plugin2.e) {
                            BaseDitoView<?> baseDitoView2 = componentLifeData.LIZ;
                            if (baseDitoView2.getWidth() <= 0 || baseDitoView2.getHeight() <= 0) {
                                C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("componentShow not has MeaningfulSize :nodeTag:");
                                sb2.append(c1910330zhc.LIZIZ);
                                c1916390zrO2.w("DitoBtmV2Plugin", StringBuilderCache.release(sb2));
                                ditoBtmV2Plugin2.LJIJJ(componentLifeData.LIZ, mutableMap, str, c1910330zhc, System.currentTimeMillis());
                                return;
                            }
                        }
                        ditoBtmV2Plugin2.LJIJI(mutableMap, str, c1910330zhc);
                    }
                });
                return;
            } else {
                C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("componentShow not config btm, nodeTag:");
                sb2.append(c1910330zhc.LIZIZ);
                c1916390zrO2.w("DitoBtmV2Plugin", StringBuilderCache.release(sb2));
                return;
            }
        }
        C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("componentShow not config btm, nodeTag:");
        if (c1910330zhc != null) {
            str3 = c1910330zhc.LIZIZ;
        }
        sb3.append(str3);
        c1916390zrO3.i("DitoBtmV2Plugin", StringBuilderCache.release(sb3));
    }

    public static final void onChanged$29(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1908790zf8 model;
        DitoPageStatusData ditoPageStatusDataLIZJ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iIntValue = ((Number) it.getFirst()).intValue();
        DmtStatusView dmtStatusView = null;
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        DmtStatusView dmtStatusView2 = ((C1917480zt9) aObserverS267S0100000_37.l0).y;
                        if (dmtStatusView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("status_view");
                        } else {
                            dmtStatusView = dmtStatusView2;
                        }
                        dmtStatusView.showEmpty();
                    }
                } else {
                    DmtStatusView dmtStatusView3 = ((C1917480zt9) aObserverS267S0100000_37.l0).y;
                    if (dmtStatusView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status_view");
                    } else {
                        dmtStatusView = dmtStatusView3;
                    }
                    dmtStatusView.showError();
                }
            } else {
                DmtStatusView dmtStatusView4 = ((C1917480zt9) aObserverS267S0100000_37.l0).y;
                if (dmtStatusView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status_view");
                } else {
                    dmtStatusView = dmtStatusView4;
                }
                dmtStatusView.reset();
            }
        } else {
            DmtStatusView dmtStatusView5 = ((C1917480zt9) aObserverS267S0100000_37.l0).y;
            if (dmtStatusView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_view");
            } else {
                dmtStatusView = dmtStatusView5;
            }
            dmtStatusView.showLoading();
            Dito dito = Dito.LIZ;
            InterfaceC1007180cCv interfaceC1007180cCvLJIIL = C1912680zlP.LJIIL();
            if (interfaceC1007180cCvLJIIL != null) {
                ((C1917500ztB) interfaceC1007180cCvLJIIL).LJFF(((C1917480zt9) aObserverS267S0100000_37.l0).x);
            }
            InterfaceC1007180cCv interfaceC1007180cCvLJIIL2 = C1912680zlP.LJIIL();
            if (interfaceC1007180cCvLJIIL2 != null) {
                if (((C1917500ztB) interfaceC1007180cCvLJIIL2).LJ(((C1917480zt9) aObserverS267S0100000_37.l0).x)) {
                    C1917480zt9 c1917480zt9 = (C1917480zt9) aObserverS267S0100000_37.l0;
                    if (c1917480zt9.z != 0 && (model = c1917480zt9.getModel()) != null && (ditoPageStatusDataLIZJ = model.LIZJ()) != null && ditoPageStatusDataLIZJ.getNeedMob() && (interfaceC1293750jf8LJII = C1912680zlP.LJII()) != null) {
                        ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("life_slogan_show", C1917460zt7.LIZLLL(((C1917480zt9) aObserverS267S0100000_37.l0).getDitoViewModel()));
                    }
                }
            }
        }
        ((C1917480zt9) aObserverS267S0100000_37.l0).z = ((Number) it.getFirst()).intValue();
    }

    public static final void onChanged$35(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoFragment ditoFragment;
        RecyclerView recyclerView;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView2 = ((DitoFragment) aObserverS267S0100000_37.l0).l;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        RecyclerView recyclerView3 = ((DitoFragment) aObserverS267S0100000_37.l0).l;
        if ((recyclerView3 == null || recyclerView3.getLayoutManager() == null) && (recyclerView = (ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0).l) != null) {
            DitoLayoutManager ditoLayoutManager = new DitoLayoutManager(ditoFragment.eW(), 1);
            ditoLayoutManager.setGapStrategy(0);
            recyclerView.setLayoutManager(ditoLayoutManager);
        }
        List<BaseDitoModel<?>> arrayList = (List) it.getFirst();
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (((DitoFragment) aObserverS267S0100000_37.l0).eW().LJIIL().LJIILIIL) {
            C1910400zhj c1910400zhjKV = ((DitoFragment) aObserverS267S0100000_37.l0).KV();
            c1910400zhjKV.getClass();
            ((ArrayList) c1910400zhjKV.c).clear();
            ((ArrayList) c1910400zhjKV.c).addAll(arrayList);
            c1910400zhjKV.notifyDataSetChanged();
            ((DitoFragment) aObserverS267S0100000_37.l0).PV().LJLL().setValue(arrayList);
            if (it.getSecond() == null) {
                ((DitoFragment) aObserverS267S0100000_37.l0).getClass();
                return;
            }
            return;
        }
        DitoFragment ditoFragment2 = (DitoFragment) aObserverS267S0100000_37.l0;
        ditoFragment2.EW(new ALambdaS311S0300000_37(ditoFragment2, (DitoFragment) arrayList, (List<BaseDitoModel<?>>) it, (Pair<? extends List<BaseDitoModel<?>>, ? extends List<DitoUpdateData>>) 14));
    }

    public static final void onChanged$4(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoNode ditoNode;
        String str;
        String subType;
        Map linkedHashMap;
        BaseDitoModel<?> baseDitoModel;
        C1910330zhc c1910330zhc;
        C1910330zhc c1910330zhc2;
        C1909570zgO it = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseDitoModel<?> baseDitoModel2 = it.LIZIZ;
        if (baseDitoModel2 != null && (ditoNode = baseDitoModel2.LIZIZ.LIZ) != null) {
            Map<String, String> template = ditoNode.getTemplate();
            if (template != null) {
                str = template.get("url");
            } else {
                str = null;
            }
            if (ditoNode.getCustomTag() != null) {
                subType = ditoNode.getCustomTag();
            } else if (str != null && str.length() != 0) {
                try {
                    subType = String.valueOf(Uri.parse(str).getQueryParameter("bundle"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.biz.plu.AbsDitoFmpPlugin$register$5", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    C1916390zrO.LIZ.e("AbsDitoFmpPlugin", "failed to parse url, " + th);
                    subType = null;
                }
            } else {
                subType = ditoNode.getSubType();
            }
            if (Intrinsics.areEqual(subType, "null") && (baseDitoModel = it.LIZIZ) != null && (c1910330zhc = baseDitoModel.LIZIZ) != null && c1910330zhc.LIZIZ != null) {
                if (baseDitoModel != null && (c1910330zhc2 = baseDitoModel.LIZIZ) != null) {
                    subType = c1910330zhc2.LIZIZ;
                } else {
                    subType = null;
                }
            }
            PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).d;
            if (poiChainDurationMonitor != null && subType != null) {
                Object obj2 = poiChainDurationMonitor.LIZLLL.get("card_tags");
                if (!TypeIntrinsics.isMutableMap(obj2) || (linkedHashMap = (Map) obj2) == null) {
                    linkedHashMap = new LinkedHashMap();
                    poiChainDurationMonitor.LIZLLL.put("card_tags", linkedHashMap);
                }
                linkedHashMap.put(subType, Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$44(Y.AObserverS267S0100000_37 r5, java.lang.Object r6) {
        /*
            java.lang.Number r6 = (java.lang.Number) r6
            int r4 = r6.intValue()
            java.lang.Object r0 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r0 = (com.bytedance.locallife.dito.core.DitoFragment) r0
            androidx.recyclerview.widget.RecyclerView r1 = r0.l
            if (r1 == 0) goto L89
            X.0zh1 r0 = r0.F
            r0.getClass()
            r0.LIZLLL = r4
            r0.LIZ(r1)
            java.lang.Object r0 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r0 = (com.bytedance.locallife.dito.core.DitoFragment) r0
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r0.PV()
            X.0zqe r0 = r0.LJJJI()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r3 = 0
            if (r0 != 0) goto L31
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
        L31:
            int r1 = r0.intValue()
            if (r1 <= 0) goto L65
            if (r4 < r1) goto L8a
            java.lang.Object r2 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r2 = (com.bytedance.locallife.dito.core.DitoFragment) r2
            boolean r0 = r2.p
            if (r0 != 0) goto L8a
            r1 = 1
            r2.p = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r2.OV()
            if (r0 == 0) goto L4d
            r0.setEnabled(r1)
        L4d:
            java.lang.Object r0 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r0 = (com.bytedance.locallife.dito.core.DitoFragment) r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r0.OV()
            if (r4 == 0) goto L65
            Y.ACListenerS42S0100000_4 r2 = new Y.ACListenerS42S0100000_4
            java.lang.Object r1 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r1 = (com.bytedance.locallife.dito.core.DitoFragment) r1
            r0 = 95
            r2.<init>(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r4, r2)
        L65:
            java.lang.Object r0 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r0 = (com.bytedance.locallife.dito.core.DitoFragment) r0
            com.bytedance.locallife.dito.interact.AbstractInteractBehavior r2 = r0.gW()
            boolean r0 = r2 instanceof com.bytedance.locallife.dito.interact.CustomBottomBehavior
            r1 = 0
            if (r0 == 0) goto L78
            com.bytedance.locallife.dito.interact.CustomBottomBehavior r2 = (com.bytedance.locallife.dito.interact.CustomBottomBehavior) r2
            if (r2 == 0) goto L78
            com.bytedance.locallife.dito.interact.HeadUnfoldState r1 = r2.B
        L78:
            com.bytedance.locallife.dito.interact.HeadUnfoldState r0 = com.bytedance.locallife.dito.interact.HeadUnfoldState.STATE_HEAD_UNFOLD
            if (r1 != r0) goto L89
            java.lang.Object r0 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r0 = (com.bytedance.locallife.dito.core.DitoFragment) r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.OV()
            if (r0 == 0) goto L89
            r0.setClickable(r3)
        L89:
            return
        L8a:
            if (r4 >= r1) goto L65
            java.lang.Object r1 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r1 = (com.bytedance.locallife.dito.core.DitoFragment) r1
            boolean r0 = r1.p
            if (r0 == 0) goto L65
            r1.p = r3
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r1.OV()
            if (r0 == 0) goto L9f
            r0.setClickable(r3)
        L9f:
            java.lang.Object r0 = r5.l0
            com.bytedance.locallife.dito.core.DitoFragment r0 = (com.bytedance.locallife.dito.core.DitoFragment) r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.OV()
            if (r0 == 0) goto L65
            r0.setEnabled(r3)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS267S0100000_37.onChanged$44(Y.AObserverS267S0100000_37, java.lang.Object):void");
    }

    public static final void onChanged$47(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        Object objCreateFailure;
        RecyclerView recyclerView;
        C1910300zhZ it = (C1910300zhZ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1910290zhY) {
            DitoFragment ditoFragment = (DitoFragment) aObserverS267S0100000_37.l0;
            Op op = it.LIZ;
            C1910290zhY c1910290zhY = (C1910290zhY) it;
            int i = c1910290zhY.LIZJ;
            List<BaseDitoModel<?>> list = c1910290zhY.LIZLLL;
            ditoFragment.getClass();
            Intrinsics.checkNotNullParameter(op, "op");
            try {
                if (C0UMD.LIZ[op.ordinal()] == 1) {
                    if (list != null) {
                        CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayListLJIIJJI = ditoFragment.eW().LJIIJJI("body");
                        copyOnWriteArrayListLJIIJJI.addAll(i, list);
                        RecyclerView recyclerView2 = ditoFragment.l;
                        if (recyclerView2 != null) {
                            recyclerView2.setVisibility(0);
                        }
                        RecyclerView recyclerView3 = ditoFragment.l;
                        if ((recyclerView3 == null || recyclerView3.getLayoutManager() == null) && (recyclerView = ditoFragment.l) != null) {
                            DitoLayoutManager ditoLayoutManager = new DitoLayoutManager(ditoFragment.eW(), 1);
                            ditoLayoutManager.setGapStrategy(0);
                            recyclerView.setLayoutManager(ditoLayoutManager);
                        }
                        if (ditoFragment.eW().LJIIL().LJIILIIL) {
                            ditoFragment.KV().LLLLIL(copyOnWriteArrayListLJIIJJI);
                            ditoFragment.KV().notifyItemRangeChanged(i, list.size());
                            ditoFragment.PV().LJLL().setValue(copyOnWriteArrayListLJIIJJI);
                        } else {
                            ditoFragment.EW(new ALambdaS71S0301000_37(ditoFragment, (DitoFragment) copyOnWriteArrayListLJIIJJI, (CopyOnWriteArrayList<BaseDitoModel<?>>) i, (int) list, (List<? extends BaseDitoModel<?>>) 3));
                        }
                    } else {
                        return;
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.co.dit19", "ubo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1912220zkf.LJIIJ(ditoFragment.eW(), BODY_UPDATE_ERROR.LIZ, Log.getStackTraceString(thM1869exceptionOrNullimpl), new LinkedHashMap(), thM1869exceptionOrNullimpl, null);
            }
        }
    }

    public static final void onChanged$53(AObserverS267S0100000_37 aObserverS267S0100000_37, Object it) {
        List<C1910330zhc> list;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1909980zh3) aObserverS267S0100000_37.l0).LIZIZ.clear();
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) ((C1909980zh3) aObserverS267S0100000_37.l0).LIZ.p).get("root");
        if (c1910330zhc != null) {
            ArrayList arrayList = new ArrayList();
            c1910330zhc.LJIILL(arrayList);
            C1909980zh3 c1909980zh3 = (C1909980zh3) aObserverS267S0100000_37.l0;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1910330zhc c1910330zhc2 = (C1910330zhc) it2.next();
                C1910330zhc c1910330zhc3 = c1910330zhc2.LIZJ;
                if (c1910330zhc3 != null && (list = c1910330zhc3.LIZLLL) != null && list.size() == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dito_empty_space_view");
                    sb.append(c1910330zhc2.LIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    DitoNode ditoNode = new DitoNode("component", "dito_empty_space_view", true, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null);
                    if (!c1909980zh3.LIZ.p.containsKey(strRelease)) {
                        C1912220zkf.LJII(c1909980zh3.LIZ, strRelease, ditoNode, c1910330zhc2.LIZJ.LIZIZ);
                    }
                }
                c1909980zh3.LIZIZ.add(c1910330zhc2.LIZIZ);
            }
        }
    }

    public static final void onChanged$60(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1909860zgr it = (C1909860zgr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取");
        sb.append(it.LIZ);
        sb.append(" 下的缓存数据");
        c1916390zrO.i("dito_log", StringBuilderCache.release(sb));
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) ((DitoViewModel) aObserverS267S0100000_37.l0).H).get(it.LIZ);
        if (c1910330zhc == null) {
            it.LIZIZ.invoke(null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C1910330zhc.LIZJ(linkedHashMap2, linkedHashMap, c1910330zhc);
        it.LIZIZ.invoke(new DitoPage(new DitoPageInfo("", "", "", "", "", "", "", UUID.randomUUID().toString(), "update", null, null, new LinkedHashMap(), new LinkedHashMap(), null, null, "", null, null, null, null), linkedHashMap2, linkedHashMap));
    }

    public static final void onChanged$62(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1906610zbc c1906610zbc;
        String str;
        String subType;
        String str2 = null;
        if ((obj instanceof C1906610zbc) && (c1906610zbc = (C1906610zbc) obj) != null) {
            DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) aObserverS267S0100000_37.l0;
            if (!c1906610zbc.LIZ.LJJIJIIJIL()) {
                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("==> info.view no meaningfulSize,");
                BaseDitoModel model = c1906610zbc.LIZ.getModel();
                if (model != null) {
                    str2 = model.LIZIZ.LIZIZ;
                }
                sb.append(str2);
                c1916390zrO.d("DitoPerformance", StringBuilderCache.release(sb));
                return;
            }
            C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("==>fmp ");
            BaseDitoModel model2 = c1906610zbc.LIZ.getModel();
            if (model2 != null) {
                str = model2.LIZIZ.LIZIZ;
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append(",sizeStable:");
            sb2.append(c1906610zbc.LIZIZ);
            sb2.append(",positionStable:");
            sb2.append(c1906610zbc.LIZJ);
            c1916390zrO2.d("DitoPerformance", StringBuilderCache.release(sb2));
            BaseDitoModel model3 = c1906610zbc.LIZ.getModel();
            if (model3 == null) {
                return;
            }
            if (!ditoComponentPerformancePlugin.c.containsKey(C1915800zqR.LJFF(model3)) && !c1906610zbc.LIZIZ) {
                return;
            }
            String strLJFF = C1915800zqR.LJFF(model3);
            DitoNode ditoNode = model3.LIZIZ.LIZ;
            if (ditoNode != null) {
                subType = ditoNode.getSubType();
            } else {
                subType = null;
            }
            C1916020zqn c1916020zqnLJII = ditoComponentPerformancePlugin.LJII(strLJFF, subType, null);
            long jCurrentTimeMillis = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - c1906610zbc.LJ);
            if (!c1906610zbc.LIZIZ) {
                c1916020zqnLJII.LJIIJJI(null);
            } else if (c1916020zqnLJII.LIZJ() == null) {
                c1916020zqnLJII.LJIIJJI(Long.valueOf(jCurrentTimeMillis));
                model3.LJI.LJFF = c1906610zbc.LIZ.getHeight();
            }
            if (c1906610zbc.LIZIZ && c1906610zbc.LIZJ) {
                if (c1916020zqnLJII.LIZIZ() != null) {
                    return;
                }
                c1916020zqnLJII.LJIIIIZZ(Long.valueOf(jCurrentTimeMillis));
                return;
            }
            c1916020zqnLJII.LJIIIIZZ(null);
        }
    }

    public static final void onChanged$73(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        C1913680zn1 c1913680zn1PutIfAbsent;
        C1913500zmj it = (C1913500zmj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoComponentStaticsPlugin ditoComponentStaticsPlugin = (DitoComponentStaticsPlugin) aObserverS267S0100000_37.l0;
        ditoComponentStaticsPlugin.getClass();
        InterfaceC1913580zmr interfaceC1913580zmr = it.LIZ;
        if ((interfaceC1913580zmr instanceof DATA_PROVIDER_NOT_REGISTER) || Intrinsics.areEqual(interfaceC1913580zmr, DITO_VIEW_NULL.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, DATA_GSON_PARSE_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, DATA_COMPONENT_DATA_EMPTY.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, DITO_VIEW_HAS_PARENT.LIZ)) {
            String str = it.LIZJ.get("node_sub_type");
            String str2 = it.LIZJ.get("node_tag");
            if (str2 != null && str2.length() != 0) {
                ConcurrentHashMap<String, C1913680zn1> concurrentHashMap = ditoComponentStaticsPlugin.d;
                C1913680zn1 c1913680zn1 = concurrentHashMap.get(str2);
                if (c1913680zn1 == null && (c1913680zn1PutIfAbsent = concurrentHashMap.putIfAbsent(str2, (c1913680zn1 = new C1913680zn1()))) != null) {
                    c1913680zn1 = c1913680zn1PutIfAbsent;
                }
                C1913680zn1 c1913680zn12 = c1913680zn1;
                c1913680zn12.LIZJ = str2;
                c1913680zn12.LJ = str;
                DitoComponentStage errorStage = DitoComponentStage.PARSE;
                Intrinsics.checkNotNullParameter(errorStage, "errorStage");
                String str3 = it.LIZIZ;
                if (str3 == null) {
                    str3 = "";
                }
                String errorType = it.LIZ.getType();
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                c1913680zn12.LJIILIIL = (DitoComponentStage) RangesKt___RangesKt.coerceAtMost(c1913680zn12.LJIILIIL, errorStage);
                c1913680zn12.LJIIJJI = str3;
                c1913680zn12.LJIIL = errorType;
                c1913680zn12.LIZ(errorStage);
            }
        }
    }

    public static final void onChanged$83(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoPageInfo ditoPageInfo;
        Map<String, String> globalTrackParamsStrMap;
        C1913500zmj it = (C1913500zmj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1913580zmr interfaceC1913580zmr = it.LIZ;
        if ((interfaceC1913580zmr instanceof API_REQUEST_ERROR) || Intrinsics.areEqual(interfaceC1913580zmr, API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, API_REQUEST_CLIENT_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, API_REQUEST_SERVER_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, API_REQUEST_OTHER_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, DATA_PARSE_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, PRE_RENDER_ERROR.LIZ)) {
            DitoExceptionPlugin ditoExceptionPlugin = (DitoExceptionPlugin) aObserverS267S0100000_37.l0;
            if (ditoExceptionPlugin.d) {
                ditoExceptionPlugin.d = false;
            } else {
                return;
            }
        }
        ((DitoExceptionPlugin) aObserverS267S0100000_37.l0).getClass();
        Dito dito = Dito.LIZ;
        AbstractC1913470zmg abstractC1913470zmg = (AbstractC1913470zmg) Dito.LIZ().LIZ(AbstractC1913470zmg.class);
        if (abstractC1913470zmg != null) {
            DitoViewModel ditoViewModelLJI = ((DitoExceptionPlugin) aObserverS267S0100000_37.l0).LJI();
            if (ditoViewModelLJI != null && (ditoPageInfo = ditoViewModelLJI.f) != null && (globalTrackParamsStrMap = ditoPageInfo.getGlobalTrackParamsStrMap()) != null) {
                it.LIZJ.putAll(globalTrackParamsStrMap);
            }
            int i = C1913560zmp.LIZ[it.LIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        abstractC1913470zmg.LJIIJJI(it);
                        return;
                    }
                    return;
                } else {
                    abstractC1913470zmg.LJIIIIZZ(it);
                    abstractC1913470zmg.LJIIJJI(it);
                    return;
                }
            }
            abstractC1913470zmg.LJII(it);
            abstractC1913470zmg.LJIIIIZZ(it);
            abstractC1913470zmg.LJIIJJI(it);
        }
    }

    public static final void onChanged$92(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        BaseDitoModel<?> baseDitoModelPrevious;
        String str;
        C1907990zdq value;
        C1910400zhj c1910400zhjKV;
        List<BaseDitoModel<?>> list;
        String subType;
        DitoNode ditoNode;
        C1908100ze1 c1908100ze1 = (C1908100ze1) obj;
        DitoStickSpaceViewPlugin ditoStickSpaceViewPlugin = (DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0;
        if (ditoStickSpaceViewPlugin.e && c1908100ze1 != null && c1908100ze1.LIZJ) {
            List<BaseDitoModel<?>> listLJ = C1912220zkf.LJ(ditoStickSpaceViewPlugin.LJI());
            ListIterator<BaseDitoModel<?>> listIterator = listLJ.listIterator(listLJ.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    baseDitoModelPrevious = listIterator.previous();
                    DitoNode ditoNode2 = baseDitoModelPrevious.LIZIZ.LIZ;
                    if (ditoNode2 != null && ditoNode2.isStickNode()) {
                        break;
                    }
                } else {
                    baseDitoModelPrevious = null;
                    break;
                }
            }
            BaseDitoModel<?> baseDitoModel = baseDitoModelPrevious;
            if (baseDitoModel != null) {
                str = baseDitoModel.LIZIZ.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, c1908100ze1.LIZLLL) && (value = ((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJ().LJJJJLL().getValue()) != null && value.LJFF <= value.LJI) {
                IntRange intRange = new IntRange(value.LJFF, value.LJI);
                DitoFragment ditoFragmentLJFF = ((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJFF();
                if (ditoFragmentLJFF != null && (c1910400zhjKV = ditoFragmentLJFF.KV()) != null && (list = c1910400zhjKV.c) != null) {
                    int first = intRange.getFirst();
                    int last = intRange.getLast();
                    if (first <= last) {
                        while (true) {
                            BaseDitoModel baseDitoModel2 = (BaseDitoModel) CollectionsKt___CollectionsKt.getOrNull(list, first);
                            if (baseDitoModel2 != null && (ditoNode = baseDitoModel2.LIZIZ.LIZ) != null) {
                                subType = ditoNode.getSubType();
                            } else {
                                subType = null;
                            }
                            if (!Intrinsics.areEqual(subType, "dito_stick_space_view")) {
                                if (first == last) {
                                    break;
                                } else {
                                    first++;
                                }
                            } else {
                                return;
                            }
                        }
                    }
                    C1916390zrO.LIZ.i("dito_stick_space_view", "remove stick space view, because it's not visible when last stick able element stick.");
                    ((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJIIIIZZ(null);
                }
            }
        }
    }

    public static final void onChanged$93(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        C1907990zdq value;
        int holderPosition;
        DitoFragment ditoFragmentLJFF;
        C1910400zhj c1910400zhjKV;
        List<BaseDitoModel<?>> list;
        DitoNode ditoNode;
        C1909570zgO componentData = (C1909570zgO) obj;
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        if (((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).e) {
            BaseDitoModel<?> baseDitoModel = componentData.LIZIZ;
            if (baseDitoModel != null) {
                str = baseDitoModel.LIZIZ.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "dito_stick_space_view") && (value = ((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJ().LJJJJLL().getValue()) != null) {
                BaseDitoView<?> baseDitoView = componentData.LIZ;
                if (baseDitoView != null) {
                    holderPosition = baseDitoView.getHolderPosition();
                } else {
                    holderPosition = -1;
                }
                if (value.LJFF <= holderPosition && (ditoFragmentLJFF = ((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJFF()) != null && (c1910400zhjKV = ditoFragmentLJFF.KV()) != null && (list = c1910400zhjKV.c) != null) {
                    for (int i = value.LJFF; i < holderPosition; i++) {
                        BaseDitoModel baseDitoModel2 = (BaseDitoModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
                        if (baseDitoModel2 != null && (ditoNode = baseDitoModel2.LIZIZ.LIZ) != null && ditoNode.isStickNode()) {
                            return;
                        }
                    }
                    C1916390zrO.LIZ.i("dito_stick_space_view", "remove stick space view, because no stick able element exist when stick space view appeared.");
                    ((DitoStickSpaceViewPlugin) aObserverS267S0100000_37.l0).LJIIIIZZ(componentData.LIZ);
                }
            }
        }
    }

    public static final void onChanged$97(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iOptInt = it.optInt("break_point_width", 0);
        if (iOptInt > 0) {
            double dLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(iOptInt));
            DuxWindowAdaptManager.INSTANCE.getClass();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt((dLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100);
            TempoView tempo2View = ((PoiTempo2View) aObserverS267S0100000_37.l0).getTempo2View();
            if (tempo2View != null) {
                TempoView.LJIJJLI(tempo2View, null, MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt)))), TuplesKt.to("contentWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt)))), TuplesKt.to("cubeScreenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt)))), TuplesKt.to("padAndFoldPercent", Integer.valueOf(iRoundToInt))), null, null, false, null, 61);
            }
        }
    }

    public static final void onChanged$98(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        DitoNode ditoNode;
        long jLongValue;
        C1907990zdq it = (C1907990zdq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiTempo2View poiTempo2View = (PoiTempo2View) aObserverS267S0100000_37.l0;
        poiTempo2View.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollChange ");
        C1905690za8 model = poiTempo2View.getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        C1905690za8 model2 = poiTempo2View.getModel();
        if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && ditoNode.getReceivePageScroll()) {
            int iLJJJJZI = poiTempo2View.LJJJJZI("poi_d_event_scroll");
            Long l = (Long) ((LinkedHashMap) poiTempo2View.y1).get("poi_d_event_scroll");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (iLJJJJZI > 0 && System.currentTimeMillis() - jLongValue > iLJJJJZI) {
                TempoView tempo2View = poiTempo2View.getTempo2View();
                if (tempo2View != null) {
                    Map<String, Object> mapLJ = C1909630zgU.LJ(it, poiTempo2View.H1);
                    int i = it.LJ;
                    float f = 1.0f;
                    if (i < 0) {
                        f = ((r7 + i) * 1.0f) / poiTempo2View.L1;
                    }
                    Map<? extends String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("currentModalViewRatio", Float.valueOf(f)), TuplesKt.to("virtualBarHeight", Integer.valueOf(UIUtils.px2dip(poiTempo2View.getContext(), poiTempo2View.P1))), TuplesKt.to("contentOffset", Float.valueOf(UIUtils.px2dip(poiTempo2View.getContext(), i - poiTempo2View.P1) + 6.0f)));
                    if (mapMutableMapOf != null) {
                        mapLJ.putAll(mapMutableMapOf);
                    }
                    tempo2View.LJIJI(new C639130OvM(mapLJ, "poi_d_event_scroll", false, false));
                }
                poiTempo2View.y1.put("poi_d_event_scroll", Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void onChanged$0(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        DitoPageInfo pageInfo;
        String id;
        DitoPageInfo pageInfo2;
        String pageId;
        DitoPageInfo pageInfo3;
        String pageKey;
        DitoPageInfo pageInfo4;
        String id2;
        String message;
        String message2;
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).d;
        if (poiChainDurationMonitor != null) {
            String str = it.LIZ;
            String str2 = "";
            switch (str.hashCode()) {
                case -1432594897:
                    if (str.equals("REQUEST_READY_REFRESH")) {
                        C1015770cQm c1015770cQm = new C1015770cQm("poi_content_ready_to_refresh");
                        c1015770cQm.LIZLLL = true;
                        poiChainDurationMonitor.LJ(c1015770cQm.LIZIZ());
                        break;
                    }
                    break;
                case -1052983661:
                    if (str.equals("API_REQUEST_ERROR")) {
                        Throwable th = it.LIZJ;
                        if (th != null && (message2 = th.getMessage()) != null) {
                            str2 = message2;
                        }
                        C1906330zbA.LJIIIZ(poiChainDurationMonitor, ProfileManager.VERSION, str2);
                        break;
                    }
                    break;
                case -1040011027:
                    if (str.equals("API_REQUEST_START")) {
                        C1906330zbA.LJIIJ(poiChainDurationMonitor);
                        ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).getClass();
                        break;
                    }
                    break;
                case -460063705:
                    if (str.equals("DATA_PARSE_ERROR")) {
                        Throwable th2 = it.LIZJ;
                        if (th2 != null && (message = th2.getMessage()) != null) {
                            str2 = message;
                        }
                        C1906330zbA.LJFF(poiChainDurationMonitor, ProfileManager.VERSION, str2);
                        break;
                    }
                    break;
                case -127772062:
                    if (str.equals("DATA_PARSE_SUCCESS")) {
                        C1906330zbA.LJFF(poiChainDurationMonitor, "0", "");
                        break;
                    }
                    break;
                case 1306800590:
                    if (str.equals("API_REQUEST_SUCCESS")) {
                        DitoPage ditoPage = it.LIZIZ;
                        if (ditoPage != null && ditoPage.getPageInfo() != null) {
                            ((AbsDitoFmpPlugin) aObserverS267S0100000_37.l0).getClass();
                        }
                        DitoPage ditoPage2 = it.LIZIZ;
                        if (ditoPage2 != null && (pageInfo4 = ditoPage2.getPageInfo()) != null && (id2 = pageInfo4.getId()) != null) {
                            ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("dito_page_entity_id", id2);
                        }
                        DitoPage ditoPage3 = it.LIZIZ;
                        if (ditoPage3 != null && (pageInfo3 = ditoPage3.getPageInfo()) != null && (pageKey = pageInfo3.getPageKey()) != null) {
                            poiChainDurationMonitor.LJII("sub_page", pageKey);
                            poiChainDurationMonitor.LJII("pageKey", pageKey);
                        }
                        DitoPage ditoPage4 = it.LIZIZ;
                        if (ditoPage4 != null && (pageInfo2 = ditoPage4.getPageInfo()) != null && (pageId = pageInfo2.getPageId()) != null) {
                            poiChainDurationMonitor.LJII("pageId", pageId);
                        }
                        DitoPage ditoPage5 = it.LIZIZ;
                        if (ditoPage5 != null && (pageInfo = ditoPage5.getPageInfo()) != null && (id = pageInfo.getId()) != null) {
                            poiChainDurationMonitor.LJII("dito_page_entity_id", id);
                        }
                        C1906330zbA.LJIIIZ(poiChainDurationMonitor, "0", "");
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$130(Y.AObserverS267S0100000_37 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS267S0100000_37.onChanged$130(Y.AObserverS267S0100000_37, java.lang.Object):void");
    }

    public static final void onChanged$142(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) throws JSONException {
        Integer value;
        InterfaceC1914730zoi interfaceC1914730zoi;
        InterfaceC1914730zoi interfaceC1914730zoi2;
        InterfaceC1914730zoi interfaceC1914730zoi3;
        InterfaceC1914010znY interfaceC1914010znY;
        int iIntValue = ((Number) obj).intValue();
        Integer value2 = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJ().LJJJJI().getValue();
        if ((value2 != null && value2.intValue() == 4) || ((value = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJ().LJJJJI().getValue()) != null && value.intValue() == 4)) {
            ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).getClass();
        }
        PoiDetailBizContainerFragment poiDetailBizContainerFragmentLJJIIJZLJL = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJJIIJZLJL();
        if (poiDetailBizContainerFragmentLJJIIJZLJL != null && ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJIJJ() != null) {
            C1913900znN c1913900znNLJIJJ = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJIJJ();
            if (c1913900znNLJIJJ != null && (interfaceC1914010znY = c1913900znNLJIJJ.LJ) != null) {
                RoundFrameLayout roundFrameLayoutAW = poiDetailBizContainerFragmentLJJIIJZLJL.aW();
                if (roundFrameLayoutAW != null) {
                    int height = roundFrameLayoutAW.getHeight() - iIntValue;
                    if (height <= poiDetailBizContainerFragmentLJJIIJZLJL.getPeekHeight()) {
                        interfaceC1914010znY.onShowHeightChange(height, poiDetailBizContainerFragmentLJJIIJZLJL.getPeekHeight());
                    }
                } else {
                    return;
                }
            }
            Integer value3 = ((PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0).LJ().LJJJIL().getValue();
            if (value3 == null) {
                value3 = Integer.valueOf(C1918330zuW.LIZ());
            }
            int iIntValue2 = value3.intValue();
            if (iIntValue <= iIntValue2) {
                PoiBusinessQuickPageFeedPlugin poiBusinessQuickPageFeedPlugin = (PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0;
                poiBusinessQuickPageFeedPlugin.d = false;
                PoiDetailNewPageManager.LIZJ = true;
                MutableLiveData mutableLiveDataLJJJJZI = poiBusinessQuickPageFeedPlugin.LJ().LJJJJZI(1, "can_play_poi_videos");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", true);
                mutableLiveDataLJJJJZI.setValue(jSONObject);
                C1913900znN c1913900znNLJIJJ2 = poiBusinessQuickPageFeedPlugin.LJIJJ();
                if (c1913900znNLJIJJ2 != null && (interfaceC1914730zoi3 = c1913900znNLJIJJ2.LJFF) != null) {
                    interfaceC1914730zoi3.LIZIZ();
                    return;
                }
                return;
            }
            if (iIntValue <= iIntValue2 + 20) {
                return;
            }
            PoiBusinessQuickPageFeedPlugin poiBusinessQuickPageFeedPlugin2 = (PoiBusinessQuickPageFeedPlugin) aObserverS267S0100000_37.l0;
            poiBusinessQuickPageFeedPlugin2.d = true;
            PoiDetailNewPageManager.LIZJ = false;
            MutableLiveData mutableLiveDataLJJJJZI2 = poiBusinessQuickPageFeedPlugin2.LJ().LJJJJZI(1, "can_play_poi_videos");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", false);
            mutableLiveDataLJJJJZI2.setValue(jSONObject2);
            if (poiBusinessQuickPageFeedPlugin2.e) {
                return;
            }
            if (HostServiceUtilsKt.LJIJJ().LIZ("poi_enable_force_play_feed_video", 0) == 1) {
                C1913900znN c1913900znNLJIJJ3 = poiBusinessQuickPageFeedPlugin2.LJIJJ();
                if (c1913900znNLJIJJ3 == null || (interfaceC1914730zoi2 = c1913900znNLJIJJ3.LJFF) == null) {
                    return;
                }
                interfaceC1914730zoi2.LIZLLL();
                return;
            }
            C1913900znN c1913900znNLJIJJ4 = poiBusinessQuickPageFeedPlugin2.LJIJJ();
            if (c1913900znNLJIJJ4 == null || (interfaceC1914730zoi = c1913900znNLJIJJ4.LJFF) == null) {
                return;
            }
            interfaceC1914730zoi.LIZJ();
        }
    }

    public static final void onChanged$157(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        DitoNetworkException ditoNetworkException;
        C1913500zmj it = (C1913500zmj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1913580zmr interfaceC1913580zmr = it.LIZ;
        int i = 1;
        if ((interfaceC1913580zmr instanceof API_REQUEST_ERROR) || Intrinsics.areEqual(interfaceC1913580zmr, API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, API_REQUEST_CLIENT_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, API_REQUEST_SERVER_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, API_REQUEST_OTHER_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, DATA_PARSE_ERROR.LIZ) || Intrinsics.areEqual(interfaceC1913580zmr, PRE_RENDER_ERROR.LIZ)) {
            PoiMonitorContainerErrorPlugin poiMonitorContainerErrorPlugin = (PoiMonitorContainerErrorPlugin) aObserverS267S0100000_37.l0;
            if (poiMonitorContainerErrorPlugin.d) {
                poiMonitorContainerErrorPlugin.d = false;
                C1909230zfq c1909230zfq = new C1909230zfq();
                PoiBundle poiBundleLJIJJLI = ((PoiMonitorContainerErrorPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
                String str6 = null;
                if (poiBundleLJIJJLI != null) {
                    str = poiBundleLJIJJLI.from;
                } else {
                    str = null;
                }
                c1909230zfq.LJ("enter_from", str);
                PoiBundle poiBundleLJIJJLI2 = ((PoiMonitorContainerErrorPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
                if (poiBundleLJIJJLI2 != null) {
                    str2 = poiBundleLJIJJLI2.enterMethod;
                } else {
                    str2 = null;
                }
                c1909230zfq.LJ("enter_method", str2);
                PoiBundle poiBundleLJIJJLI3 = ((PoiMonitorContainerErrorPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
                if (poiBundleLJIJJLI3 != null) {
                    str3 = poiBundleLJIJJLI3.enterId;
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = "";
                }
                c1909230zfq.LJ("poi_enter_id", str3);
                PoiBundle poiBundleLJIJJLI4 = ((PoiMonitorContainerErrorPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
                if (poiBundleLJIJJLI4 != null) {
                    str4 = poiBundleLJIJJLI4.poiId;
                } else {
                    str4 = null;
                }
                c1909230zfq.LJ("poi_id", str4);
                PoiBundle poiBundleLJIJJLI5 = ((PoiMonitorContainerErrorPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
                if (poiBundleLJIJJLI5 != null && poiBundleLJIJJLI5.enterBy75Page) {
                    str5 = "75";
                } else {
                    str5 = "full";
                }
                c1909230zfq.LJ("75_full_flag", str5);
                PoiBundle poiBundleLJIJJLI6 = ((PoiMonitorContainerErrorPlugin) aObserverS267S0100000_37.l0).LJIJJLI();
                if (poiBundleLJIJJLI6 != null) {
                    str6 = poiBundleLJIJJLI6.backendType;
                }
                c1909230zfq.LJ("poi_backend_type", str6);
                if (it.LIZ()) {
                    Throwable th = it.LIZLLL;
                    if ((th instanceof DitoNetworkException) && (ditoNetworkException = (DitoNetworkException) th) != null) {
                        c1909230zfq.LIZ(ditoNetworkException.getCode(), "status_code");
                        c1909230zfq.LIZLLL("status_msg", ditoNetworkException.getMessage());
                    }
                } else {
                    i = Intrinsics.areEqual(it.LIZ, DATA_PARSE_ERROR.LIZ) ? 2 : 0;
                }
                c1909230zfq.LIZ(i, PushMessageHelper.ERROR_TYPE);
                c1909230zfq.LIZLLL("error_desc", it.LIZIZ);
                c1909230zfq.LIZLLL("error_code", "");
                Map<String, String> map = c1909230zfq.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder.builder()");
                C1015280cPz.LIZJ("show_poi_detail_error_view", map);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void onChanged$159(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        String id;
        Object obj2;
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        DitoPageInfo pageInfo2;
        Object obj3;
        DitoPageInfo pageInfo3;
        Map<String, Object> data2;
        String message;
        String message2;
        Object obj4;
        DitoPageInfo pageInfo4;
        Map<String, Object> data3;
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiChainDurationMonitor poiChainDurationMonitor = ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).d;
        if (poiChainDurationMonitor != null) {
            String str = it.LIZ;
            String str2 = "";
            Object obj5 = null;
            switch (str.hashCode()) {
                case -1631034586:
                    if (str.equals("DATA_REFRESH")) {
                        try {
                            ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).LJJIIZI(it.LIZIZ);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.con.plu.per1.PoiPerfFmpPlugin$processFmpStepMob$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    break;
                case -1432594897:
                    if (str.equals("REQUEST_READY_REFRESH")) {
                        DitoPage ditoPage = it.LIZIZ;
                        if (ditoPage != null && (pageInfo4 = ditoPage.getPageInfo()) != null && (data3 = pageInfo4.getData()) != null) {
                            obj4 = data3.get("end_chunk_for_FMP");
                        } else {
                            obj4 = null;
                        }
                        if (obj4 instanceof Boolean) {
                            obj5 = obj4;
                        }
                        if (Intrinsics.areEqual(obj5, Boolean.TRUE)) {
                            C1015770cQm c1015770cQm = new C1015770cQm("poi_content_ready_to_refresh");
                            c1015770cQm.LIZLLL = true;
                            poiChainDurationMonitor.LJ(c1015770cQm.LIZIZ());
                            break;
                        }
                    }
                    break;
                case -1052983661:
                    if (str.equals("API_REQUEST_ERROR")) {
                        Throwable th2 = it.LIZJ;
                        if (th2 != null && (message2 = th2.getMessage()) != null) {
                            str2 = message2;
                        }
                        C1906330zbA.LJIIIZ(poiChainDurationMonitor, ProfileManager.VERSION, str2);
                        break;
                    }
                    break;
                case -1040011027:
                    if (str.equals("API_REQUEST_START")) {
                        C1906330zbA.LJIIJ(poiChainDurationMonitor);
                        break;
                    }
                    break;
                case -787927298:
                    if (str.equals("DATA_UPDATE")) {
                        try {
                            ((PoiPerfFmpPlugin) aObserverS267S0100000_37.l0).LJJIIZI(it.LIZIZ);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.lo.p.poi.con.plu.per1.PoiPerfFmpPlugin$processFmpStepMob$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th3));
                            return;
                        }
                    }
                    break;
                case -460063705:
                    if (str.equals("DATA_PARSE_ERROR")) {
                        Throwable th4 = it.LIZJ;
                        if (th4 != null && (message = th4.getMessage()) != null) {
                            str2 = message;
                        }
                        C1906330zbA.LJFF(poiChainDurationMonitor, ProfileManager.VERSION, str2);
                        break;
                    }
                    break;
                case -127772062:
                    if (str.equals("DATA_PARSE_SUCCESS")) {
                        DitoPage ditoPage2 = it.LIZIZ;
                        if (ditoPage2 != null && (pageInfo3 = ditoPage2.getPageInfo()) != null && (data2 = pageInfo3.getData()) != null) {
                            obj3 = data2.get("end_chunk_for_FMP");
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof Boolean) {
                            obj5 = obj3;
                        }
                        if (Intrinsics.areEqual(obj5, Boolean.TRUE)) {
                            C1906330zbA.LJFF(poiChainDurationMonitor, "0", "");
                            break;
                        }
                    }
                    break;
                case 1306800590:
                    if (str.equals("API_REQUEST_SUCCESS")) {
                        Map<String, String> map = poiChainDurationMonitor.LJ;
                        DitoPage ditoPage3 = it.LIZIZ;
                        if (ditoPage3 == null || (pageInfo2 = ditoPage3.getPageInfo()) == null || (id = pageInfo2.getId()) == null) {
                            id = "";
                        }
                        ((ConcurrentHashMap) map).put("dito_page_entity_id", id);
                        DitoPage ditoPage4 = it.LIZIZ;
                        if (ditoPage4 != null && (pageInfo = ditoPage4.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
                            obj2 = data.get("end_chunk_for_FMP");
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof Boolean) {
                            obj5 = obj2;
                        }
                        if (Intrinsics.areEqual(obj5, Boolean.TRUE)) {
                            C1906330zbA.LJIIIZ(poiChainDurationMonitor, "0", "");
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$84(Y.AObserverS267S0100000_37 r7, java.lang.Object r8) {
        /*
            X.0zgO r8 = (X.C1909570zgO) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l0
            com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin r0 = (com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) r0
            com.bytedance.locallife.dito.core.BaseDitoView<?> r2 = r8.LIZ
            com.bytedance.locallife.dito.model.BaseDitoModel<?> r1 = r8.LIZIZ
            X.0zi7 r5 = com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin.f
            if (r5 == 0) goto Lb8
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r0.LJI()
            boolean r1 = r5.LIZ(r0, r1, r2)
            r0 = 1
            if (r1 != r0) goto Lbb
        L1e:
            r4 = 0
            java.lang.String r3 = "DitoPresetSizePlugin"
            if (r0 == 0) goto Le1
            java.lang.Object r0 = r7.l0
            com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin r0 = (com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) r0
            com.bytedance.locallife.dito.core.BaseDitoView<?> r2 = r8.LIZ
            com.bytedance.locallife.dito.model.BaseDitoModel<?> r1 = r8.LIZIZ
            if (r5 == 0) goto Lb2
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r0.LJI()
            java.lang.String r5 = r5.LIZIZ(r0, r1, r2)
        L35:
            java.lang.Object r0 = r7.l0
            com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin r0 = (com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) r0
            com.bytedance.locallife.dito.core.BaseDitoView<?> r1 = r8.LIZ
            r0.getClass()
            boolean r0 = r1.LJJIJIIJIL()
            if (r0 == 0) goto L71
            X.0b6F r4 = new X.0b6F
            int r0 = r1.getWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C1906080zal.LIZLLL(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            int r0 = r1.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C1906080zal.LIZLLL(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.<init>(r6, r2, r0)
        L71:
            boolean r0 = X.C1912220zkf.LJIIIZ(r5)
            if (r0 == 0) goto Lbe
            if (r4 == 0) goto Lbe
            java.lang.Object r0 = r7.l0
            com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin r0 = (com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) r0
            android.util.LruCache<java.lang.String, X.0b6F> r0 = r0.d
            r0.put(r5, r4)
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "update cache "
            r1.append(r0)
            r1.append(r5)
            r0 = 32
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", cacheSize: "
            r1.append(r0)
            java.lang.Object r0 = r7.l0
            com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin r0 = (com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) r0
            android.util.LruCache<java.lang.String, X.0b6F> r0 = r0.d
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            return
        Lb2:
            r0.getClass()
            r5 = r4
            goto L35
        Lb8:
            r0.getClass()
        Lbb:
            r0 = 0
            goto L1e
        Lbe:
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "failed to update cache, invalid key("
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ") or value("
            r1.append(r0)
            r1.append(r4)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.w(r3, r0)
            return
        Le1:
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "not update cache: "
            r1.append(r0)
            com.bytedance.locallife.dito.model.BaseDitoModel<?> r0 = r8.LIZIZ
            if (r0 == 0) goto Lf4
            X.0zhc r0 = r0.LIZIZ
            java.lang.String r4 = r0.LIZIZ
        Lf4:
            r1.append(r4)
            java.lang.String r0 = ", cause not enable"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS267S0100000_37.onChanged$84(Y.AObserverS267S0100000_37, java.lang.Object):void");
    }

    public static final void onChanged$86(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        DitoFragment ditoFragmentLJFF;
        Context context;
        boolean globalVisibleRect;
        boolean z;
        C1912830zle c1912830zle = (C1912830zle) obj;
        DitoStickPlugin ditoStickPlugin = (DitoStickPlugin) aObserverS267S0100000_37.l0;
        if (c1912830zle == null) {
            ditoStickPlugin.getClass();
            return;
        }
        DitoStickLayout ditoStickLayoutLJIIIIZZ = ditoStickPlugin.LJIIIIZZ();
        if (ditoStickLayoutLJIIIIZZ == null) {
            return;
        }
        Rect rect = new Rect();
        ditoStickLayoutLJIIIIZZ.getGlobalVisibleRect(rect);
        C1907990zdq value = ditoStickPlugin.LJ().LJJJJLL().getValue();
        boolean z2 = false;
        if (value != null) {
            i = value.LIZIZ;
        } else {
            i = 0;
        }
        if (c1912830zle.LIZLLL) {
            BaseDitoView<?> baseDitoView = c1912830zle.LJ;
            ViewGroup viewGroup3 = c1912830zle.LIZIZ;
            if (viewGroup3 == null) {
                return;
            }
            if (!ViewCompat.isAttachedToWindow(viewGroup3)) {
                C1916390zrO.LIZ.d("stick_dito", "stickParentView not attach to window");
                return;
            }
            boolean globalVisibleRect2 = viewGroup3.getGlobalVisibleRect(ditoStickPlugin.g);
            if (baseDitoView != null) {
                globalVisibleRect = baseDitoView.getGlobalVisibleRect(ditoStickPlugin.h);
            } else {
                globalVisibleRect = false;
            }
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleSubViewStick, ditoStickContainerRect = ");
            sb.append(rect);
            sb.append(", stickParentView = ");
            sb.append(viewGroup3);
            sb.append(", stickContainerRect = ");
            sb.append(ditoStickPlugin.g);
            sb.append(", stickParentVisible = ");
            sb.append(globalVisibleRect2);
            sb.append(", baseDitoViewVisible = ");
            sb.append(globalVisibleRect);
            c1916390zrO.i("stick_dito", StringBuilderCache.release(sb));
            String str = c1912830zle.LIZJ;
            Dito dito = Dito.LIZ;
            if (C1912680zlP.LJIIJ().getEnableOptimizeSubStickVisible()) {
                if (!globalVisibleRect && !globalVisibleRect2) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = globalVisibleRect2;
            }
            if (!C1912680zlP.LJIIJ().getFixDitoSubStickBoundary() ? rect.bottom >= ditoStickPlugin.g.top : rect.bottom > ditoStickPlugin.g.top) {
                if (!Intrinsics.areEqual(viewGroup3.getTag(), "stick_temp") && z) {
                    View view = c1912830zle.LIZ;
                    if (view == null) {
                        return;
                    }
                    boolean z3 = C1910470zhq.LIZ;
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                    ditoStickPlugin.LJIIL(view, viewGroup3, ditoStickLayoutLJIIIIZZ, i, str, new ALambdaS0S1501000_37(ditoStickPlugin, (DitoStickPlugin) ditoStickLayoutLJIIIIZZ, (DitoStickLayout) view, (View) str, (String) baseDitoView, (BaseDitoView<?>) iArr[0], (int) viewGroup3, (ViewGroup) 1));
                    return;
                }
            }
            if (ditoStickPlugin.g.bottom <= rect.bottom || !Intrinsics.areEqual(viewGroup3.getTag(), "stick_temp") || !globalVisibleRect2) {
                return;
            }
            ditoStickPlugin.LJIIJ(viewGroup3, ditoStickLayoutLJIIIIZZ, i, c1912830zle.LIZJ, 1, new ALambdaS510S0200000_37(viewGroup3, ditoStickPlugin, 38));
            return;
        }
        View view2 = c1912830zle.LIZ;
        if (view2 == null) {
            return;
        }
        Rect rect2 = new Rect();
        boolean globalVisibleRect3 = view2.getGlobalVisibleRect(rect2);
        C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleAllComponentStick: visibility = ");
        sb2.append(globalVisibleRect3);
        sb2.append(" nodeTag = ");
        sb2.append(c1912830zle.LIZJ);
        sb2.append(", stickRect = ");
        sb2.append(rect2);
        sb2.append(", dy = ");
        sb2.append(i);
        c1916390zrO2.i("stick_dito", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleAllComponentStick: nodetag = ");
        sb3.append(c1912830zle.LIZJ);
        sb3.append("  stickView.tag = ");
        sb3.append(view2.getTag());
        sb3.append("  ditoStickContainerRect = ");
        sb3.append(rect);
        c1916390zrO2.i("stick_dito", StringBuilderCache.release(sb3));
        String str2 = c1912830zle.LIZJ;
        if (globalVisibleRect3 && rect.bottom >= rect2.top && !Intrinsics.areEqual(view2.getTag(), "stick_temp")) {
            z2 = true;
        }
        if (z2) {
            ViewParent parent = view2.getParent();
            if (!(parent instanceof ViewGroup) || (viewGroup2 = (ViewGroup) parent) == null || (ditoFragmentLJFF = ditoStickPlugin.LJFF()) == null || (context = ditoFragmentLJFF.getContext()) == null) {
                return;
            }
            ditoStickPlugin.LJIIL(view2, viewGroup2, ditoStickLayoutLJIIIIZZ, i, str2, new ALambdaS20S1500000_37(ditoStickLayoutLJIIIIZZ, view2, str2, ditoStickPlugin, viewGroup2, context, 3));
            return;
        }
        if (!Intrinsics.areEqual(view2.getTag(), "stick_temp")) {
            return;
        }
        ViewParent parent2 = view2.getParent();
        if (!(parent2 instanceof ViewGroup) || (viewGroup = (ViewGroup) parent2) == null || rect2.bottom <= rect.bottom) {
            return;
        }
        ditoStickPlugin.LJIIJ(viewGroup, ditoStickLayoutLJIIIIZZ, i, str2, 0, new ALambdaS904S0100000_20(viewGroup, 92));
    }

    public static final void onChanged$87(AObserverS267S0100000_37 aObserverS267S0100000_37, Object obj) {
        int i;
        boolean z;
        C1908120ze3 it = (C1908120ze3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoStickPlugin ditoStickPlugin = (DitoStickPlugin) aObserverS267S0100000_37.l0;
        if (ditoStickPlugin.d) {
            ditoStickPlugin.LJIIJJI(it.LIZ, it.LIZIZ, it.LIZJ, null);
            return;
        }
        View view = it.LIZ;
        BaseDitoView<?> baseDitoView = it.LIZIZ;
        String viewTag = it.LIZJ;
        boolean z2 = C1910470zhq.LIZ;
        Integer numLJIIIIZZ = C1910470zhq.LJIIIIZZ(view);
        if (numLJIIIIZZ == null) {
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewTag = ");
            sb.append(viewTag);
            sb.append(", stickView未在屏幕内");
            c1916390zrO.d("sub_stick_translation", StringBuilderCache.release(sb));
            return;
        }
        DitoStickLayout ditoStickLayoutLJIIIIZZ = ditoStickPlugin.LJIIIIZZ();
        if (ditoStickLayoutLJIIIIZZ == null) {
            return;
        }
        int iLJIIIZ = ditoStickPlugin.LJIIIZ(baseDitoView);
        C1907990zdq value = ditoStickPlugin.LJ().LJJJJLL().getValue();
        if (value != null) {
            i = value.LIZIZ;
        } else {
            i = 0;
        }
        C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("viewTag = ");
        sb2.append(viewTag);
        sb2.append(", dy = ");
        sb2.append(i);
        sb2.append(", stickViewBottom = ");
        sb2.append(numLJIIIIZZ);
        sb2.append(", baseDitoViewBottom = ");
        sb2.append(iLJIIIZ);
        c1916390zrO2.d("sub_stick_translation", StringBuilderCache.release(sb2));
        if (i > 0) {
            if (numLJIIIIZZ.intValue() <= iLJIIIZ) {
                return;
            }
            Intrinsics.checkNotNullParameter(viewTag, "viewTag");
            if (!ditoStickLayoutLJIIIIZZ.c.containsKey(viewTag)) {
                ditoStickLayoutLJIIIIZZ.c.put(viewTag, Float.valueOf(0.0f));
            }
            if (((int) Math.abs(ditoStickLayoutLJIIIIZZ.LIZJ(viewTag))) == view.getHeight()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("viewTag = ");
                sb3.append(viewTag);
                sb3.append(", 上移到了最大距离");
                c1916390zrO2.d("sub_stick_translation", StringBuilderCache.release(sb3));
                return;
            }
            float f = -i;
            ditoStickLayoutLJIIIIZZ.setTranslationY(ditoStickLayoutLJIIIIZZ.getTranslationY() + f);
            ditoStickLayoutLJIIIIZZ.LJ(f, viewTag);
            if (Math.abs(ditoStickLayoutLJIIIIZZ.LIZJ(viewTag)) >= view.getHeight()) {
                float fAbs = Math.abs(ditoStickLayoutLJIIIIZZ.LIZJ(viewTag)) - view.getHeight();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("viewTag = ");
                sb4.append(viewTag);
                sb4.append(", 上移过多，修正为：offset = ");
                sb4.append(fAbs);
                c1916390zrO2.d("sub_stick_translation", StringBuilderCache.release(sb4));
                ditoStickLayoutLJIIIIZZ.setTranslationY(ditoStickLayoutLJIIIIZZ.getTranslationY() + fAbs);
                ditoStickLayoutLJIIIIZZ.LJ(fAbs, viewTag);
                z = true;
            } else {
                z = false;
            }
            C1915930zqe<C1912750zlW> c1915930zqeLJLJI = ditoStickPlugin.LJ().LJLJI();
            ditoStickLayoutLJIIIIZZ.LIZJ(viewTag);
            c1915930zqeLJLJI.setValue(new C1912750zlW(view, viewTag, z));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("viewTag = ");
            sb5.append(viewTag);
            sb5.append(" 上移, ditoTranslationY = ");
            sb5.append(ditoStickLayoutLJIIIIZZ.getTranslationY());
            sb5.append(", subViewTranslationY = ");
            sb5.append(ditoStickLayoutLJIIIIZZ.LIZJ(viewTag));
            sb5.append(", height = ");
            sb5.append(view.getHeight());
            c1916390zrO2.d("sub_stick_translation", StringBuilderCache.release(sb5));
            return;
        }
        if (i >= 0 || numLJIIIIZZ.intValue() >= iLJIIIZ) {
            return;
        }
        if (((int) Math.abs(ditoStickLayoutLJIIIIZZ.LIZJ(viewTag))) == 0) {
            Intrinsics.checkNotNullParameter(viewTag, "viewTag");
            if (ditoStickLayoutLJIIIIZZ.c.containsKey(viewTag)) {
                ditoStickLayoutLJIIIIZZ.c.remove(viewTag);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("viewTag = ");
            sb6.append(viewTag);
            sb6.append(", 下移到了最大距离");
            c1916390zrO2.d("sub_stick_translation", StringBuilderCache.release(sb6));
            return;
        }
        float f2 = -i;
        ditoStickLayoutLJIIIIZZ.setTranslationY(ditoStickLayoutLJIIIIZZ.getTranslationY() + f2);
        ditoStickLayoutLJIIIIZZ.LJ(f2, viewTag);
        if (ditoStickLayoutLJIIIIZZ.LIZJ(viewTag) > 0.0f) {
            float f3 = -ditoStickLayoutLJIIIIZZ.LIZJ(viewTag);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("viewTag = ");
            sb7.append(viewTag);
            sb7.append(", 下移过多，修正为：offset = ");
            sb7.append(f3);
            c1916390zrO2.d("sub_stick_translation", StringBuilderCache.release(sb7));
            ditoStickLayoutLJIIIIZZ.setTranslationY(ditoStickLayoutLJIIIIZZ.getTranslationY() + f3);
            Intrinsics.checkNotNullParameter(viewTag, "viewTag");
            if (ditoStickLayoutLJIIIIZZ.c.containsKey(viewTag)) {
                ditoStickLayoutLJIIIIZZ.c.remove(viewTag);
            }
        }
        C1915930zqe<C1912750zlW> c1915930zqeLJLJI2 = ditoStickPlugin.LJ().LJLJI();
        ditoStickLayoutLJIIIIZZ.LIZJ(viewTag);
        c1915930zqeLJLJI2.setValue(new C1912750zlW(view, viewTag, false));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("viewTag = ");
        sb8.append(viewTag);
        sb8.append(" 下移, ditoTranslationY = ");
        sb8.append(ditoStickLayoutLJIIIIZZ.getTranslationY());
        sb8.append(", subViewTranslationY = ");
        sb8.append(ditoStickLayoutLJIIIIZZ.LIZJ(viewTag));
        sb8.append(", height = ");
        sb8.append(view.getHeight());
        c1916390zrO2.d("sub_stick_translation", StringBuilderCache.release(sb8));
    }
}
