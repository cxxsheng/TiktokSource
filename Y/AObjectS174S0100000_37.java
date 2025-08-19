package Y;

import X.C1015750cQk;
import X.C1015770cQm;
import X.C10951049y;
import X.C1279410jI0;
import X.C1279420jI1;
import X.C1539820q41;
import X.C1878450ysC;
import X.C1878740ysf;
import X.C1900440zRf;
import X.C1903320zWJ;
import X.C1905940zaX;
import X.C1906080zal;
import X.C1906200zax;
import X.C1906210zay;
import X.C1906330zbA;
import X.C1906790zbu;
import X.C1907990zdq;
import X.C1908070zdy;
import X.C1908080zdz;
import X.C1908100ze1;
import X.C1908110ze2;
import X.C1908520zeh;
import X.C1908530zei;
import X.C1908620zer;
import X.C1908940zfN;
import X.C1908960zfP;
import X.C1908990zfS;
import X.C1909060zfZ;
import X.C1909560zgN;
import X.C1909570zgO;
import X.C1909660zgX;
import X.C1909810zgm;
import X.C1910330zhc;
import X.C1910770ziK;
import X.C1910780ziL;
import X.C1912220zkf;
import X.C1912680zlP;
import X.C1912970zls;
import X.C1912980zlt;
import X.C1913770znA;
import X.C1913900znN;
import X.C1914660zob;
import X.C1914680zod;
import X.C1914690zoe;
import X.C1914710zog;
import X.C1915790zqQ;
import X.C1915800zqR;
import X.C1915920zqd;
import X.C1915930zqe;
import X.C1916040zqp;
import X.C1916050zqq;
import X.C1916060zqr;
import X.C1916070zqs;
import X.C1916080zqt;
import X.C1916130zqy;
import X.C1916140zqz;
import X.C1916150zr0;
import X.C1916160zr1;
import X.C1916170zr2;
import X.C1916180zr3;
import X.C1916230zr8;
import X.C1916240zr9;
import X.C1916390zrO;
import X.C1916460zrV;
import X.C1916490zrY;
import X.C1916670zrq;
import X.C1917460zt7;
import X.C1918330zuW;
import X.C1918370zua;
import X.C207574164j;
import X.C2193691Ama;
import X.C2262808n1;
import X.C2400681Irf;
import X.C2400691Irg;
import X.C2400701Irh;
import X.C2400711Iri;
import X.C396601Zh;
import X.C964590b6E;
import X.C964600b6F;
import X.C965370b7U;
import X.InterfaceC1910600zi3;
import X.InterfaceC1910640zi7;
import X.InterfaceC1910660zi9;
import X.InterfaceC1910710ziE;
import X.InterfaceC1912880zlj;
import X.InterfaceC1912890zlk;
import X.InterfaceC1916270zrC;
import X.InterfaceC1916280zrD;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI$onViewCreated$2$1;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI$onViewCreated$2$2;
import com.bytedance.android.live.core.utils.BaseAnimatorListener;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.data.DitoStyle;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoLynxModelDataOptimizePlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoPresetSizePlugin;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.plugin.DitoQualityParamPlugin;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.common.view.DitoLoadMoreModel;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.manager.DitoActionManager;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.BounceBehavior;
import com.bytedance.locallife.dito.interact.BounceExpandBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.interact.HeadUnfoldState;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.performance.DitoActionPerformancePlugin;
import com.bytedance.locallife.dito.performance.DitoComponentPerformancePlugin;
import com.bytedance.locallife.dito.performance.DitoPagePerformancePlugin;
import com.bytedance.locallife.dito.performance.DitoPluginPerformancePlugin;
import com.bytedance.locallife.host.tempo.view.DitoTempoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.bytedance.locallife.model.poi.resp.PoiServerAbmap;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageBackgroundView;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar;
import com.bytedance.locallife.poi.poidetail.container.component.NewPoiDetailLynxView;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessInteractPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.lynx.PoiLynxTabDitoPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorChunkMonitorPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.EnterprisePhoneAuthorizationFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailLynxView;
import com.ss.android.ugc.aweme.newdetail.component.PoiFloatTagDitoView;
import com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView;
import com.ss.android.ugc.aweme.newdetail.component.feed.PoiFeedScrollManager;
import com.ss.android.ugc.aweme.poi.bean.PoiRouterExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.ugc.component.NewPoiRateLynxView;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcSameUserRateFoldedView;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiUgcHorizontalTag;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcVideoPlayPlugin;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class AObjectS174S0100000_37 implements Observer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void onChanged$77(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        ((Function1) aObjectS174S0100000_37.l0).invoke(obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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
        }
    }

    public static final void onChanged$32(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        ((DitoTempoView) aObjectS174S0100000_37.l0).LJJJJLI();
    }

    public static final void onChanged$60(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        ((com.ss.android.ugc.aweme.newdetail.component.DitoTempoView) aObjectS174S0100000_37.l0).LJJL();
    }

    public AObjectS174S0100000_37(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void onChanged$10(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1909810zgm c1909810zgm = (C1909810zgm) obj;
        AbsDitoBaseLynxView absDitoBaseLynxView = (AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
        Intrinsics.checkNotNull(c1909810zgm);
        absDitoBaseLynxView.LJJZZI(c1909810zgm);
    }

    public static final void onChanged$12(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        if (obj instanceof C1906200zax) {
            ((ArrayList) ((DitoLynxModelDataOptimizePlugin) aObjectS174S0100000_37.l0).d).add(obj);
        }
    }

    public static final void onChanged$16(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1907990zdq it = (C1907990zdq) obj;
        com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView absDitoBaseLynxView = (com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        absDitoBaseLynxView.LJJLIL(it);
    }

    public static final void onChanged$18(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        if (obj instanceof C1906210zay) {
            ((ArrayList) ((com.bytedance.locallife.dito.common.plugin.DitoLynxModelDataOptimizePlugin) aObjectS174S0100000_37.l0).d).add(obj);
        }
    }

    public static final void onChanged$21(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        final BaseDitoView baseDitoView = (BaseDitoView) aObjectS174S0100000_37.l0;
        TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.0ziP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                baseDitoView.getDataCenter().LJZL().setValue(baseDitoView.LJJIIJ());
            }
        });
    }

    public static final void onChanged$41(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        NewPoiDetailLynxView newPoiDetailLynxView = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
        if (newPoiDetailLynxView.u2) {
            newPoiDetailLynxView.LJLZ("poiHeadShowPics", jSONObject);
        }
    }

    public static final void onChanged$76(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        ((PoiBusinessUgcVideoPlayPlugin) aObjectS174S0100000_37.l0).LJIIZILJ().LJI = null;
    }

    public static final void onChanged$8(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        final com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView baseDitoView = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aObjectS174S0100000_37.l0;
        TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.0ziO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                baseDitoView.getDataCenter().LJZI().setValue(baseDitoView.LJJIJIIJIL());
            }
        });
    }

    public AObjectS174S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$30(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        ((DitoPluginPerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().a = null;
        ((DitoPluginPerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJLIIIJJI().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$44(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        if (c1908520zeh != null) {
            str = c1908520zeh.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "REQUEST_SUCCESS")) {
            ((PoiLynxTabDitoPlugin) aObjectS174S0100000_37.l0).LJJIIJZLJL();
        }
    }

    public static final void onChanged$53(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        ((com.ss.android.ugc.aweme.dito.performance.DitoPluginPerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().a = null;
        ((com.ss.android.ugc.aweme.dito.performance.DitoPluginPerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJLIIIJILLIZJL().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$64(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        ((PoiDetailLynxView) aObjectS174S0100000_37.l0).LJLLILLLL();
        ((PoiDetailLynxView) aObjectS174S0100000_37.l0).LJLLI();
        ((PoiDetailLynxView) aObjectS174S0100000_37.l0).LJLLL();
    }

    public static final void onChanged$65(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        IPoiLynxKitDelegate iPoiLynxKitDelegate;
        JSONObject jSONObject = (JSONObject) obj;
        PoiDetailLynxView poiDetailLynxView = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
        if (poiDetailLynxView.y2 && (iPoiLynxKitDelegate = poiDetailLynxView.W) != null) {
            iPoiLynxKitDelegate.sendEvent("poiHeadShowPics", jSONObject);
        }
    }

    public static final void onChanged$67(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        PoiDetailLynxView poiDetailLynxView = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
        poiDetailLynxView.P3.put("onPoiNpsCardOpen", new JSONObject());
        CrashlyticsWrapper.log(4, "PoiDetailLynxView", "send js event, name: onPoiNpsCardOpen");
    }

    public static final void onChanged$69(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        int iOptInt = jSONObject.optInt("key_height_bottom_view");
        boolean z = true;
        if (jSONObject.optInt("key_status_bottom_view") != 1) {
            z = false;
        }
        PoiUgcCommentHeaderView poiUgcCommentHeaderView = (PoiUgcCommentHeaderView) aObjectS174S0100000_37.l0;
        if (!z) {
            iOptInt = 0;
        }
        poiUgcCommentHeaderView.H = iOptInt;
    }

    public static final void onChanged$70(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) throws JSONException {
        Map<String, ? extends Object> mapEmptyMap;
        JSONObject jSONObject = (JSONObject) obj;
        ILoaderDelegate delegate = ((C1905940zaX) aObjectS174S0100000_37.l0).getDelegate();
        if (delegate != null) {
            if (jSONObject != null) {
                mapEmptyMap = C396601Zh.LIZ(jSONObject);
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            delegate.LJFF("poiHeadShowPics", mapEmptyMap);
        }
    }

    public static final void onChanged$73(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        ((NewPoiRateLynxView) aObjectS174S0100000_37.l0).LJLLLL("onPoiNpsCardOpen", new JSONObject());
        CrashlyticsWrapper.log(4, "dito_component", "send js event, name: onPoiNpsCardOpen");
    }

    public static final void onChanged$19(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        if (c1908520zeh != null) {
            if (Intrinsics.areEqual(c1908520zeh.LIZ, "API_REQUEST_SUCCESS") || Intrinsics.areEqual(c1908520zeh.LIZ, "REQUEST_COMPLETE") || c1908520zeh.LIZ()) {
                DitoQualityParamPlugin ditoQualityParamPlugin = (DitoQualityParamPlugin) aObjectS174S0100000_37.l0;
                if (!ditoQualityParamPlugin.e) {
                    ditoQualityParamPlugin.e = true;
                    C1912220zkf.LJIILJJIL(ditoQualityParamPlugin.LJI(), 0L, new ALambdaS562S0200000_37((DitoQualityParamPlugin) aObjectS174S0100000_37.l0, aObjectS174S0100000_37, 65));
                }
            }
        }
    }

    public static final void onChanged$24(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1916070zqs c1916070zqs = ((DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).b;
        if (c1916070zqs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ditoActionTimingCollector");
            c1916070zqs = null;
        }
        DitoActionManager ditoActionManager = c1916070zqs.LIZ;
        ditoActionManager.getClass();
        ditoActionManager.LIZJ.remove(c1916070zqs);
        ((DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJLIIIJJI().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$25(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1916040zqp fmpData = (C1916040zqp) obj;
        Intrinsics.checkNotNullParameter(fmpData, "fmpData");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("==>onFmp fmpType:");
        sb.append(fmpData);
        c1916390zrO.i("DitoPerformance", StringBuilderCache.release(sb));
        DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) aObjectS174S0100000_37.l0;
        ditoComponentPerformancePlugin.b = fmpData.LIZ;
        ditoComponentPerformancePlugin.LIZLLL().LJJLIIIJJI().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$27(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C2400691Irg c2400691Irg;
        C2400681Irf c2400681IrfLIZLLL;
        if ((obj instanceof C2400691Irg) && (c2400691Irg = (C2400691Irg) obj) != null) {
            DitoPagePerformancePlugin ditoPagePerformancePlugin = (DitoPagePerformancePlugin) aObjectS174S0100000_37.l0;
            C1916060zqr c1916060zqr = (C1916060zqr) CollectionsKt___CollectionsKt.lastOrNull(ditoPagePerformancePlugin.d.LIZ);
            if (c1916060zqr != null && (c2400681IrfLIZLLL = c1916060zqr.LIZLLL()) != null) {
                c2400681IrfLIZLLL.LIZIZ(c2400691Irg);
            }
            ditoPagePerformancePlugin.c.LJIIIIZZ(c2400691Irg);
            ditoPagePerformancePlugin.LIZLLL().LJJLJ(0, "http_request_info").removeObserver(aObjectS174S0100000_37);
        }
    }

    public static final void onChanged$35(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        JSONObject jSONObject = (JSONObject) obj;
        PoiBundle poiBundle = ((C207574164j) aObjectS174S0100000_37.l0).v;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, jSONObject.optString("poi_id"))) {
            ((C207574164j) aObjectS174S0100000_37.l0).H0 = jSONObject;
        }
    }

    public static final void onChanged$36(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        JSONObject jSONObject = (JSONObject) obj;
        PoiBundle poiBundle = ((PoiQuickPageBackgroundView) aObjectS174S0100000_37.l0).x;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, jSONObject.optString("poi_id"))) {
            ((PoiQuickPageBackgroundView) aObjectS174S0100000_37.l0).H0 = jSONObject;
        }
    }

    public static final void onChanged$47(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1916080zqt c1916080zqt = ((com.ss.android.ugc.aweme.dito.performance.DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).b;
        if (c1916080zqt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ditoActionTimingCollector");
            c1916080zqt = null;
        }
        com.bytedance.ies.ugc.aweme.dito.core.manager.DitoActionManager ditoActionManager = c1916080zqt.LIZ;
        ditoActionManager.getClass();
        ditoActionManager.LIZJ.remove(c1916080zqt);
        ((com.ss.android.ugc.aweme.dito.performance.DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJLIIIJILLIZJL().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$48(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1906790zbu fmpData = (C1906790zbu) obj;
        Intrinsics.checkNotNullParameter(fmpData, "fmpData");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("==>onFmp fmpType:");
        sb.append(fmpData);
        c1916670zrq.i("DitoPerformance", StringBuilderCache.release(sb));
        com.ss.android.ugc.aweme.dito.performance.DitoComponentPerformancePlugin ditoComponentPerformancePlugin = (com.ss.android.ugc.aweme.dito.performance.DitoComponentPerformancePlugin) aObjectS174S0100000_37.l0;
        ditoComponentPerformancePlugin.b = fmpData.LIZ;
        ditoComponentPerformancePlugin.LIZLLL().LJJLIIIJILLIZJL().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$50(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C2400701Irh c2400701Irh;
        C2400711Iri c2400711IriLIZLLL;
        if ((obj instanceof C2400701Irh) && (c2400701Irh = (C2400701Irh) obj) != null) {
            com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin ditoPagePerformancePlugin = (com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0;
            C1916050zqq c1916050zqq = (C1916050zqq) CollectionsKt___CollectionsKt.lastOrNull(ditoPagePerformancePlugin.d.LIZ);
            if (c1916050zqq != null && (c2400711IriLIZLLL = c1916050zqq.LIZLLL()) != null) {
                c2400711IriLIZLLL.LIZIZ(c2400701Irh);
            }
            ditoPagePerformancePlugin.c.LJIIIIZZ(c2400701Irh);
            ditoPagePerformancePlugin.LIZLLL().LJJLIL(0, "http_request_info").removeObserver(aObjectS174S0100000_37);
        }
    }

    public static final void onChanged$58(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String string = (String) obj;
        EnterprisePhoneAuthorizationFragment enterprisePhoneAuthorizationFragment = (EnterprisePhoneAuthorizationFragment) aObjectS174S0100000_37.l0;
        Intrinsics.checkNotNull(string);
        enterprisePhoneAuthorizationFragment.realPhone = string;
        TextView requestPhoneNumberTv = ((EnterprisePhoneAuthorizationFragment) aObjectS174S0100000_37.l0).getRequestPhoneNumberTv();
        if (requestPhoneNumberTv != null) {
            if (string.length() == 11) {
                string = StringsKt__StringsKt.replaceRange((CharSequence) string, 3, 7, (CharSequence) "****").toString();
            }
            requestPhoneNumberTv.setText(string);
        }
    }

    public static final void onChanged$59(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        boolean z;
        String str;
        if (((String) obj).length() == 11) {
            z = true;
        } else {
            z = false;
        }
        TextView getCodeButton = ((EnterprisePhoneAuthorizationFragment) aObjectS174S0100000_37.l0).getGetCodeButton();
        if (getCodeButton != null) {
            getCodeButton.setEnabled(z);
        }
        TextView getCodeButton2 = ((EnterprisePhoneAuthorizationFragment) aObjectS174S0100000_37.l0).getGetCodeButton();
        if (getCodeButton2 != null) {
            if (z) {
                str = "#FF161823";
            } else {
                str = "#57161823";
            }
            getCodeButton2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
    }

    public static final void onChanged$7(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1908530zei c1908530zei = (C1908530zei) obj;
        if (c1908530zei != null) {
            if (Intrinsics.areEqual(c1908530zei.LIZ, "API_REQUEST_SUCCESS") || Intrinsics.areEqual(c1908530zei.LIZ, "REQUEST_COMPLETE") || c1908530zei.LIZ()) {
                com.bytedance.ies.ugc.aweme.dito.config.DitoQualityParamPlugin ditoQualityParamPlugin = (com.bytedance.ies.ugc.aweme.dito.config.DitoQualityParamPlugin) aObjectS174S0100000_37.l0;
                if (!ditoQualityParamPlugin.e) {
                    ditoQualityParamPlugin.e = true;
                    DitoExtUtilsKt.LJIILJJIL(ditoQualityParamPlugin.LJ(), 0L, new ALambdaS562S0200000_37((com.bytedance.ies.ugc.aweme.dito.config.DitoQualityParamPlugin) aObjectS174S0100000_37.l0, aObjectS174S0100000_37, 29));
                }
            }
        }
    }

    public static final void onChanged$75(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        RecyclerView recyclerView;
        boolean zOptBoolean = ((JSONObject) obj).optBoolean("data");
        if (!zOptBoolean) {
            PoiFeedScrollManager poiFeedScrollManagerLJIIZILJ = ((PoiBusinessUgcVideoPlayPlugin) aObjectS174S0100000_37.l0).LJIIZILJ();
            DitoFragment ditoFragmentLIZIZ = ((PoiBusinessUgcVideoPlayPlugin) aObjectS174S0100000_37.l0).LIZIZ();
            if (ditoFragmentLIZIZ != null) {
                recyclerView = ditoFragmentLIZIZ.l;
            } else {
                recyclerView = null;
            }
            poiFeedScrollManagerLJIIZILJ.getClass();
            PoiFeedScrollManager.LJII(recyclerView);
            return;
        }
        ((PoiBusinessUgcVideoPlayPlugin) aObjectS174S0100000_37.l0).LJIIZILJ().LIZIZ = zOptBoolean;
    }

    public static final void onChanged$78(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        List list = (List) obj;
        C2193691Ama c2193691Ama = (C2193691Ama) aObjectS174S0100000_37.l0;
        if (list == null) {
            FrameLayout frameLayout = c2193691Ama.LJFF;
            if (frameLayout != null) {
                frameLayout.setBackground(C1900440zRf.LJ(R.drawable.__res_0x7f084beb));
                return;
            }
            return;
        }
        c2193691Ama.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, CollectionsKt___CollectionsKt.toIntArray(list));
        FrameLayout frameLayout2 = c2193691Ama.LJFF;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setBackground(gradientDrawable);
    }

    public static final void onChanged$0(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        Integer offset = (Integer) obj;
        if (!((C1918370zua) aObjectS174S0100000_37.l0).LJII) {
            Intrinsics.checkNotNullExpressionValue(offset, "offset");
            if (offset.intValue() > 0) {
                C1918370zua c1918370zua = (C1918370zua) aObjectS174S0100000_37.l0;
                if (c1918370zua.LJIIIZ < 3 && c1918370zua.LIZLLL != (-offset.intValue())) {
                    ((C1918370zua) aObjectS174S0100000_37.l0).LIZLLL = -offset.intValue();
                    ((C1918370zua) aObjectS174S0100000_37.l0).LJ = -offset.intValue();
                    ((C1918370zua) aObjectS174S0100000_37.l0).LIZJ = (-offset.intValue()) - 20;
                    C1918370zua c1918370zua2 = (C1918370zua) aObjectS174S0100000_37.l0;
                    c1918370zua2.LJI = (c1918370zua2.LJ + c1918370zua2.LJFF) / 2;
                }
            }
        }
    }

    public static final void onChanged$1(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        PoiQuickPageNavigationBar poiQuickPageNavigationBar;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar2;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar3;
        Integer num = (Integer) obj;
        BaseDitoView<?> baseDitoView = ((C1918370zua) aObjectS174S0100000_37.l0).LIZ;
        if (((baseDitoView instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar3 = (PoiQuickPageNavigationBar) baseDitoView) != null && Intrinsics.areEqual(poiQuickPageNavigationBar3.getPageLayoutStyle(), ProfileManager.VERSION)) || num == null) {
            return;
        }
        if (num.intValue() == 4) {
            BaseDitoView<?> baseDitoView2 = ((C1918370zua) aObjectS174S0100000_37.l0).LIZ;
            if (!(baseDitoView2 instanceof PoiQuickPageNavigationBar) || (poiQuickPageNavigationBar2 = (PoiQuickPageNavigationBar) baseDitoView2) == null) {
                return;
            }
            poiQuickPageNavigationBar2.LJJJJLL(0.0f);
            return;
        }
        if (num.intValue() != 6) {
            return;
        }
        BaseDitoView<?> baseDitoView3 = ((C1918370zua) aObjectS174S0100000_37.l0).LIZ;
        if (!(baseDitoView3 instanceof PoiQuickPageNavigationBar) || (poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) baseDitoView3) == null) {
            return;
        }
        poiQuickPageNavigationBar.LJJJJLL(1.0f);
    }

    public static final void onChanged$14(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String sessionId;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        DitoPageInfo ditoPageInfo = ((AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).LJI().f;
        String str = null;
        if (ditoPageInfo != null) {
            sessionId = ditoPageInfo.getSessionId();
        } else {
            sessionId = null;
        }
        sb.append(sessionId);
        sb.append(" loadCount++ ");
        sb.append(obj);
        sb.append(" url: ");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.locallife.dito.core.BaseDitoView<*>?, com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate>");
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = ((com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) ((Pair) obj).getSecond()).getCubeContext().LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            str = cubeInternalSchemaModelLIZJ.originSchema;
        }
        sb.append(str);
        c1916390zrO.i("AbsDitoFmpPlugin", StringBuilderCache.release(sb));
        if (((AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).LJ().LJJLIIIJJI().getValue() == null) {
            ((AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).h++;
        }
    }

    public static final void onChanged$15(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String sessionId;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        DitoPageInfo ditoPageInfo = ((AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).LJI().f;
        String str = null;
        if (ditoPageInfo != null) {
            sessionId = ditoPageInfo.getSessionId();
        } else {
            sessionId = null;
        }
        sb.append(sessionId);
        sb.append(" loadedCount++ ");
        sb.append(obj);
        sb.append(" url: ");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.locallife.dito.core.BaseDitoView<*>?, com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate>");
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = ((com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) ((Pair) obj).getSecond()).getCubeContext().LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            str = cubeInternalSchemaModelLIZJ.originSchema;
        }
        sb.append(str);
        c1916390zrO.i("AbsDitoFmpPlugin", StringBuilderCache.release(sb));
        if (((AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).LJ().LJJLIIIJJI().getValue() == null) {
            ((AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).j++;
        }
    }

    public static final void onChanged$20(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String strLJI;
        BaseDitoModel<?> baseDitoModel;
        C1909570zgO c1909570zgO = (C1909570zgO) obj;
        C2262808n1 c2262808n1LIZJ = ((DitoLoadMoreModel) aObjectS174S0100000_37.l0).LIZJ();
        if (c2262808n1LIZJ != null) {
            int iLJFF = c2262808n1LIZJ.LJFF();
            C2262808n1 c2262808n1LIZJ2 = ((DitoLoadMoreModel) aObjectS174S0100000_37.l0).LIZJ();
            if (c2262808n1LIZJ2 != null && (strLJI = c2262808n1LIZJ2.LJI()) != null && (baseDitoModel = c1909570zgO.LIZIZ) != null) {
                DitoLoadMoreModel ditoLoadMoreModel = (DitoLoadMoreModel) aObjectS174S0100000_37.l0;
                C1910330zhc c1910330zhc = baseDitoModel.LIZIZ;
                ditoLoadMoreModel.getClass();
                Pair pairLJIIJ = DitoLoadMoreModel.LJIIJ(c1910330zhc, strLJI);
                if (pairLJIIJ != null) {
                    Object first = pairLJIIJ.getFirst();
                    C1910330zhc c1910330zhc2 = (C1910330zhc) pairLJIIJ.getSecond();
                    if (c1910330zhc2.LIZLLL.indexOf(first) >= c1910330zhc2.LIZLLL.size() - iLJFF) {
                        ((DitoLoadMoreModel) aObjectS174S0100000_37.l0).LJIIJJI.onChanged(Boolean.TRUE);
                    }
                }
            }
        }
    }

    public static final void onChanged$23(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        if (((DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).d) {
            Dito dito = Dito.LIZ;
            InterfaceC1916280zrD interfaceC1916280zrD = (InterfaceC1916280zrD) Dito.LIZ().LIZ(InterfaceC1916280zrD.class);
            if (interfaceC1916280zrD != null) {
                interfaceC1916280zrD.LIZ("dito_action_performance_chain_statics_full", ((DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).LJII(true));
            }
        }
        Dito dito2 = Dito.LIZ;
        InterfaceC1916280zrD interfaceC1916280zrD2 = (InterfaceC1916280zrD) Dito.LIZ().LIZ(InterfaceC1916280zrD.class);
        if (interfaceC1916280zrD2 != null) {
            interfaceC1916280zrD2.LIZ("dito_action_performance_chain_statics", ((DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).LJII(false));
        }
        ((DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJLIIIIJ().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$34(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        if (c1908520zeh != null) {
            str = c1908520zeh.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "REQUEST_SUCCESS")) {
            ((C1916460zrV) aObjectS174S0100000_37.l0).LJJJJIZL();
            Disposable disposableSubscribe = Observable.timer(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((C1916460zrV) aObjectS174S0100000_37.l0, 27), new Consumer() { // from class: X.01c2
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj2);
                }
            });
            List<Disposable> list = ((C1916460zrV) aObjectS174S0100000_37.l0).H;
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "this");
            ((ArrayList) list).add(disposableSubscribe);
        }
    }

    public static final void onChanged$40(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) throws JSONException {
        Integer it = (Integer) obj;
        NewPoiDetailLynxView newPoiDetailLynxView = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        newPoiDetailLynxView.x2 = it.intValue();
        if (it.intValue() == 4 || it.intValue() == 6) {
            ((NewPoiDetailLynxView) aObjectS174S0100000_37.l0).v2 = it.intValue();
        }
        NewPoiDetailLynxView newPoiDetailLynxView2 = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
        if (newPoiDetailLynxView2.p2 && newPoiDetailLynxView2.LJLJJLL("poi_page_scroll_state") > 0) {
            NewPoiDetailLynxView newPoiDetailLynxView3 = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", it.intValue());
            newPoiDetailLynxView3.LJLZ("poi_page_scroll_state", jSONObject);
        }
    }

    public static final void onChanged$42(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) throws JSONException {
        NewPoiDetailLynxView newPoiDetailLynxView = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
        if (newPoiDetailLynxView.u2 && !newPoiDetailLynxView.G2) {
            newPoiDetailLynxView.LJJLIIIJILLIZJL();
            NewPoiDetailLynxView newPoiDetailLynxView2 = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
            newPoiDetailLynxView2.G2 = true;
            JSONObject jSONObject = new JSONObject();
            NewPoiDetailLynxView newPoiDetailLynxView3 = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
            jSONObject.put("type", UGCMonitor.EVENT_COMMENT);
            String str = newPoiDetailLynxView3.getDitoViewModel().z.get("dito_trace_session_id");
            if (str == null) {
                str = "";
            }
            jSONObject.put("trace_session_id", str);
            newPoiDetailLynxView2.LJLZ("doIntentAction", jSONObject);
        }
    }

    public static final void onChanged$46(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        if (((com.ss.android.ugc.aweme.dito.performance.DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).d) {
            com.bytedance.ies.ugc.aweme.dito.Dito dito = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ;
            InterfaceC1916270zrC interfaceC1916270zrC = (InterfaceC1916270zrC) com.bytedance.ies.ugc.aweme.dito.Dito.LIZ().LIZ(InterfaceC1916270zrC.class);
            if (interfaceC1916270zrC != null) {
                interfaceC1916270zrC.LIZ("dito_action_performance_chain_statics_full", ((com.ss.android.ugc.aweme.dito.performance.DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).LJII(true));
            }
        }
        com.bytedance.ies.ugc.aweme.dito.Dito dito2 = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ;
        InterfaceC1916270zrC interfaceC1916270zrC2 = (InterfaceC1916270zrC) com.bytedance.ies.ugc.aweme.dito.Dito.LIZ().LIZ(InterfaceC1916270zrC.class);
        if (interfaceC1916270zrC2 != null) {
            interfaceC1916270zrC2.LIZ("dito_action_performance_chain_statics", ((com.ss.android.ugc.aweme.dito.performance.DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).LJII(false));
        }
        ((com.ss.android.ugc.aweme.dito.performance.DitoActionPerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJLI().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$54(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String sessionId;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo ditoPageInfo = ((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).LJ().f;
        String str = null;
        if (ditoPageInfo != null) {
            sessionId = ditoPageInfo.getSessionId();
        } else {
            sessionId = null;
        }
        sb.append(sessionId);
        sb.append(" loadCount++ ");
        sb.append(obj);
        sb.append(" url: ");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<*>?, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate>");
        com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = ((IPoiLynxKitDelegate) ((Pair) obj).getSecond()).getCubeContext().LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            str = cubeInternalSchemaModelLIZJ.originSchema;
        }
        sb.append(str);
        c1916670zrq.i("AbsDitoFmpPlugin", StringBuilderCache.release(sb));
        if (((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).LIZ().LJJLIIIJILLIZJL().getValue() == null) {
            ((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).h++;
        }
    }

    public static final void onChanged$55(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String sessionId;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo ditoPageInfo = ((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).LJ().f;
        String str = null;
        if (ditoPageInfo != null) {
            sessionId = ditoPageInfo.getSessionId();
        } else {
            sessionId = null;
        }
        sb.append(sessionId);
        sb.append(" loadedCount++ ");
        sb.append(obj);
        sb.append(" url: ");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<*>?, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate>");
        com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = ((IPoiLynxKitDelegate) ((Pair) obj).getSecond()).getCubeContext().LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            str = cubeInternalSchemaModelLIZJ.originSchema;
        }
        sb.append(str);
        c1916670zrq.i("AbsDitoFmpPlugin", StringBuilderCache.release(sb));
        if (((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).LIZ().LJJLIIIJILLIZJL().getValue() == null) {
            ((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS174S0100000_37.l0).j++;
        }
    }

    public static final void onChanged$56(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i;
        C1908080zdz c1908080zdz = (C1908080zdz) obj;
        if (c1908080zdz != null) {
            String str2 = c1908080zdz.LIZLLL;
            C1909060zfZ model = ((PoiDetailTagDitoView) aObjectS174S0100000_37.l0).getModel();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
            if (model != null) {
                str = model.LIZIZ.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                PoiDetailTagDitoView poiDetailTagDitoView = (PoiDetailTagDitoView) aObjectS174S0100000_37.l0;
                FrameLayout frameLayout = poiDetailTagDitoView.y;
                if (frameLayout != null) {
                    Context context = poiDetailTagDitoView.getContext();
                    if (c1908080zdz.LIZJ) {
                        i = R.color.__res_0x7f060226;
                    } else {
                        i = R.color.transparent;
                    }
                    frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                }
                if (c1908080zdz.LIZJ) {
                    RecyclerView recyclerView = ((PoiDetailTagDitoView) aObjectS174S0100000_37.l0).z;
                    if (recyclerView != null) {
                        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams2.bottomMargin = DimensUtilKt.LIZ(10);
                            marginLayoutParams3 = marginLayoutParams2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams3);
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView2 = ((PoiDetailTagDitoView) aObjectS174S0100000_37.l0).z;
                if (recyclerView2 == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = recyclerView2.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.bottomMargin = 0;
                    marginLayoutParams3 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, marginLayoutParams3);
            }
        }
    }

    public static final void onChanged$57(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        C1908530zei c1908530zei = (C1908530zei) obj;
        if (c1908530zei != null) {
            str = c1908530zei.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "REQUEST_SUCCESS")) {
            ((C1916490zrY) aObjectS174S0100000_37.l0).LJJJJZI();
            Disposable disposableSubscribe = Observable.timer(100L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37((C1916490zrY) aObjectS174S0100000_37.l0, 362), 33), new AConsumerS124S0100000_37((Function1) AFLambdaS356S0000000_4.get$arr$(241), 33));
            List<Disposable> list = ((C1916490zrY) aObjectS174S0100000_37.l0).H;
            Intrinsics.checkNotNull(disposableSubscribe);
            ((ArrayList) list).add(disposableSubscribe);
        }
    }

    public static final void onChanged$61(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) throws JSONException {
        View viewRealView;
        PoiDetailLynxView poiDetailLynxView = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = poiDetailLynxView.W;
        if (iPoiLynxKitDelegate != null) {
            viewRealView = iPoiLynxKitDelegate.realView();
        } else {
            viewRealView = null;
        }
        if (poiDetailLynxView.LJLJLLL(viewRealView)) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = ((PoiDetailLynxView) aObjectS174S0100000_37.l0).W;
            if (iPoiLynxKitDelegate2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isPage", true);
                jSONObject.put("enableVideoAutoPlay", !FloatWindowHelper.LIZJ());
                iPoiLynxKitDelegate2.sendEvent("onCompleteShow", jSONObject);
            }
            PoiDetailLynxView poiDetailLynxView2 = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
            poiDetailLynxView2.y1 = true;
            poiDetailLynxView2.C1 = false;
        }
    }

    public static final void onChanged$63(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) throws JSONException {
        IPoiLynxKitDelegate iPoiLynxKitDelegate;
        Integer num = (Integer) obj;
        PoiDetailLynxView poiDetailLynxView = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
        Intrinsics.checkNotNull(num);
        poiDetailLynxView.b2 = num.intValue();
        if (num.intValue() == 4 || num.intValue() == 6) {
            ((PoiDetailLynxView) aObjectS174S0100000_37.l0).V1 = num.intValue();
        }
        PoiDetailLynxView poiDetailLynxView2 = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
        if (poiDetailLynxView2.T1 && poiDetailLynxView2.LJLJJLL("poi_page_scroll_state") > 0 && (iPoiLynxKitDelegate = ((PoiDetailLynxView) aObjectS174S0100000_37.l0).W) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", num.intValue());
            iPoiLynxKitDelegate.sendEvent("poi_page_scroll_state", jSONObject);
        }
    }

    public static final void onChanged$66(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) throws JSONException {
        PoiDetailLynxView poiDetailLynxView = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
        if (poiDetailLynxView.y2 && !poiDetailLynxView.G2) {
            poiDetailLynxView.LJLL();
            PoiDetailLynxView poiDetailLynxView2 = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
            poiDetailLynxView2.G2 = true;
            IPoiLynxKitDelegate iPoiLynxKitDelegate = poiDetailLynxView2.W;
            if (iPoiLynxKitDelegate != null) {
                JSONObject jSONObject = new JSONObject();
                PoiDetailLynxView poiDetailLynxView3 = (PoiDetailLynxView) aObjectS174S0100000_37.l0;
                jSONObject.put("type", UGCMonitor.EVENT_COMMENT);
                String str = poiDetailLynxView3.getDitoViewModel().y.get("dito_trace_session_id");
                if (str == null) {
                    str = "";
                }
                jSONObject.put("trace_session_id", str);
                iPoiLynxKitDelegate.sendEvent("doIntentAction", jSONObject);
            }
        }
    }

    public static final void onChanged$71(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1905940zaX c1905940zaX = (C1905940zaX) aObjectS174S0100000_37.l0;
        if (!c1905940zaX.Q) {
            c1905940zaX.LJJLI();
            C1905940zaX c1905940zaX2 = (C1905940zaX) aObjectS174S0100000_37.l0;
            c1905940zaX2.Q = true;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("type", UGCMonitor.EVENT_COMMENT);
            String str = ((C1905940zaX) aObjectS174S0100000_37.l0).getDitoViewModel().y.get("dito_trace_session_id");
            if (str == null) {
                str = "";
            }
            pairArr[1] = TuplesKt.to("trace_session_id", str);
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            ILoaderDelegate delegate = c1905940zaX2.getDelegate();
            if (delegate != null) {
                if (mapMapOf == null) {
                    mapMapOf = MapsKt__MapsKt.emptyMap();
                }
                delegate.LJFF("doIntentAction", mapMapOf);
            }
        }
    }

    public static final void onChanged$2(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        C1878740ysf c1878740ysf = (C1878740ysf) obj;
        if (StringExtKt.isNotNullOrEmpty(c1878740ysf.a)) {
            FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI = (FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0;
            if (formatLiveVideoContentPlayerUI.isFirstLoad) {
                formatLiveVideoContentPlayerUI.loadImageToBottom(c1878740ysf.a);
                ((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0).isFirstLoad = false;
            }
        }
        int i = c1878740ysf.c;
        if (i != 2) {
            if (i == 3) {
                HSImageView hSImageView = ((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0).bottomImageView;
                if (hSImageView != null) {
                    hSImageView.setVisibility(0);
                }
                HSImageView hSImageView2 = ((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0).topImageView;
                if (hSImageView2 != null) {
                    hSImageView2.setVisibility(0);
                }
                String str = c1878740ysf.b;
                if (str != null && str.length() != 0) {
                    ((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0).cancelCurrentJob();
                    if (c1878740ysf.d) {
                        FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI2 = (FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0;
                        formatLiveVideoContentPlayerUI2.currentJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(formatLiveVideoContentPlayerUI2.getLifecycleOwner()), null, null, new FormatLiveVideoContentPlayerUI$onViewCreated$2$1((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0, c1878740ysf, null), 3, null);
                    } else {
                        FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI3 = (FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0;
                        formatLiveVideoContentPlayerUI3.currentJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(formatLiveVideoContentPlayerUI3.getLifecycleOwner()), null, null, new FormatLiveVideoContentPlayerUI$onViewCreated$2$2((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0, c1878740ysf, null), 3, null);
                        FrameLayout frameLayout = ((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0).videoContainerFrameLayout;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(8);
                        }
                    }
                } else {
                    return;
                }
            }
        } else {
            FrameLayout frameLayout2 = ((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0).videoContainerFrameLayout;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            HSImageView hSImageView3 = ((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0).bottomImageView;
            if (hSImageView3 != null) {
                hSImageView3.setVisibility(8);
            }
            HSImageView hSImageView4 = ((FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0).topImageView;
            if (hSImageView4 != null) {
                hSImageView4.setVisibility(8);
            }
        }
        FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI4 = (FormatLiveVideoContentPlayerUI) aObjectS174S0100000_37.l0;
        formatLiveVideoContentPlayerUI4.currentBgUri = c1878740ysf.b;
        formatLiveVideoContentPlayerUI4.currentBgType = c1878740ysf.c;
    }

    public static final void onChanged$22(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        ViewGroup viewGroup;
        DitoNode ditoNode;
        C1279420jI1 data;
        JsonObject jsonObject;
        JsonElement jsonElement;
        String asString;
        BaseDitoModel model;
        String str2;
        C1908100ze1 c1908100ze1 = (C1908100ze1) obj;
        Intrinsics.checkNotNull(c1908100ze1);
        String str3 = c1908100ze1.LIZLLL;
        BaseDitoModel model2 = ((BaseDitoView) aObjectS174S0100000_37.l0).getModel();
        if (model2 != null) {
            str = model2.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str3, str) && (viewGroup = c1908100ze1.LIZIZ) != null) {
            if (((BaseDitoView) aObjectS174S0100000_37.l0).LJJIJLIJ()) {
                if (c1908100ze1.LIZJ) {
                    C1915930zqe<C1907990zdq> c1915930zqeLJJJJLL = ((BaseDitoView) aObjectS174S0100000_37.l0).getDataCenter().LJJJJLL();
                    BaseDitoView baseDitoView = (BaseDitoView) aObjectS174S0100000_37.l0;
                    String str4 = c1908100ze1.LIZLLL;
                    if (baseDitoView.p == null) {
                        synchronized (baseDitoView.q) {
                            if (baseDitoView.p == null) {
                                baseDitoView.p = new AObjectS76S1200000_37(viewGroup, baseDitoView, str4, 1);
                            }
                        }
                    }
                    AObjectS76S1200000_37 aObjectS76S1200000_37 = baseDitoView.p;
                    Intrinsics.checkNotNull(aObjectS76S1200000_37);
                    c1915930zqeLJJJJLL.observe(baseDitoView, aObjectS76S1200000_37);
                } else {
                    BaseDitoView baseDitoView2 = (BaseDitoView) aObjectS174S0100000_37.l0;
                    AObjectS76S1200000_37 aObjectS76S1200000_372 = baseDitoView2.p;
                    if (aObjectS76S1200000_372 != null) {
                        baseDitoView2.getDataCenter().LJJJJLL().removeObserver(aObjectS76S1200000_372);
                    }
                    ((BaseDitoView) aObjectS174S0100000_37.l0).p = null;
                }
            }
            BaseDitoView baseDitoView3 = (BaseDitoView) aObjectS174S0100000_37.l0;
            boolean z = c1908100ze1.LIZJ;
            BaseDitoModel model3 = baseDitoView3.getModel();
            if (model3 != null && (ditoNode = model3.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (jsonElement = jsonObject.get("stick_node_background_color")) != null && (asString = jsonElement.getAsString()) != null && asString.length() != 0 && (model = baseDitoView3.getModel()) != null && (str2 = model.LIZIZ.LIZIZ) != null) {
                if (z) {
                    baseDitoView3.getDataCenter().LL().setValue(new C1908110ze2(str2, asString));
                } else if (!z) {
                    baseDitoView3.getDataCenter().LL().setValue(new C1908110ze2(str2, null));
                }
            }
        }
    }

    public static final void onChanged$28(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        Map linkedHashMap;
        ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LJII(null);
        Dito dito = Dito.LIZ;
        InterfaceC1916280zrD interfaceC1916280zrD = (InterfaceC1916280zrD) Dito.LIZ().LIZ(InterfaceC1916280zrD.class);
        if (interfaceC1916280zrD != null) {
            DitoPagePerformancePlugin ditoPagePerformancePlugin = (DitoPagePerformancePlugin) aObjectS174S0100000_37.l0;
            ditoPagePerformancePlugin.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            C1915800zqR.LIZLLL(linkedHashMap2, ditoPagePerformancePlugin.LJFF());
            C1916150zr0 c1916150zr0 = ditoPagePerformancePlugin.c;
            Gson gson = C1912680zlP.LIZJ();
            Intrinsics.checkNotNullParameter(c1916150zr0, "<this>");
            Intrinsics.checkNotNullParameter(gson, "gson");
            try {
                Object objFromJson = gson.fromJson(GsonProtectorUtils.toJson(gson, c1916150zr0), new TypeToken<Map<String, Object>>() { // from class: X.01lo
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n        gson.fromJson(…nString, typeToken)\n    }");
                linkedHashMap = (Map) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.pe.ExtUtilsKt", "tma", "java/lang/Exception", ProfileManager.VERSION);
                C1916390zrO.LIZ.e("DitoPerformance", "toMap parse error," + c1916150zr0 + ',' + e.getMessage());
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap2.putAll(linkedHashMap);
            C1916230zr8 c1916230zr8 = ditoPagePerformancePlugin.d;
            c1916230zr8.getClass();
            linkedHashMap2.put("page_detail", c1916230zr8.LIZIZ);
            interfaceC1916280zrD.LIZ("dito_performance_chain_statics", C1915800zqR.LJI(linkedHashMap2));
        }
        ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJLIIIIJ().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$29(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        FrameLayout frameLayoutKW;
        C1916130zqy c1916130zqyLIZJ;
        Long lLIZ = null;
        if (((C1908940zfN) obj).LIZ) {
            ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LJII(null);
            C1916060zqr c1916060zqrLIZ = ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).d.LIZ();
            if (c1916060zqrLIZ != null && (c1916130zqyLIZJ = c1916060zqrLIZ.LIZJ()) != null) {
                c1916130zqyLIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()));
                return;
            }
            return;
        }
        if (((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).c.LIZJ() == null && (frameLayoutKW = ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LJ().kW()) != null) {
            final DitoPagePerformancePlugin ditoPagePerformancePlugin = (DitoPagePerformancePlugin) aObjectS174S0100000_37.l0;
            TimonTransmit.android_view_View_post(frameLayoutKW, new Runnable() { // from class: X.0zr6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ditoPagePerformancePlugin.c.LJI(Long.valueOf(System.currentTimeMillis()));
                }
            });
        }
        C1916230zr8 c1916230zr8 = ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).d;
        C1916060zqr c1916060zqrPoll = c1916230zr8.LIZ.poll();
        if (c1916060zqrPoll == null) {
            return;
        }
        c1916230zr8.LIZIZ.add(c1916060zqrPoll);
        C1916130zqy c1916130zqyLIZJ2 = c1916060zqrPoll.LIZJ();
        if (c1916130zqyLIZJ2 == null) {
            return;
        }
        C1916130zqy c1916130zqyLIZJ3 = c1916060zqrPoll.LIZJ();
        if (c1916130zqyLIZJ3 != null) {
            lLIZ = c1916130zqyLIZJ3.LIZ();
        }
        c1916130zqyLIZJ2.LIZIZ(C1915800zqR.LIZ(lLIZ, Long.valueOf(System.currentTimeMillis())));
    }

    public static final void onChanged$33(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i;
        C1908100ze1 c1908100ze1 = (C1908100ze1) obj;
        if (c1908100ze1 != null) {
            String str2 = c1908100ze1.LIZLLL;
            C1908990zfS model = ((com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView) aObjectS174S0100000_37.l0).getModel();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
            if (model != null) {
                str = model.LIZIZ.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView poiDetailTagDitoView = (com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView) aObjectS174S0100000_37.l0;
                FrameLayout frameLayout = poiDetailTagDitoView.y;
                if (frameLayout != null) {
                    Context context = poiDetailTagDitoView.getContext();
                    if (c1908100ze1.LIZJ) {
                        i = R.color.__res_0x7f060226;
                    } else {
                        i = R.color.transparent;
                    }
                    frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                }
                if (c1908100ze1.LIZJ) {
                    RecyclerView recyclerView = ((com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView) aObjectS174S0100000_37.l0).z;
                    if (recyclerView != null) {
                        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams2.bottomMargin = (int) UIUtils.dip2Px(((com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView) aObjectS174S0100000_37.l0).getContext(), 10.0f);
                            marginLayoutParams3 = marginLayoutParams2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams3);
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView2 = ((com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView) aObjectS174S0100000_37.l0).z;
                if (recyclerView2 == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = recyclerView2.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.bottomMargin = 0;
                    marginLayoutParams3 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, marginLayoutParams3);
            }
        }
    }

    public static final void onChanged$37(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        HeadUnfoldState headUnfoldState;
        int i;
        CustomBottomBehavior customBottomBehavior;
        CustomBottomBehavior customBottomBehavior2;
        Integer rvTop = (Integer) obj;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = ((C1914710zog) aObjectS174S0100000_37.l0).getDitoViewModel().a.gW();
        HeadUnfoldState headUnfoldState2 = null;
        if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior2 = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
            headUnfoldState = customBottomBehavior2.B;
        } else {
            headUnfoldState = null;
        }
        if (headUnfoldState == HeadUnfoldState.STATE_HEAD_UNFOLD) {
            C1914710zog c1914710zog = (C1914710zog) aObjectS174S0100000_37.l0;
            FrameLayout.LayoutParams layoutParams = c1914710zog.y;
            if (layoutParams.height != 1) {
                layoutParams.height = 1;
                View view = c1914710zog.v;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    return;
                }
                return;
            }
            return;
        }
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2 = ((C1914710zog) aObjectS174S0100000_37.l0).getDitoViewModel().a.gW();
        if ((abstractInteractBehaviorGW2 instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW2) != null) {
            headUnfoldState2 = customBottomBehavior.B;
        }
        if (headUnfoldState2 == HeadUnfoldState.STATE_HEAD_TRANSITION) {
            C1914710zog c1914710zog2 = (C1914710zog) aObjectS174S0100000_37.l0;
            FrameLayout.LayoutParams layoutParams2 = c1914710zog2.y;
            int i2 = layoutParams2.height;
            int i3 = c1914710zog2.x;
            if (i2 != i3) {
                layoutParams2.height = i3;
                View view2 = c1914710zog2.v;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                }
            }
            View view3 = ((C1914710zog) aObjectS174S0100000_37.l0).v;
            if (view3 == null) {
                return;
            }
            view3.setAlpha(1.0f);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(rvTop, "rvTop");
        int iIntValue = rvTop.intValue();
        C1914710zog c1914710zog3 = (C1914710zog) aObjectS174S0100000_37.l0;
        if (iIntValue <= c1914710zog3.z) {
            View view4 = c1914710zog3.v;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
        } else {
            int iIntValue2 = rvTop.intValue();
            C1914710zog c1914710zog4 = (C1914710zog) aObjectS174S0100000_37.l0;
            if (iIntValue2 >= c1914710zog4.A) {
                View view5 = c1914710zog4.v;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
            } else {
                float fIntValue = (r1 - rvTop.intValue()) * 1.0f;
                float f = 1 - (fIntValue / r1.B);
                View view6 = ((C1914710zog) aObjectS174S0100000_37.l0).v;
                if (view6 != null) {
                    view6.setAlpha(f);
                }
            }
        }
        C1914710zog c1914710zog5 = (C1914710zog) aObjectS174S0100000_37.l0;
        int iIntValue3 = rvTop.intValue();
        if (iIntValue3 <= c1914710zog5.z) {
            i = c1914710zog5.w;
        } else {
            if (iIntValue3 >= c1914710zog5.A) {
                i = c1914710zog5.x;
            } else {
                i = (int) (c1914710zog5.x * (1 - (((r0 - iIntValue3) * 1.0f) / c1914710zog5.B)));
                int i4 = c1914710zog5.w;
                if (i < i4) {
                    i = i4;
                }
            }
        }
        C1914710zog c1914710zog6 = (C1914710zog) aObjectS174S0100000_37.l0;
        FrameLayout.LayoutParams layoutParams3 = c1914710zog6.y;
        if (layoutParams3.height == i) {
            return;
        }
        layoutParams3.height = i;
        View view7 = c1914710zog6.v;
        if (view7 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams3);
    }

    public static final void onChanged$38(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        int iOptInt = ((JSONObject) obj).optInt("break_point_width", 0);
        if (iOptInt > 0) {
            double dLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(iOptInt));
            DuxWindowAdaptManager.INSTANCE.getClass();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt((dLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100);
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL = ((NewPoiDetailLynxView) aObjectS174S0100000_37.l0).LJJJLL();
            if (iPoiLynxKitDelegateLJJJLL != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateGlobalProps$default(iPoiLynxKitDelegateLJJJLL, MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt)))), TuplesKt.to("contentWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt)))), TuplesKt.to("cubeScreenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iOptInt)))), TuplesKt.to("padAndFoldPercent", Integer.valueOf(iRoundToInt))), null, 2, null);
            }
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegateLJJJLL2 = ((NewPoiDetailLynxView) aObjectS174S0100000_37.l0).LJJJLL();
            if (iPoiLynxKitDelegateLJJJLL2 != null) {
                iPoiLynxKitDelegateLJJJLL2.updateScreenMetrics(iOptInt, C1539820q41.LIZ());
            }
        }
    }

    public static final void onChanged$39(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) throws JSONException {
        int i;
        C1907990zdq c1907990zdq = (C1907990zdq) obj;
        if (c1907990zdq.LJ < 0) {
            NewPoiDetailLynxView newPoiDetailLynxView = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
            if (newPoiDetailLynxView.p2 && newPoiDetailLynxView.LJLJJLL("poi_page_direction") > 0) {
                NewPoiDetailLynxView newPoiDetailLynxView2 = (NewPoiDetailLynxView) aObjectS174S0100000_37.l0;
                int i2 = -c1907990zdq.LJ;
                Integer value = newPoiDetailLynxView2.getDataCenter().LJJJIL().getValue();
                if (value == null) {
                    value = Integer.valueOf(C1918330zuW.LIZ());
                }
                int iIntValue = value.intValue();
                int i3 = i2 - newPoiDetailLynxView2.C2;
                newPoiDetailLynxView2.C2 = i2;
                Integer value2 = newPoiDetailLynxView2.getDataCenter().LJJJI().getValue();
                if (value2 == null) {
                    value2 = 0;
                }
                int iIntValue2 = value2.intValue();
                if (iIntValue2 > 0) {
                    if (i3 < 0 && i2 < iIntValue2 && !newPoiDetailLynxView2.y2 && newPoiDetailLynxView2.v2 == 4) {
                        newPoiDetailLynxView2.LJZL(true);
                        return;
                    }
                    if (i3 > 0) {
                        if (i2 > iIntValue && newPoiDetailLynxView2.y2 && ((i = newPoiDetailLynxView2.x2) == 2 || i == 3)) {
                            newPoiDetailLynxView2.LJZL(false);
                            return;
                        }
                    } else if (i3 < 0 && i2 < iIntValue2 && !newPoiDetailLynxView2.y2 && newPoiDetailLynxView2.x2 == 3) {
                        newPoiDetailLynxView2.LJZL(true);
                        return;
                    }
                    if (i2 >= iIntValue || newPoiDetailLynxView2.y2) {
                        return;
                    }
                    newPoiDetailLynxView2.LJZL(true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$4(Y.AObjectS174S0100000_37 r7, java.lang.Object r8) {
        /*
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            if (r0 != 0) goto L78
            java.lang.Object r3 = r7.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboView r3 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboView) r3
            com.facebook.fresco.animation.drawable.AnimatedDrawable2 r0 = r3.s
            r5 = 1
            r8 = 0
            if (r0 == 0) goto L7b
            boolean r0 = r0.isRunning()
            if (r0 != r5) goto L7b
            r0 = 1
        L19:
            r4 = 0
            r6 = 2
            r7 = 0
            if (r0 != 0) goto L30
            com.bytedance.android.live.core.widget.HSImageView r0 = r3.j
            if (r0 == 0) goto L79
            float r0 = r0.getAlpha()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L2a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L67
        L30:
            android.animation.Animator r0 = r3.f6475t
            if (r0 == 0) goto L37
            X.C10951049y.LIZ(r0)
        L37:
            com.bytedance.android.live.core.widget.HSImageView r2 = r3.j
            if (r2 == 0) goto L60
            android.util.Property r1 = android.view.View.ALPHA
            float[] r0 = new float[r6]
            r0 = {x00a2: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r1, r0)
            r0 = 800(0x320, double:3.953E-321)
            android.animation.ObjectAnimator r7 = r2.setDuration(r0)
            kotlin.jvm.internal.ALambdaS921S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 60
            r1.<init>(r3, r0)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.03Yr r0 = new X.03Yr
            r0.<init>(r1)
            t.TimonTransmit.android_animation_Animator_addListener(r7, r0)
        L60:
            r3.f6475t = r7
            if (r7 == 0) goto L67
            r7.start()
        L67:
            android.animation.Animator r0 = r3.v
            if (r0 == 0) goto L6e
            X.C10951049y.LIZ(r0)
        L6e:
            android.animation.Animator r0 = r3.w
            if (r0 == 0) goto L7d
            boolean r0 = r0.isRunning()
            if (r0 != r5) goto L7d
        L78:
            return
        L79:
            r0 = r7
            goto L2a
        L7b:
            r0 = 0
            goto L19
        L7d:
            float[] r1 = new float[r6]
            float r0 = r3.G
            r1[r8] = r0
            r1[r5] = r4
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r1)
            float r1 = r3.G
            r0 = 2000(0x7d0, float:2.803E-42)
            float r0 = (float) r0
            float r1 = r1 * r0
            long r0 = (long) r1
            r2.setDuration(r0)
            Y.AUListenerS221S0100000_37 r1 = new Y.AUListenerS221S0100000_37
            r0 = 5
            r1.<init>(r3, r0)
            r2.addUpdateListener(r1)
            r3.w = r2
            r2.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS174S0100000_37.onChanged$4(Y.AObjectS174S0100000_37, java.lang.Object):void");
    }

    public static final void onChanged$51(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        Map linkedHashMap;
        ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LJII(null);
        com.bytedance.ies.ugc.aweme.dito.Dito dito = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ;
        InterfaceC1916270zrC interfaceC1916270zrC = (InterfaceC1916270zrC) com.bytedance.ies.ugc.aweme.dito.Dito.LIZ().LIZ(InterfaceC1916270zrC.class);
        if (interfaceC1916270zrC != null) {
            com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin ditoPagePerformancePlugin = (com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0;
            ditoPagePerformancePlugin.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            C1915790zqQ.LIZLLL(linkedHashMap2, ditoPagePerformancePlugin.LJFF());
            C1916160zr1 c1916160zr1 = ditoPagePerformancePlugin.c;
            Gson gson = (Gson) com.bytedance.ies.ugc.aweme.dito.Dito.LIZ().LIZ(Gson.class);
            if (gson == null) {
                gson = new Gson();
            }
            Intrinsics.checkNotNullParameter(c1916160zr1, "<this>");
            try {
                Object objFromJson = gson.fromJson(GsonProtectorUtils.toJson(gson, c1916160zr1), new TypeToken<Map<String, Object>>() { // from class: X.01mt
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                linkedHashMap = (Map) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.pe.ExtUtilsKt", "tma", "java/lang/Exception", ProfileManager.VERSION);
                C1916670zrq.LIZ.e("Dito", "toMap parse error," + c1916160zr1 + ',' + e.getMessage());
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap2.putAll(linkedHashMap);
            C1916240zr9 c1916240zr9 = ditoPagePerformancePlugin.d;
            c1916240zr9.getClass();
            linkedHashMap2.put("page_detail", c1916240zr9.LIZIZ);
            interfaceC1916270zrC.LIZ("dito_performance_chain_statics", C1915790zqQ.LJI(linkedHashMap2));
        }
        ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJLI().removeObserver(aObjectS174S0100000_37);
    }

    public static final void onChanged$52(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        FrameLayout frameLayoutGW;
        C1916140zqz c1916140zqzLIZJ;
        Long lLIZ = null;
        if (((C1908960zfP) obj).LIZ) {
            ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LJII(null);
            C1916050zqq c1916050zqqLIZ = ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).d.LIZ();
            if (c1916050zqqLIZ != null && (c1916140zqzLIZJ = c1916050zqqLIZ.LIZJ()) != null) {
                c1916140zqzLIZJ.LIZJ(Long.valueOf(System.currentTimeMillis()));
                return;
            }
            return;
        }
        if (((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).c.LIZJ() == null && (frameLayoutGW = ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LJ().gW()) != null) {
            final com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin ditoPagePerformancePlugin = (com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0;
            TimonTransmit.android_view_View_post(frameLayoutGW, new Runnable() { // from class: X.0zr7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ditoPagePerformancePlugin.c.LJI(Long.valueOf(System.currentTimeMillis()));
                }
            });
        }
        C1916240zr9 c1916240zr9 = ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).d;
        C1916050zqq c1916050zqqPoll = c1916240zr9.LIZ.poll();
        if (c1916050zqqPoll == null) {
            return;
        }
        c1916240zr9.LIZIZ.add(c1916050zqqPoll);
        C1916140zqz c1916140zqzLIZJ2 = c1916050zqqPoll.LIZJ();
        if (c1916140zqzLIZJ2 == null) {
            return;
        }
        C1916140zqz c1916140zqzLIZJ3 = c1916050zqqPoll.LIZJ();
        if (c1916140zqzLIZJ3 != null) {
            lLIZ = c1916140zqzLIZJ3.LIZ();
        }
        c1916140zqzLIZJ2.LIZIZ(C1915790zqQ.LIZ(lLIZ, Long.valueOf(System.currentTimeMillis())));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$6(Y.AObjectS174S0100000_37 r7, java.lang.Object r8) {
        /*
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            if (r0 != 0) goto L78
            java.lang.Object r3 = r7.l0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboView r3 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboView) r3
            com.facebook.fresco.animation.drawable.AnimatedDrawable2 r0 = r3.f6472t
            r5 = 1
            r8 = 0
            if (r0 == 0) goto L7b
            boolean r0 = r0.isRunning()
            if (r0 != r5) goto L7b
            r0 = 1
        L19:
            r4 = 0
            r6 = 2
            r7 = 0
            if (r0 != 0) goto L30
            com.bytedance.android.live.core.widget.HSImageView r0 = r3.p
            if (r0 == 0) goto L79
            float r0 = r0.getAlpha()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L2a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L67
        L30:
            android.animation.Animator r0 = r3.w
            if (r0 == 0) goto L37
            X.C10951049y.LIZ(r0)
        L37:
            com.bytedance.android.live.core.widget.HSImageView r2 = r3.p
            if (r2 == 0) goto L60
            float[] r1 = new float[r6]
            r1 = {x00a2: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            java.lang.String r0 = "alpha"
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r0, r1)
            r0 = 800(0x320, double:3.953E-321)
            android.animation.ObjectAnimator r7 = r2.setDuration(r0)
            kotlin.jvm.internal.ALambdaS921S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 58
            r1.<init>(r3, r0)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.03Yr r0 = new X.03Yr
            r0.<init>(r1)
            t.TimonTransmit.android_animation_Animator_addListener(r7, r0)
        L60:
            r3.w = r7
            if (r7 == 0) goto L67
            r7.start()
        L67:
            android.animation.Animator r0 = r3.r
            if (r0 == 0) goto L6e
            X.C10951049y.LIZ(r0)
        L6e:
            android.animation.Animator r0 = r3.s
            if (r0 == 0) goto L7d
            boolean r0 = r0.isRunning()
            if (r0 != r5) goto L7d
        L78:
            return
        L79:
            r0 = r7
            goto L2a
        L7b:
            r0 = 0
            goto L19
        L7d:
            float[] r1 = new float[r6]
            float r0 = r3.y
            r1[r8] = r0
            r1[r5] = r4
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r1)
            float r1 = r3.y
            r0 = 2000(0x7d0, float:2.803E-42)
            float r0 = (float) r0
            float r1 = r1 * r0
            long r0 = (long) r1
            r2.setDuration(r0)
            Y.AUListenerS221S0100000_37 r1 = new Y.AUListenerS221S0100000_37
            r0 = 6
            r1.<init>(r3, r0)
            r2.addUpdateListener(r1)
            r3.s = r2
            r2.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS174S0100000_37.onChanged$6(Y.AObjectS174S0100000_37, java.lang.Object):void");
    }

    public static final void onChanged$68(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) throws JSONException {
        int iOptInt = ((JSONObject) obj).optInt("show_height", -1);
        PoiUgcHorizontalTag poiUgcHorizontalTag = ((PoiFloatTagDitoView) aObjectS174S0100000_37.l0).v;
        if (poiUgcHorizontalTag != null) {
            int height = poiUgcHorizontalTag.getHeight();
            PoiFloatTagDitoView poiFloatTagDitoView = (PoiFloatTagDitoView) aObjectS174S0100000_37.l0;
            if (height > iOptInt) {
                if (!poiFloatTagDitoView.x) {
                    if (Intrinsics.areEqual(poiFloatTagDitoView.getDitoViewModel().z.get("remove_rate"), Boolean.TRUE)) {
                        poiFloatTagDitoView.getDitoViewModel().z.remove("remove_rate");
                        return;
                    }
                    C1909810zgm value = poiFloatTagDitoView.getDitoViewModel().g.LJJJJLI().getValue();
                    if (value != null && value.LIZLLL == 0) {
                        return;
                    }
                    MutableLiveData mutableLiveDataLJJJJZ = poiFloatTagDitoView.getDataCenter().LJJJJZ(1, "float_tag_show");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("is_show", 1);
                    mutableLiveDataLJJJJZ.setValue(jSONObject);
                    ValueAnimator valueAnimatorLJJJJZI = poiFloatTagDitoView.LJJJJZI(false);
                    if (valueAnimatorLJJJJZI != null) {
                        valueAnimatorLJJJJZI.start();
                    }
                    poiFloatTagDitoView.x = !poiFloatTagDitoView.x;
                    poiFloatTagDitoView.getDitoViewModel().z.put("float_tag_show", Boolean.valueOf(poiFloatTagDitoView.x));
                    return;
                }
                return;
            }
            if (!poiFloatTagDitoView.x) {
                return;
            }
            MutableLiveData mutableLiveDataLJJJJZ2 = poiFloatTagDitoView.getDataCenter().LJJJJZ(1, "float_tag_show");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_show", 2);
            mutableLiveDataLJJJJZ2.setValue(jSONObject2);
            ValueAnimator valueAnimatorLJJJJZI2 = poiFloatTagDitoView.LJJJJZI(false);
            if (valueAnimatorLJJJJZI2 != null) {
                valueAnimatorLJJJJZI2.reverse();
            }
            poiFloatTagDitoView.x = !poiFloatTagDitoView.x;
            poiFloatTagDitoView.getDitoViewModel().z.put("float_tag_show", Boolean.valueOf(poiFloatTagDitoView.x));
        }
    }

    public static final void onChanged$72(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState headUnfoldState;
        int i;
        com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior customBottomBehavior;
        com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior customBottomBehavior2;
        Integer num = (Integer) obj;
        com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = ((C1914660zob) aObjectS174S0100000_37.l0).getDitoViewModel().a.dW();
        com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState headUnfoldState2 = null;
        if ((abstractInteractBehaviorDW instanceof com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior) && (customBottomBehavior2 = (com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior) abstractInteractBehaviorDW) != null) {
            headUnfoldState = customBottomBehavior2.B;
        } else {
            headUnfoldState = null;
        }
        if (headUnfoldState == com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState.STATE_HEAD_UNFOLD) {
            C1914660zob c1914660zob = (C1914660zob) aObjectS174S0100000_37.l0;
            FrameLayout.LayoutParams layoutParams = c1914660zob.y;
            if (layoutParams.height != 1) {
                layoutParams.height = 1;
                View view = c1914660zob.v;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    return;
                }
                return;
            }
            return;
        }
        com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW2 = ((C1914660zob) aObjectS174S0100000_37.l0).getDitoViewModel().a.dW();
        if ((abstractInteractBehaviorDW2 instanceof com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior) && (customBottomBehavior = (com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior) abstractInteractBehaviorDW2) != null) {
            headUnfoldState2 = customBottomBehavior.B;
        }
        if (headUnfoldState2 == com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState.STATE_HEAD_TRANSITION) {
            C1914660zob c1914660zob2 = (C1914660zob) aObjectS174S0100000_37.l0;
            FrameLayout.LayoutParams layoutParams2 = c1914660zob2.y;
            int i2 = layoutParams2.height;
            int i3 = c1914660zob2.x;
            if (i2 != i3) {
                layoutParams2.height = i3;
                View view2 = c1914660zob2.v;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                }
            }
            View view3 = ((C1914660zob) aObjectS174S0100000_37.l0).v;
            if (view3 == null) {
                return;
            }
            view3.setAlpha(1.0f);
            return;
        }
        int iIntValue = num.intValue();
        C1914660zob c1914660zob3 = (C1914660zob) aObjectS174S0100000_37.l0;
        if (iIntValue <= c1914660zob3.z) {
            View view4 = c1914660zob3.v;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
        } else {
            int iIntValue2 = num.intValue();
            C1914660zob c1914660zob4 = (C1914660zob) aObjectS174S0100000_37.l0;
            if (iIntValue2 >= c1914660zob4.A) {
                View view5 = c1914660zob4.v;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
            } else {
                Intrinsics.checkNotNull(num);
                float fIntValue = (r1 - num.intValue()) * 1.0f;
                float f = 1 - (fIntValue / r1.B);
                View view6 = ((C1914660zob) aObjectS174S0100000_37.l0).v;
                if (view6 != null) {
                    view6.setAlpha(f);
                }
            }
        }
        C1914660zob c1914660zob5 = (C1914660zob) aObjectS174S0100000_37.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue3 = num.intValue();
        if (iIntValue3 <= c1914660zob5.z) {
            i = c1914660zob5.w;
        } else {
            if (iIntValue3 >= c1914660zob5.A) {
                i = c1914660zob5.x;
            } else {
                i = (int) (c1914660zob5.x * (1 - (((r0 - iIntValue3) * 1.0f) / c1914660zob5.B)));
                int i4 = c1914660zob5.w;
                if (i < i4) {
                    i = i4;
                }
            }
        }
        C1914660zob c1914660zob6 = (C1914660zob) aObjectS174S0100000_37.l0;
        FrameLayout.LayoutParams layoutParams3 = c1914660zob6.y;
        if (layoutParams3.height == i) {
            return;
        }
        layoutParams3.height = i;
        View view7 = c1914660zob6.v;
        if (view7 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams3);
    }

    public static final void onChanged$9(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        ViewGroup viewGroup;
        com.bytedance.ies.ugc.aweme.dito.data.DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonElement jsonElement;
        String asString;
        com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel model;
        String str2;
        C1908080zdz c1908080zdz = (C1908080zdz) obj;
        Intrinsics.checkNotNull(c1908080zdz);
        String str3 = c1908080zdz.LIZLLL;
        com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel model2 = ((com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aObjectS174S0100000_37.l0).getModel();
        if (model2 != null) {
            str = model2.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str3, str) && (viewGroup = c1908080zdz.LIZIZ) != null) {
            if (((com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aObjectS174S0100000_37.l0).LJJJJ()) {
                if (c1908080zdz.LIZJ) {
                    C1915920zqd<C1909810zgm> c1915920zqdLJJJJLI = ((com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aObjectS174S0100000_37.l0).getDataCenter().LJJJJLI();
                    com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView baseDitoView = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aObjectS174S0100000_37.l0;
                    String str4 = c1908080zdz.LIZLLL;
                    if (baseDitoView.p == null) {
                        synchronized (baseDitoView.q) {
                            if (baseDitoView.p == null) {
                                baseDitoView.p = new AObjectS76S1200000_37(viewGroup, baseDitoView, str4, 0);
                            }
                        }
                    }
                    AObjectS76S1200000_37 aObjectS76S1200000_37 = baseDitoView.p;
                    Intrinsics.checkNotNull(aObjectS76S1200000_37);
                    c1915920zqdLJJJJLI.observe(baseDitoView, aObjectS76S1200000_37);
                } else {
                    com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView baseDitoView2 = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aObjectS174S0100000_37.l0;
                    AObjectS76S1200000_37 aObjectS76S1200000_372 = baseDitoView2.p;
                    if (aObjectS76S1200000_372 != null) {
                        baseDitoView2.getDataCenter().LJJJJLI().removeObserver(aObjectS76S1200000_372);
                    }
                    ((com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aObjectS174S0100000_37.l0).p = null;
                }
            }
            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView baseDitoView3 = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) aObjectS174S0100000_37.l0;
            boolean z = c1908080zdz.LIZJ;
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel model3 = baseDitoView3.getModel();
            if (model3 != null && (ditoNode = model3.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (jsonElement = jsonObject.get("stick_node_background_color")) != null && (asString = jsonElement.getAsString()) != null && asString.length() != 0 && (model = baseDitoView3.getModel()) != null && (str2 = model.LIZIZ.LIZIZ) != null) {
                if (z) {
                    baseDitoView3.getDataCenter().LJZL().setValue(new C1908070zdy(str2, asString));
                } else {
                    if (!z) {
                        baseDitoView3.getDataCenter().LJZL().setValue(new C1908070zdy(str2, null));
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v51, types: [X.0zls] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public static final void onChanged$11(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        final View view;
        DitoStickLayout ditoStickLayoutAW;
        C1908080zdz c1908080zdz = (C1908080zdz) obj;
        AbsDitoBaseLynxView absDitoBaseLynxView = (AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
        Intrinsics.checkNotNull(c1908080zdz);
        absDitoBaseLynxView.ah("dito_component_sticky_event", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("component_is_sticky", Integer.valueOf(c1908080zdz.LIZJ ? 1 : 0)), TuplesKt.to("node_tag", c1908080zdz.LIZLLL)));
        String str2 = c1908080zdz.LIZLLL;
        ?? model = ((AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).getModel();
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str) && (view = c1908080zdz.LIZ) != null && ((AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).LJJJJ()) {
            if (c1908080zdz.LIZJ) {
                ((AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).setHasSubStick(true);
                final String stickViewId = ((AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).getStickViewId();
                if (stickViewId != null) {
                    com.bytedance.ies.ugc.aweme.dito.Dito dito = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ;
                    if (!com.bytedance.ies.ugc.aweme.dito.Dito.LIZJ().getEnableNewStickClick()) {
                        AbsDitoBaseLynxView absDitoBaseLynxView2 = (AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
                        absDitoBaseLynxView2.getClass();
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS5S1210000_37(view, AwemeDitoSettings.LIZ().getAdapterScrollingViewInSubStick(), absDitoBaseLynxView2, stickViewId, 0));
                    } else {
                        ((AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).getClass();
                        final boolean adapterScrollingViewInSubStick = AwemeDitoSettings.LIZ().getAdapterScrollingViewInSubStick();
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0zlu
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                if (C1913000zlv.LIZ(view) && adapterScrollingViewInSubStick) {
                                    return false;
                                }
                                return true;
                            }
                        });
                    }
                    DitoStickLayout ditoStickLayoutAW2 = ((AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).getDitoViewModel().a.aW();
                    if (ditoStickLayoutAW2 != null) {
                        final AbsDitoBaseLynxView absDitoBaseLynxView3 = (AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
                        if (absDitoBaseLynxView3.U == null) {
                            absDitoBaseLynxView3.U = new InterfaceC1912880zlj() { // from class: X.0zls
                                @Override // X.InterfaceC1912880zlj
                                public final void LIZ() {
                                    absDitoBaseLynxView3.LJJLIIIIJ(stickViewId);
                                }

                                @Override // X.InterfaceC1912880zlj
                                public final void LIZIZ() {
                                    absDitoBaseLynxView3.LJJLIIIJILLIZJL(stickViewId);
                                }
                            };
                        }
                        C1912970zls listener = absDitoBaseLynxView3.U;
                        Intrinsics.checkNotNull(listener);
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        if (!((ArrayList) ditoStickLayoutAW2.b).contains(listener)) {
                            ((ArrayList) ditoStickLayoutAW2.b).add(listener);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            ((AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).setHasSubStick(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, null);
            AbsDitoBaseLynxView absDitoBaseLynxView4 = (AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
            C1912970zls c1912970zls = absDitoBaseLynxView4.U;
            if (c1912970zls != null && (ditoStickLayoutAW = absDitoBaseLynxView4.getDitoViewModel().a.aW()) != null && ((ArrayList) ditoStickLayoutAW.b).contains(c1912970zls)) {
                ((ArrayList) ditoStickLayoutAW.b).remove(c1912970zls);
            }
            ((AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).U = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$13(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String strLIZ;
        C964590b6E c964590b6E;
        Integer numLIZ;
        C1910770ziK c1910770ziK;
        com.bytedance.ies.ugc.aweme.dito.data.DitoNode ditoNode;
        DitoStyle style;
        com.bytedance.ies.ugc.aweme.dito.data.DitoNode ditoNode2;
        com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo ditoPageInfoLIZIZ;
        String pageId;
        InterfaceC1910660zi9 interfaceC1910660zi9;
        String string;
        long jLongValue;
        C1909560zgN c1909560zgN = (C1909560zgN) obj;
        DitoPresetSizePlugin ditoPresetSizePlugin = (DitoPresetSizePlugin) aObjectS174S0100000_37.l0;
        com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> baseDitoView = c1909560zgN.LIZ;
        com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?> baseDitoModel = c1909560zgN.LIZIZ;
        InterfaceC1910600zi3 interfaceC1910600zi3 = DitoPresetSizePlugin.f;
        if (interfaceC1910600zi3 != null) {
            if (interfaceC1910600zi3.LIZIZ(ditoPresetSizePlugin.LJ(), baseDitoView, baseDitoModel)) {
                DitoPresetSizePlugin ditoPresetSizePlugin2 = (DitoPresetSizePlugin) aObjectS174S0100000_37.l0;
                if (!ditoPresetSizePlugin2.e) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!ditoPresetSizePlugin2.e && (ditoPageInfoLIZIZ = DitoExtUtilsKt.LIZIZ(ditoPresetSizePlugin2.LJ())) != null && (pageId = ditoPageInfoLIZIZ.getPageId()) != null && pageId.length() != 0 && (interfaceC1910660zi9 = DitoPresetSizePlugin.g) != null && (string = interfaceC1910660zi9.getString(pageId)) != null && string.length() != 0) {
                        try {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            com.bytedance.ies.ugc.aweme.dito.Dito dito = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ;
                            long presetSizeCachePeriod = jCurrentTimeMillis2 - com.bytedance.ies.ugc.aweme.dito.Dito.LIZJ().getPresetSizeCachePeriod();
                            Object objFromJson = ditoPresetSizePlugin2.LJ().n.fromJson(string, new TypeToken<HashMap<String, C964590b6E>>() { // from class: X.0zi5
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                                Long lLIZIZ = ((C964590b6E) entry.getValue()).LIZIZ();
                                if (lLIZIZ != null) {
                                    jLongValue = lLIZIZ.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (jLongValue > presetSizeCachePeriod) {
                                    ditoPresetSizePlugin2.d.put(entry.getKey(), entry.getValue());
                                }
                            }
                            ditoPresetSizePlugin2.e = true;
                            C1916670zrq.LIZ.i("DitoPresetSizePlugin", "init cache: " + ditoPresetSizePlugin2.d.size());
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.plu.dit34", "incaifnee", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init cache used: ");
                    sb.append(jCurrentTimeMillis3);
                    c1916670zrq.i("DitoPresetSizePlugin", StringBuilderCache.release(sb));
                }
                DitoPresetSizePlugin ditoPresetSizePlugin3 = (DitoPresetSizePlugin) aObjectS174S0100000_37.l0;
                com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> baseDitoView2 = c1909560zgN.LIZ;
                com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?> baseDitoModel2 = c1909560zgN.LIZIZ;
                InterfaceC1910600zi3 interfaceC1910600zi32 = DitoPresetSizePlugin.f;
                if (interfaceC1910600zi32 != null) {
                    strLIZ = interfaceC1910600zi32.LIZ(ditoPresetSizePlugin3.LJ(), baseDitoView2, baseDitoModel2);
                } else {
                    ditoPresetSizePlugin3.getClass();
                    strLIZ = null;
                }
                if (DitoExtUtilsKt.isNotNullOrEmpty(strLIZ) && (c964590b6E = ((DitoPresetSizePlugin) aObjectS174S0100000_37.l0).d.get(strLIZ)) != null && (numLIZ = c964590b6E.LIZ()) != null && numLIZ.intValue() > 0) {
                    try {
                        c1909560zgN.LIZ.LJIIIZ(c964590b6E.LIZ());
                        com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?> baseDitoModel3 = c1909560zgN.LIZIZ;
                        if (baseDitoModel3 != null && (ditoNode = baseDitoModel3.LIZIZ.LIZ) != null && (style = ditoNode.getStyle()) != null && (ditoNode2 = c1909560zgN.LIZIZ.LIZIZ.LIZ) != null) {
                            ditoNode2.setStyle(style.copy(style.isStick, style.floatGravity, style.backgroundColor, style.nodeBackgroundColor, style.margin, style.padding, style.cornerRadius, style.border, style.imageUrl, style.linearGradient, c964590b6E.LIZ(), style.componentStick, style.childViewStick));
                        }
                        com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?> baseDitoModel4 = c1909560zgN.LIZIZ;
                        if (baseDitoModel4 != null && (c1910770ziK = baseDitoModel4.LJFF) != null) {
                            c1910770ziK.LJII = true;
                        }
                        C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("use cache ");
                        sb2.append(strLIZ);
                        sb2.append(' ');
                        sb2.append(c964590b6E);
                        c1916670zrq2.i("DitoPresetSizePlugin", StringBuilderCache.release(sb2));
                        return;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.dit.plu.DitoPresetSizePlugin$register$componentCreateOb$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                        C1916670zrq c1916670zrq3 = C1916670zrq.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parse preset size cache error ");
                        sb3.append(th2);
                        c1916670zrq3.e("DitoPresetSizePlugin", StringBuilderCache.release(sb3));
                        return;
                    }
                }
                return;
            }
            return;
        }
        ditoPresetSizePlugin.getClass();
    }

    /* JADX WARN: Type inference failed for: r0v51, types: [X.0zlt] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public static final void onChanged$17(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String str;
        View view;
        com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayoutDW;
        C1908100ze1 c1908100ze1 = (C1908100ze1) obj;
        com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView absDitoBaseLynxView = (com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
        Intrinsics.checkNotNull(c1908100ze1);
        absDitoBaseLynxView.ah("dito_component_sticky_event", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("component_is_sticky", Integer.valueOf(c1908100ze1.LIZJ ? 1 : 0)), TuplesKt.to("node_tag", c1908100ze1.LIZLLL)));
        String str2 = c1908100ze1.LIZLLL;
        ?? model = ((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).getModel();
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str) && (view = c1908100ze1.LIZ) != null && ((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).LJJIJLIJ()) {
            if (c1908100ze1.LIZJ) {
                ((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).setHasSubStick(true);
                final String stickViewId = ((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).getStickViewId();
                if (stickViewId != null) {
                    Dito dito = Dito.LIZ;
                    if (!C1912680zlP.LJIIJ().getEnableNewStickClick()) {
                        com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView absDitoBaseLynxView2 = (com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
                        absDitoBaseLynxView2.getClass();
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS5S1210000_37(view, DitoCommonSettings.LIZ().getAdapterScrollingViewInSubStick(), absDitoBaseLynxView2, stickViewId, 1));
                    } else {
                        ((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).getClass();
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS66S0110000_23(view, DitoCommonSettings.LIZ().getAdapterScrollingViewInSubStick(), 0));
                    }
                    com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayoutDW2 = ((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).getDitoViewModel().a.dW();
                    if (ditoStickLayoutDW2 != null) {
                        final com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView absDitoBaseLynxView3 = (com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
                        if (absDitoBaseLynxView3.T == null) {
                            absDitoBaseLynxView3.T = new InterfaceC1912890zlk() { // from class: X.0zlt
                                @Override // X.InterfaceC1912890zlk
                                public final void LIZ() {
                                    absDitoBaseLynxView3.LJJJLIIL(stickViewId);
                                }

                                @Override // X.InterfaceC1912890zlk
                                public final void LIZIZ() {
                                    absDitoBaseLynxView3.LJJJLZIJ(stickViewId);
                                }
                            };
                        }
                        C1912980zlt listener = absDitoBaseLynxView3.T;
                        Intrinsics.checkNotNull(listener);
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        if (!((ArrayList) ditoStickLayoutDW2.b).contains(listener)) {
                            ((ArrayList) ditoStickLayoutDW2.b).add(listener);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            ((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).setHasSubStick(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, null);
            com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView absDitoBaseLynxView4 = (com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0;
            C1912980zlt c1912980zlt = absDitoBaseLynxView4.T;
            if (c1912980zlt != null && (ditoStickLayoutDW = absDitoBaseLynxView4.getDitoViewModel().a.dW()) != null && ((ArrayList) ditoStickLayoutDW.b).contains(c1912980zlt)) {
                ((ArrayList) ditoStickLayoutDW.b).remove(c1912980zlt);
            }
            ((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aObjectS174S0100000_37.l0).T = null;
        }
    }

    public static final void onChanged$26(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String sessionType;
        Object obj2;
        String str;
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        DitoPageInfo pageInfo2;
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        if (c1908520zeh != null) {
            if (Intrinsics.areEqual(c1908520zeh.LIZ, "REQUEST_COMPLETE")) {
                ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJIJIIJI().removeObserver(aObjectS174S0100000_37);
                return;
            }
            if (Intrinsics.areEqual(c1908520zeh.LIZ, "API_REQUEST_START")) {
                ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).b = Long.valueOf(System.currentTimeMillis());
                return;
            }
            if (!Intrinsics.areEqual(c1908520zeh.LIZ, "API_REQUEST_SUCCESS") && !Intrinsics.areEqual(c1908520zeh.LIZ, "API_REQUEST_ERROR")) {
                return;
            }
            C1916230zr8 c1916230zr8 = ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).d;
            c1916230zr8.getClass();
            C1916060zqr c1916060zqr = new C1916060zqr(null, null, null, null, new C2400681Irf(Long.valueOf(System.currentTimeMillis()), null), new C1916170zr2(Long.valueOf(System.currentTimeMillis())), new C1916130zqy(Long.valueOf(System.currentTimeMillis()), null), new LinkedHashMap());
            int i = c1916230zr8.LIZJ;
            c1916230zr8.LIZJ = i + 1;
            c1916060zqr.LJ(Integer.valueOf(i));
            c1916230zr8.LIZ.add(c1916060zqr);
            DitoPagePerformancePlugin ditoPagePerformancePlugin = (DitoPagePerformancePlugin) aObjectS174S0100000_37.l0;
            DitoPage ditoPage = c1908520zeh.LIZIZ;
            C2400691Irg c2400691Irg = null;
            if (ditoPage != null && (pageInfo2 = ditoPage.getPageInfo()) != null) {
                sessionType = pageInfo2.getSessionType();
            } else {
                sessionType = null;
            }
            c1916060zqr.LJIIIIZZ(sessionType);
            DitoPage ditoPage2 = c1908520zeh.LIZIZ;
            if (ditoPage2 != null && (pageInfo = ditoPage2.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
                obj2 = data.get("chunk_name");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            c1916060zqr.LJII(str);
            C2400681Irf c2400681Irf = new C2400681Irf(ditoPagePerformancePlugin.b, null);
            C1914690zoe c1914690zoe = c1908520zeh.LJ;
            if (c1914690zoe != null) {
                Object obj3 = c1914690zoe.LIZJ.get("DITO_HTTP_REQUEST_INFO");
                if (obj3 instanceof C2400691Irg) {
                    c2400691Irg = (C2400691Irg) obj3;
                }
            }
            c2400681Irf.LIZIZ(c2400691Irg);
            ditoPagePerformancePlugin.c.LJIIIIZZ(c2400681Irf.LIZJ);
            c2400681Irf.LIZJ(C1915800zqR.LIZ(c2400681Irf.LIZ(), Long.valueOf(System.currentTimeMillis())));
            c1916060zqr.LJI(c2400681Irf);
            ((DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).b = Long.valueOf(System.currentTimeMillis());
        }
    }

    public static final void onChanged$3(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            final GiftRareShopComboView giftRareShopComboView = (GiftRareShopComboView) aObjectS174S0100000_37.l0;
            giftRareShopComboView.L = false;
            AnimatorSet animatorSet = giftRareShopComboView.u;
            if (animatorSet != null) {
                C10951049y.LIZ(animatorSet);
            }
            AnimatorSet animatorSet2 = giftRareShopComboView.x;
            if (animatorSet2 != null) {
                C10951049y.LIZ(animatorSet2);
            }
            View view = giftRareShopComboView.b;
            if (view != null) {
                ObjectAnimator duration = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, UtilityKotlinExtentionsKt.LJIIIZ(16.0f)).setDuration(250L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.5f).setDuration(250L);
                Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.5f).setDuration(250L);
                Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.68f, 0.06f));
                giftRareShopComboView.u = animatorSet3;
                animatorSet3.playTogether(duration, duration2, duration3);
                AnimatorSet animatorSet4 = giftRareShopComboView.u;
                if (animatorSet4 != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0zTw
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            AnimatorSet animatorSet5 = giftRareShopComboView.x;
                            if (animatorSet5 != null) {
                                animatorSet5.start();
                            }
                        }
                    });
                }
                AnimatorSet animatorSet5 = giftRareShopComboView.u;
                if (animatorSet5 != null) {
                    animatorSet5.start();
                }
            }
            ArrayList arrayList = new ArrayList();
            View view2 = giftRareShopComboView.h;
            if (view2 != null) {
                arrayList.add(giftRareShopComboView.LJII(view2));
            }
            View view3 = giftRareShopComboView.g;
            if (view3 != null) {
                arrayList.add(giftRareShopComboView.LJII(view3));
            }
            View view4 = giftRareShopComboView.f;
            if (view4 != null) {
                arrayList.add(giftRareShopComboView.LJII(view4));
            }
            View view5 = giftRareShopComboView.e;
            if (view5 != null) {
                arrayList.add(giftRareShopComboView.LJII(view5));
            }
            AnimatorSet animatorSet6 = new AnimatorSet();
            giftRareShopComboView.x = animatorSet6;
            animatorSet6.playSequentially(arrayList);
            Animator animator = giftRareShopComboView.A;
            if (animator != null && animator.isRunning()) {
                return;
            }
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(giftRareShopComboView.o, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(duration4, new BaseAnimatorListener() { // from class: X.0zTz
                public DelegateAnimatorListener _d_p;

                @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    HSImageView hSImageView = giftRareShopComboView.o;
                    if (hSImageView != null) {
                        hSImageView.setVisibility(0);
                    }
                }
            });
            duration4.start();
            giftRareShopComboView.A = duration4;
            return;
        }
        GiftRareShopComboView giftRareShopComboView2 = (GiftRareShopComboView) aObjectS174S0100000_37.l0;
        HSImageView hSImageView = giftRareShopComboView2.o;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        HSImageView hSImageView2 = giftRareShopComboView2.l;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(8);
        }
        AnimatedDrawable2 animatedDrawable2 = giftRareShopComboView2.C;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        AnimatedDrawable2 animatedDrawable22 = giftRareShopComboView2.z;
        if (animatedDrawable22 != null) {
            animatedDrawable22.stop();
        }
        AnimatorSet animatorSet7 = giftRareShopComboView2.u;
        if (animatorSet7 != null) {
            C10951049y.LIZ(animatorSet7);
        }
        AnimatorSet animatorSet8 = giftRareShopComboView2.x;
        if (animatorSet8 != null) {
            C10951049y.LIZ(animatorSet8);
        }
        View view6 = giftRareShopComboView2.h;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        View view7 = giftRareShopComboView2.g;
        if (view7 != null) {
            view7.setVisibility(8);
        }
        View view8 = giftRareShopComboView2.f;
        if (view8 != null) {
            view8.setVisibility(8);
        }
        View view9 = giftRareShopComboView2.e;
        if (view9 != null) {
            view9.setVisibility(8);
        }
        View view10 = giftRareShopComboView2.b;
        if (view10 == null || view10.getScaleX() == 1.0f) {
            return;
        }
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(view10, (Property<View, Float>) View.TRANSLATION_Y, 0.0f).setDuration(250L);
        Intrinsics.checkNotNullExpressionValue(duration5, "setDuration(...)");
        ObjectAnimator duration6 = ObjectAnimator.ofFloat(view10, (Property<View, Float>) View.SCALE_X, 1.0f).setDuration(250L);
        Intrinsics.checkNotNullExpressionValue(duration6, "setDuration(...)");
        ObjectAnimator duration7 = ObjectAnimator.ofFloat(view10, (Property<View, Float>) View.SCALE_Y, 1.0f).setDuration(250L);
        Intrinsics.checkNotNullExpressionValue(duration7, "setDuration(...)");
        AnimatorSet animatorSet9 = new AnimatorSet();
        giftRareShopComboView2.u = animatorSet9;
        animatorSet9.playTogether(duration5, duration6, duration7);
        AnimatorSet animatorSet10 = giftRareShopComboView2.u;
        if (animatorSet10 == null) {
            return;
        }
        animatorSet10.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$31(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String strLIZIZ;
        C964600b6F c964600b6F;
        Integer numLIZ;
        C1910780ziL c1910780ziL;
        DitoNode ditoNode;
        com.bytedance.locallife.dito.data.DitoStyle style;
        DitoNode ditoNode2;
        DitoPageInfo ditoPageInfoLIZ;
        String pageId;
        String strLIZIZ2;
        long jLongValue;
        C1909570zgO c1909570zgO = (C1909570zgO) obj;
        com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin ditoPresetSizePlugin = (com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) aObjectS174S0100000_37.l0;
        BaseDitoView<?> baseDitoView = c1909570zgO.LIZ;
        BaseDitoModel<?> baseDitoModel = c1909570zgO.LIZIZ;
        InterfaceC1910640zi7 interfaceC1910640zi7 = com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin.f;
        if (interfaceC1910640zi7 != null) {
            if (interfaceC1910640zi7.LIZ(ditoPresetSizePlugin.LJI(), baseDitoModel, baseDitoView)) {
                com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin ditoPresetSizePlugin2 = (com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) aObjectS174S0100000_37.l0;
                if (!ditoPresetSizePlugin2.e) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!ditoPresetSizePlugin2.e && (ditoPageInfoLIZ = C1912220zkf.LIZ(ditoPresetSizePlugin2.LJI())) != null && (pageId = ditoPageInfoLIZ.getPageId()) != null && pageId.length() != 0) {
                        Dito dito = Dito.LIZ;
                        InterfaceC1910710ziE interfaceC1910710ziELJ = C1912680zlP.LJ();
                        if (interfaceC1910710ziELJ != null && (strLIZIZ2 = ((C1913770znA) interfaceC1910710ziELJ).LIZIZ(pageId)) != null && strLIZIZ2.length() != 0) {
                            try {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - C1912680zlP.LJIIJ().getPresetSizeCachePeriod();
                                Object objFromJson = ditoPresetSizePlugin2.LJI().f7976m.fromJson(strLIZIZ2, new TypeToken<HashMap<String, C964600b6F>>() { // from class: X.0zi6
                                }.getType());
                                Intrinsics.checkNotNullExpressionValue(objFromJson, "viewModel.ditoGson.fromJ…>() {}.type\n            )");
                                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                                    Long lLIZIZ = ((C964600b6F) entry.getValue()).LIZIZ();
                                    if (lLIZIZ != null) {
                                        jLongValue = lLIZIZ.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    if (jLongValue > jCurrentTimeMillis2) {
                                        ditoPresetSizePlugin2.d.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                ditoPresetSizePlugin2.e = true;
                                C1916390zrO.LIZ.i("DitoPresetSizePlugin", "init cache: " + ditoPresetSizePlugin2.d.size());
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.lo.dit.plu.dit34", "incaifnee", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init cache used: ");
                    sb.append(jCurrentTimeMillis3);
                    c1916390zrO.i("DitoPresetSizePlugin", StringBuilderCache.release(sb));
                }
                com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin ditoPresetSizePlugin3 = (com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) aObjectS174S0100000_37.l0;
                BaseDitoView<?> baseDitoView2 = c1909570zgO.LIZ;
                BaseDitoModel<?> baseDitoModel2 = c1909570zgO.LIZIZ;
                InterfaceC1910640zi7 interfaceC1910640zi72 = com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin.f;
                if (interfaceC1910640zi72 != null) {
                    strLIZIZ = interfaceC1910640zi72.LIZIZ(ditoPresetSizePlugin3.LJI(), baseDitoModel2, baseDitoView2);
                } else {
                    ditoPresetSizePlugin3.getClass();
                    strLIZIZ = null;
                }
                if (C1912220zkf.LJIIIZ(strLIZIZ) && (c964600b6F = ((com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin) aObjectS174S0100000_37.l0).d.get(strLIZIZ)) != null && (numLIZ = c964600b6F.LIZ()) != null && numLIZ.intValue() > 0) {
                    try {
                        c1909570zgO.LIZ.LJIIIZ(c964600b6F.LIZ());
                        BaseDitoModel<?> baseDitoModel3 = c1909570zgO.LIZIZ;
                        if (baseDitoModel3 != null && (ditoNode = baseDitoModel3.LIZIZ.LIZ) != null && (style = ditoNode.getStyle()) != null && (ditoNode2 = c1909570zgO.LIZIZ.LIZIZ.LIZ) != null) {
                            ditoNode2.setStyle(style.copy(style.isStick, style.floatGravity, style.backgroundColor, style.nodeBackgroundColor, style.margin, style.padding, style.cornerRadius, style.border, style.imageUrl, style.linearGradient, c964600b6F.LIZ(), style.componentStick, style.childViewStick));
                        }
                        BaseDitoModel<?> baseDitoModel4 = c1909570zgO.LIZIZ;
                        if (baseDitoModel4 != null && (c1910780ziL = baseDitoModel4.LJI) != null) {
                            c1910780ziL.LJII = true;
                        }
                        C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("use cache ");
                        sb2.append(strLIZIZ);
                        sb2.append(' ');
                        sb2.append(c964600b6F);
                        c1916390zrO2.i("DitoPresetSizePlugin", StringBuilderCache.release(sb2));
                        return;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.lo.dit.plu.DitoPresetSizePlugin$register$componentCreateOb$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                        C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parse preset size cache error ");
                        sb3.append(th2);
                        c1916390zrO3.e("DitoPresetSizePlugin", StringBuilderCache.release(sb3));
                        return;
                    }
                }
                return;
            }
            return;
        }
        ditoPresetSizePlugin.getClass();
    }

    public static final void onChanged$49(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        String sessionType;
        Object obj2;
        String str;
        com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo pageInfo;
        Map<String, Object> data;
        com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo pageInfo2;
        C1908530zei c1908530zei = (C1908530zei) obj;
        if (c1908530zei != null) {
            if (Intrinsics.areEqual(c1908530zei.LIZ, "REQUEST_COMPLETE")) {
                ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).LIZLLL().LJJIJIIJI().removeObserver(aObjectS174S0100000_37);
                return;
            }
            if (Intrinsics.areEqual(c1908530zei.LIZ, "API_REQUEST_START")) {
                ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).b = Long.valueOf(System.currentTimeMillis());
                return;
            }
            if (!Intrinsics.areEqual(c1908530zei.LIZ, "API_REQUEST_SUCCESS") && !Intrinsics.areEqual(c1908530zei.LIZ, "API_REQUEST_ERROR")) {
                return;
            }
            C1916240zr9 c1916240zr9 = ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).d;
            c1916240zr9.getClass();
            C1916050zqq c1916050zqq = new C1916050zqq(null, null, null, null, new C2400711Iri(Long.valueOf(System.currentTimeMillis()), null), new C1916180zr3(Long.valueOf(System.currentTimeMillis())), new C1916140zqz(Long.valueOf(System.currentTimeMillis()), null), new LinkedHashMap());
            int i = c1916240zr9.LIZJ;
            c1916240zr9.LIZJ = i + 1;
            c1916050zqq.LJ(Integer.valueOf(i));
            c1916240zr9.LIZ.add(c1916050zqq);
            com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin ditoPagePerformancePlugin = (com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0;
            com.bytedance.ies.ugc.aweme.dito.data.DitoPage ditoPage = c1908530zei.LIZIZ;
            C2400701Irh c2400701Irh = null;
            if (ditoPage != null && (pageInfo2 = ditoPage.getPageInfo()) != null) {
                sessionType = pageInfo2.getSessionType();
            } else {
                sessionType = null;
            }
            c1916050zqq.LJIIIIZZ(sessionType);
            com.bytedance.ies.ugc.aweme.dito.data.DitoPage ditoPage2 = c1908530zei.LIZIZ;
            if (ditoPage2 != null && (pageInfo = ditoPage2.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
                obj2 = data.get("chunk_name");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            c1916050zqq.LJII(str);
            C2400711Iri c2400711Iri = new C2400711Iri(ditoPagePerformancePlugin.b, null);
            C1914680zod c1914680zod = c1908530zei.LJ;
            if (c1914680zod != null) {
                Object obj3 = c1914680zod.LIZJ.get("DITO_HTTP_REQUEST_INFO");
                if (obj3 instanceof C2400701Irh) {
                    c2400701Irh = (C2400701Irh) obj3;
                }
            }
            c2400711Iri.LIZIZ(c2400701Irh);
            ditoPagePerformancePlugin.c.LJIIIIZZ(c2400711Iri.LIZJ);
            c2400711Iri.LIZJ(C1915790zqQ.LIZ(c2400711Iri.LIZ(), Long.valueOf(System.currentTimeMillis())));
            c1916050zqq.LJI(c2400711Iri);
            ((com.ss.android.ugc.aweme.dito.performance.DitoPagePerformancePlugin) aObjectS174S0100000_37.l0).b = Long.valueOf(System.currentTimeMillis());
        }
    }

    public static final void onChanged$5(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            final GiftComboView giftComboView = (GiftComboView) aObjectS174S0100000_37.l0;
            AnimatorSet animatorSet = giftComboView.u;
            if (animatorSet != null) {
                C10951049y.LIZ(animatorSet);
            }
            AnimatorSet animatorSet2 = giftComboView.v;
            if (animatorSet2 != null) {
                C10951049y.LIZ(animatorSet2);
            }
            View view = giftComboView.c;
            if (view != null) {
                ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", UtilityKotlinExtentionsKt.LJIIIZ(16.0f)).setDuration(250L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleX", 0.5f).setDuration(250L);
                Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "scaleY", 0.5f).setDuration(250L);
                Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.68f, 0.06f));
                giftComboView.u = animatorSet3;
                animatorSet3.playTogether(duration, duration2, duration3);
                AnimatorSet animatorSet4 = giftComboView.u;
                if (animatorSet4 != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0zU8
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            AnimatorSet animatorSet5 = giftComboView.v;
                            if (animatorSet5 != null) {
                                animatorSet5.start();
                            }
                        }
                    });
                }
                AnimatorSet animatorSet5 = giftComboView.u;
                if (animatorSet5 != null) {
                    animatorSet5.start();
                }
            }
            ArrayList arrayList = new ArrayList();
            View view2 = giftComboView.i;
            if (view2 != null) {
                arrayList.add(giftComboView.LJII(view2));
            }
            View view3 = giftComboView.h;
            if (view3 != null) {
                arrayList.add(giftComboView.LJII(view3));
            }
            View view4 = giftComboView.g;
            if (view4 != null) {
                arrayList.add(giftComboView.LJII(view4));
            }
            View view5 = giftComboView.f;
            if (view5 != null) {
                arrayList.add(giftComboView.LJII(view5));
            }
            AnimatorSet animatorSet6 = new AnimatorSet();
            giftComboView.v = animatorSet6;
            animatorSet6.playSequentially(arrayList);
            return;
        }
        GiftComboView giftComboView2 = (GiftComboView) aObjectS174S0100000_37.l0;
        AnimatorSet animatorSet7 = giftComboView2.u;
        if (animatorSet7 != null) {
            C10951049y.LIZ(animatorSet7);
        }
        AnimatorSet animatorSet8 = giftComboView2.v;
        if (animatorSet8 != null) {
            C10951049y.LIZ(animatorSet8);
        }
        View view6 = giftComboView2.i;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        View view7 = giftComboView2.h;
        if (view7 != null) {
            view7.setVisibility(8);
        }
        View view8 = giftComboView2.g;
        if (view8 != null) {
            view8.setVisibility(8);
        }
        View view9 = giftComboView2.f;
        if (view9 != null) {
            view9.setVisibility(8);
        }
        View view10 = giftComboView2.c;
        if (view10 == null || view10.getScaleX() == 1.0f) {
            return;
        }
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(view10, "translationY", 0.0f).setDuration(250L);
        Intrinsics.checkNotNullExpressionValue(duration4, "setDuration(...)");
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(view10, "scaleX", 1.0f).setDuration(250L);
        Intrinsics.checkNotNullExpressionValue(duration5, "setDuration(...)");
        ObjectAnimator duration6 = ObjectAnimator.ofFloat(view10, "scaleY", 1.0f).setDuration(250L);
        Intrinsics.checkNotNullExpressionValue(duration6, "setDuration(...)");
        AnimatorSet animatorSet9 = new AnimatorSet();
        giftComboView2.u = animatorSet9;
        animatorSet9.playTogether(duration4, duration5, duration6);
        AnimatorSet animatorSet10 = giftComboView2.u;
        if (animatorSet10 == null) {
            return;
        }
        animatorSet10.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$62(Y.AObjectS174S0100000_37 r11, java.lang.Object r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS174S0100000_37.onChanged$62(Y.AObjectS174S0100000_37, java.lang.Object):void");
    }

    public static final void onChanged$74(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        Map<String, com.bytedance.ies.ugc.aweme.dito.data.DitoNode> nodes;
        List list;
        Collection<com.bytedance.ies.ugc.aweme.dito.data.DitoNode> collectionValues;
        C1908530zei c1908530zei = (C1908530zei) obj;
        if (Intrinsics.areEqual(c1908530zei.LIZLLL.LJFF, "same_user_rate")) {
            String str = c1908530zei.LIZ;
            int iHashCode = str.hashCode();
            if (iHashCode != -1052983661) {
                if (iHashCode != -226946541) {
                    if (iHashCode != 1470557208 || !str.equals("REQUEST_ERROR")) {
                        return;
                    }
                } else {
                    if (!str.equals("REQUEST_SUCCESS")) {
                        return;
                    }
                    PoiUgcSameUserRateFoldedView poiUgcSameUserRateFoldedView = (PoiUgcSameUserRateFoldedView) aObjectS174S0100000_37.l0;
                    com.bytedance.ies.ugc.aweme.dito.data.DitoPage ditoPage = c1908530zei.LIZIZ;
                    ArrayList arrayList = null;
                    if (ditoPage != null) {
                        nodes = ditoPage.getNodes();
                    } else {
                        nodes = null;
                    }
                    poiUgcSameUserRateFoldedView.getClass();
                    if (nodes != null && (collectionValues = nodes.values()) != null) {
                        list = CollectionsKt___CollectionsKt.toList(collectionValues);
                        if (list != null) {
                            arrayList = new ArrayList();
                            for (Object obj2 : list) {
                                if (((com.bytedance.ies.ugc.aweme.dito.data.DitoNode) obj2).getRawData() instanceof PoiUgcFeedItem) {
                                    arrayList.add(obj2);
                                }
                            }
                        }
                    } else {
                        list = null;
                    }
                    boolean z = true;
                    if (list != null && (!list.isEmpty()) && (((com.bytedance.ies.ugc.aweme.dito.data.DitoNode) list.get(0)).getRawData() instanceof C1908620zer)) {
                        Object rawData = ((com.bytedance.ies.ugc.aweme.dito.data.DitoNode) list.get(0)).getRawData();
                        Intrinsics.checkNotNull(rawData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcSameUserRateFoldedData");
                        C1908620zer c1908620zer = (C1908620zer) rawData;
                        if (c1908620zer.LJFF() || arrayList == null || !arrayList.isEmpty()) {
                            z = false;
                        }
                        c1908620zer.LJIIIZ = z;
                    }
                    DmtStatusView dmtStatusView = (DmtStatusView) ((PoiUgcSameUserRateFoldedView) aObjectS174S0100000_37.l0).LJJJJZI(R.id.y0f);
                    if (dmtStatusView != null) {
                        dmtStatusView.reset();
                    }
                    View viewLJJJJZI = ((PoiUgcSameUserRateFoldedView) aObjectS174S0100000_37.l0).LJJJJZI(R.id.y0f);
                    if (viewLJJJJZI != null) {
                        viewLJJJJZI.setVisibility(8);
                    }
                    View viewLJJJJZI2 = ((PoiUgcSameUserRateFoldedView) aObjectS174S0100000_37.l0).LJJJJZI(R.id.ctz);
                    if (viewLJJJJZI2 != null) {
                        viewLJJJJZI2.setVisibility(0);
                    }
                    ((PoiUgcSameUserRateFoldedView) aObjectS174S0100000_37.l0).LJJJLIIL();
                    return;
                }
            } else if (!str.equals("API_REQUEST_ERROR")) {
                return;
            }
            final PoiUgcSameUserRateFoldedView poiUgcSameUserRateFoldedView2 = (PoiUgcSameUserRateFoldedView) aObjectS174S0100000_37.l0;
            TimonTransmit.android_view_View_post(poiUgcSameUserRateFoldedView2, new Runnable() { // from class: X.0zel
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtStatusView dmtStatusView2 = (DmtStatusView) poiUgcSameUserRateFoldedView2.LJJJJZI(R.id.y0f);
                    if (dmtStatusView2 != null) {
                        dmtStatusView2.reset();
                    }
                    View viewLJJJJZI3 = poiUgcSameUserRateFoldedView2.LJJJJZI(R.id.ctz);
                    if (viewLJJJJZI3 != null) {
                        viewLJJJJZI3.setVisibility(0);
                    }
                    View viewLJJJJZI4 = poiUgcSameUserRateFoldedView2.LJJJJZI(R.id.y0f);
                    if (viewLJJJJZI4 != null) {
                        viewLJJJJZI4.setVisibility(8);
                    }
                }
            });
        }
    }

    public static final void onChanged$43(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        boolean z;
        PoiDetail poiDetailLJIL;
        PoiServerAbmap poiServerAbmap;
        C1913900znN c1913900znNLJIJJ;
        int poiDetailHeadOptV2;
        CustomBottomBehavior customBottomBehavior;
        CustomBottomBehavior customBottomBehavior2;
        Boolean enableOverScroll;
        BounceExpandBehavior bounceExpandBehavior;
        BounceBehavior bounceBehavior;
        CustomBottomBehavior customBottomBehavior3;
        BounceExpandBehavior bounceExpandBehavior2;
        Integer scrollOffsetToUnfold;
        PoiDistanceModel maxUnfoldOffset;
        boolean z2;
        PoiDistanceModel maxUnfoldOffset2;
        Float fastCloseCoefficient;
        Float slowClosePercent;
        Boolean mustCloseToHalf;
        PoiDistanceModel expandOffset;
        CustomBottomBehavior customBottomBehavior4;
        PoiDistanceModel topOffset;
        BounceExpandBehavior bounceExpandBehavior3;
        View view;
        BounceBehavior bounceBehavior2;
        View view2;
        CustomBottomBehavior customBottomBehavior5;
        PoiServerAbmap poiServerAbmap2;
        C1913900znN c1913900znNLJIJJ2;
        C1909660zgX value;
        DitoPageInfo ditoPageInfo;
        C965370b7U extraConfig;
        Integer numLIZJ;
        int poiDetailHeadOptV22;
        CustomBottomBehavior customBottomBehavior6;
        PoiServerAbmap poiServerAbmap3;
        CustomBottomBehavior customBottomBehavior7;
        CustomBottomBehavior customBottomBehavior8;
        RecyclerView recyclerView;
        CustomBottomBehavior customBottomBehavior9;
        PoiServerAbmap poiServerAbmap4;
        if (((C1908940zfN) obj).LIZ) {
            PoiBusinessInteractPlugin poiBusinessInteractPlugin = (PoiBusinessInteractPlugin) aObjectS174S0100000_37.l0;
            C1913900znN c1913900znNLJIJJ3 = poiBusinessInteractPlugin.LJIJJ();
            boolean z3 = true;
            if (c1913900znNLJIJJ3 != null && c1913900znNLJIJJ3.LJI == 1) {
                z = true;
            } else {
                z = false;
            }
            CustomBottomBehavior customBottomBehavior10 = null;
            PoiDistanceModel bodyInContainerOffset = null;
            if (z && (c1913900znNLJIJJ2 = poiBusinessInteractPlugin.LJIJJ()) != null && c1913900znNLJIJJ2.LIZ == 1 && (value = poiBusinessInteractPlugin.LJ().LJJIJ().getValue()) != null && (ditoPageInfo = value.LIZIZ) != null && (extraConfig = ditoPageInfo.getExtraConfig()) != null && (numLIZJ = extraConfig.LIZJ()) != null && numLIZJ.intValue() == 2) {
                PoiDetail poiDetailLJIL2 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL2 != null && (poiServerAbmap4 = poiDetailLJIL2.abMap) != null) {
                    poiDetailHeadOptV22 = poiServerAbmap4.getPoiDetailHeadOptV2();
                } else {
                    poiDetailHeadOptV22 = 0;
                }
                PoiDetail poiDetailLJIL3 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL3 != null && poiDetailLJIL3.getBodyInContainerOffset() != null) {
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior9 = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
                        PoiDetail poiDetailLJIL4 = poiBusinessInteractPlugin.LJIL();
                        if (poiDetailLJIL4 != null) {
                            bodyInContainerOffset = poiDetailLJIL4.getBodyInContainerOffset();
                        }
                        Intrinsics.checkNotNull(bodyInContainerOffset);
                        customBottomBehavior9.Q = C1918330zuW.LIZIZ(bodyInContainerOffset, poiBusinessInteractPlugin.LJI().a.getContext());
                    }
                } else if (poiDetailHeadOptV22 == 3) {
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2 = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW2 instanceof CustomBottomBehavior) && (customBottomBehavior8 = (CustomBottomBehavior) abstractInteractBehaviorGW2) != null) {
                        customBottomBehavior8.Q = C1918330zuW.LJII(poiBusinessInteractPlugin.LJI().a.getContext()) - 1;
                    }
                } else {
                    PoiDetail poiDetailLJIL5 = poiBusinessInteractPlugin.LJIL();
                    if (poiDetailLJIL5 != null && (poiServerAbmap3 = poiDetailLJIL5.abMap) != null && poiServerAbmap3.getHeaderPhotoStyle() == 1) {
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW3 = poiBusinessInteractPlugin.LJI().a.gW();
                        if (abstractInteractBehaviorGW3 instanceof CustomBottomBehavior) {
                            customBottomBehavior7 = (CustomBottomBehavior) abstractInteractBehaviorGW3;
                        } else {
                            customBottomBehavior7 = null;
                        }
                        int iLIZ = poiBusinessInteractPlugin.d - ((int) C1878450ysC.LIZ(poiBusinessInteractPlugin.LJI().a.getContext(), 12.0f));
                        if (customBottomBehavior7 != null) {
                            customBottomBehavior7.Q = iLIZ;
                        }
                    } else {
                        int iLIZ2 = C1918330zuW.LIZ();
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW4 = poiBusinessInteractPlugin.LJI().a.gW();
                        if ((abstractInteractBehaviorGW4 instanceof CustomBottomBehavior) && (customBottomBehavior6 = (CustomBottomBehavior) abstractInteractBehaviorGW4) != null) {
                            customBottomBehavior6.Q = iLIZ2;
                        }
                    }
                }
                com.bytedance.locallife.dito.core.DitoFragment ditoFragmentLJFF = poiBusinessInteractPlugin.LJFF();
                if (ditoFragmentLJFF != null && (recyclerView = ditoFragmentLJFF.l) != null) {
                    recyclerView.invalidateItemDecorations();
                    return;
                }
                return;
            }
            PoiDetail poiDetailLJIL6 = poiBusinessInteractPlugin.LJIL();
            if ((poiDetailLJIL6 != null && poiDetailLJIL6.getTopOffset() != null) || (poiDetailLJIL = poiBusinessInteractPlugin.LJIL()) == null || (poiServerAbmap = poiDetailLJIL.abMap) == null || poiServerAbmap.getHeaderPhotoStyle() != 1 || ((c1913900znNLJIJJ = poiBusinessInteractPlugin.LJIJJ()) != null && c1913900znNLJIJJ.LJI == 1)) {
                PoiDetail poiDetailLJIL7 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL7 != null && (poiServerAbmap2 = poiDetailLJIL7.abMap) != null) {
                    poiDetailHeadOptV2 = poiServerAbmap2.getPoiDetailHeadOptV2();
                } else {
                    poiDetailHeadOptV2 = 0;
                }
                PoiDetail poiDetailLJIL8 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL8 != null && (topOffset = poiDetailLJIL8.getTopOffset()) != null) {
                    int iLIZIZ = C1918330zuW.LIZIZ(topOffset, poiBusinessInteractPlugin.LJI().a.getContext());
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW5 = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW5 instanceof CustomBottomBehavior) && (customBottomBehavior5 = (CustomBottomBehavior) abstractInteractBehaviorGW5) != null && iLIZIZ >= 0) {
                        customBottomBehavior5.LJIIZILJ(C1918330zuW.LJ(iLIZIZ, poiBusinessInteractPlugin.LJ().LJJJI().getValue(), "interact_plugin"));
                    }
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW6 = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW6 instanceof BounceBehavior) && (bounceBehavior2 = (BounceBehavior) abstractInteractBehaviorGW6) != null && iLIZIZ >= 0) {
                        bounceBehavior2.o = iLIZIZ;
                        bounceBehavior2.q = false;
                        WeakReference<V> weakReference = bounceBehavior2.f7979t;
                        if (weakReference != null && (view2 = (View) weakReference.get()) != null) {
                            view2.requestLayout();
                        }
                    }
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW7 = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW7 instanceof BounceExpandBehavior) && (bounceExpandBehavior3 = (BounceExpandBehavior) abstractInteractBehaviorGW7) != null && iLIZIZ >= 0 && bounceExpandBehavior3.o != iLIZIZ) {
                        bounceExpandBehavior3.o = iLIZIZ;
                        bounceExpandBehavior3.q = false;
                        WeakReference<V> weakReference2 = bounceExpandBehavior3.w;
                        if (weakReference2 != null && (view = (View) weakReference2.get()) != null) {
                            view.requestLayout();
                        }
                    }
                } else if (poiDetailHeadOptV2 != 3) {
                    if (poiDetailHeadOptV2 == 4) {
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW8 = poiBusinessInteractPlugin.LJI().a.gW();
                        if ((abstractInteractBehaviorGW8 instanceof CustomBottomBehavior) && (customBottomBehavior2 = (CustomBottomBehavior) abstractInteractBehaviorGW8) != null) {
                            customBottomBehavior2.LJIIZILJ(0);
                        }
                    }
                } else {
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW9 = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW9 instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW9) != null) {
                        customBottomBehavior.LJIIZILJ(C1918330zuW.LJFF(poiBusinessInteractPlugin.LJI().a.getContext()) - 1);
                    }
                }
                PoiDetail poiDetailLJIL9 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL9 != null && (expandOffset = poiDetailLJIL9.getExpandOffset()) != null) {
                    int iLIZIZ2 = C1918330zuW.LIZIZ(expandOffset, poiBusinessInteractPlugin.LJI().a.getContext());
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW10 = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW10 instanceof CustomBottomBehavior) && (customBottomBehavior4 = (CustomBottomBehavior) abstractInteractBehaviorGW10) != null && iLIZIZ2 >= 0) {
                        customBottomBehavior4.k = iLIZIZ2;
                    }
                }
                PoiDetail poiDetailLJIL10 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL10 != null) {
                    enableOverScroll = poiDetailLJIL10.getEnableOverScroll();
                } else {
                    enableOverScroll = null;
                }
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(enableOverScroll, bool) || poiDetailHeadOptV2 >= 3) {
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW11 = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW11 instanceof BounceBehavior) && (bounceBehavior = (BounceBehavior) abstractInteractBehaviorGW11) != null) {
                        bounceBehavior.n = false;
                    }
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW12 = poiBusinessInteractPlugin.LJI().a.gW();
                    if ((abstractInteractBehaviorGW12 instanceof BounceExpandBehavior) && (bounceExpandBehavior = (BounceExpandBehavior) abstractInteractBehaviorGW12) != null) {
                        bounceExpandBehavior.n = false;
                    }
                }
                AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW13 = poiBusinessInteractPlugin.LJI().a.gW();
                if (abstractInteractBehaviorGW13 instanceof CustomBottomBehavior) {
                    customBottomBehavior3 = (CustomBottomBehavior) abstractInteractBehaviorGW13;
                } else {
                    customBottomBehavior3 = null;
                }
                if (customBottomBehavior3 != null) {
                    PoiDetail poiDetailLJIL11 = poiBusinessInteractPlugin.LJIL();
                    if (poiDetailLJIL11 != null && (mustCloseToHalf = poiDetailLJIL11.getMustCloseToHalf()) != null) {
                        customBottomBehavior3.H = mustCloseToHalf.booleanValue();
                    }
                    PoiDetail poiDetailLJIL12 = poiBusinessInteractPlugin.LJIL();
                    if (poiDetailLJIL12 != null && (slowClosePercent = poiDetailLJIL12.getSlowClosePercent()) != null) {
                        customBottomBehavior3.N = slowClosePercent.floatValue();
                    }
                    PoiDetail poiDetailLJIL13 = poiBusinessInteractPlugin.LJIL();
                    if (poiDetailLJIL13 != null && (fastCloseCoefficient = poiDetailLJIL13.getFastCloseCoefficient()) != null) {
                        customBottomBehavior3.g = fastCloseCoefficient.floatValue();
                    }
                    PoiDetail poiDetailLJIL14 = poiBusinessInteractPlugin.LJIL();
                    if (poiDetailLJIL14 != null && (maxUnfoldOffset2 = poiDetailLJIL14.getMaxUnfoldOffset()) != null) {
                        customBottomBehavior3.T = C1918330zuW.LIZIZ(maxUnfoldOffset2, poiBusinessInteractPlugin.LJI().a.getContext());
                        customBottomBehavior3.U = true;
                    }
                    customBottomBehavior3.C = C1918330zuW.LJI(poiBusinessInteractPlugin.LJI().a.getContext());
                }
                AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW14 = poiBusinessInteractPlugin.LJI().a.gW();
                if (!(abstractInteractBehaviorGW14 instanceof BounceExpandBehavior) || (bounceExpandBehavior2 = (BounceExpandBehavior) abstractInteractBehaviorGW14) == null) {
                    return;
                }
                PoiDetail poiDetailLJIL15 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL15 != null && Intrinsics.areEqual(poiDetailLJIL15.getEnableFling(), bool)) {
                    bounceExpandBehavior2.k = false;
                }
                PoiDetail poiDetailLJIL16 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL16 != null && (maxUnfoldOffset = poiDetailLJIL16.getMaxUnfoldOffset()) != null) {
                    int iLIZIZ3 = C1918330zuW.LIZIZ(maxUnfoldOffset, poiBusinessInteractPlugin.LJI().a.getContext());
                    bounceExpandBehavior2.f7982t = iLIZIZ3;
                    if (iLIZIZ3 > 0 && iLIZIZ3 > bounceExpandBehavior2.s) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bounceExpandBehavior2.r = z2;
                }
                PoiDetail poiDetailLJIL17 = poiBusinessInteractPlugin.LJIL();
                if (poiDetailLJIL17 == null || (scrollOffsetToUnfold = poiDetailLJIL17.getScrollOffsetToUnfold()) == null) {
                    return;
                }
                int iLIZ3 = (int) C1878450ysC.LIZ(poiBusinessInteractPlugin.LJI().a.getContext(), scrollOffsetToUnfold.intValue());
                int i = bounceExpandBehavior2.o + iLIZ3;
                bounceExpandBehavior2.s = i;
                if (iLIZ3 <= 0 || bounceExpandBehavior2.f7982t <= i) {
                    z3 = false;
                }
                bounceExpandBehavior2.r = z3;
                return;
            }
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW15 = poiBusinessInteractPlugin.LJI().a.gW();
            if (abstractInteractBehaviorGW15 instanceof CustomBottomBehavior) {
                customBottomBehavior10 = (CustomBottomBehavior) abstractInteractBehaviorGW15;
            }
            int iLIZ4 = poiBusinessInteractPlugin.d - ((int) C1878450ysC.LIZ(poiBusinessInteractPlugin.LJI().a.getContext(), 12.0f));
            Integer value2 = poiBusinessInteractPlugin.LJ().LJJJI().getValue();
            if (value2 == null) {
                value2 = 0;
            }
            int iLJ = C1918330zuW.LJ(iLIZ4, Integer.valueOf(value2.intValue()), "trip");
            if (customBottomBehavior10 == null) {
                return;
            }
            customBottomBehavior10.LJIIZILJ(iLJ);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void onChanged$45(AObjectS174S0100000_37 aObjectS174S0100000_37, Object obj) {
        Object obj2;
        String str;
        String id;
        String str2;
        int i;
        String id2;
        DitoPageInfo pageInfo;
        DitoPageInfo pageInfo2;
        String id3;
        String str3;
        int i2;
        DitoPageInfo pageInfo3;
        DitoPageInfo pageInfo4;
        Map<String, Object> data;
        DitoPageInfo pageInfo5;
        String id4;
        DitoPageInfo pageInfo6;
        DitoPageInfo pageInfo7;
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        String str4 = c1908520zeh.LIZ;
        switch (str4.hashCode()) {
            case -1052983661:
                if (str4.equals("API_REQUEST_ERROR")) {
                    PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin = (PoiMonitorChunkMonitorPlugin) aObjectS174S0100000_37.l0;
                    if (poiMonitorChunkMonitorPlugin.l == null) {
                        DitoPage ditoPage = c1908520zeh.LIZIZ;
                        if (ditoPage != null) {
                            pageInfo7 = ditoPage.getPageInfo();
                        } else {
                            pageInfo7 = null;
                        }
                        poiMonitorChunkMonitorPlugin.l = pageInfo7;
                    }
                    poiMonitorChunkMonitorPlugin.d = true;
                    if (!poiMonitorChunkMonitorPlugin.e) {
                        PoiChainDurationMonitor poiChainDurationMonitor = poiMonitorChunkMonitorPlugin.j.get(poiMonitorChunkMonitorPlugin.h);
                        if (poiChainDurationMonitor != null) {
                            PoiMonitorChunkMonitorPlugin.LJJIIZI(poiChainDurationMonitor, c1908520zeh, ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(poiMonitorChunkMonitorPlugin.h);
                            sb.append(',');
                            sb.append(poiChainDurationMonitor.LIZ);
                            sb.append("=====poi_request_finish");
                            StringBuilderCache.release(sb);
                            break;
                        }
                    } else {
                        PoiChainDurationMonitor poiChainDurationMonitorLJJIIZ = poiMonitorChunkMonitorPlugin.LJJIIZ();
                        C1906330zbA.LIZIZ(poiChainDurationMonitorLJJIIZ);
                        C1903320zWJ.LIZ.LIZIZ(poiChainDurationMonitorLJJIIZ, poiMonitorChunkMonitorPlugin.l);
                        C1015770cQm c1015770cQm = new C1015770cQm("poi_request_send");
                        DitoPage ditoPage2 = c1908520zeh.LIZIZ;
                        if (ditoPage2 != null && (pageInfo6 = ditoPage2.getPageInfo()) != null) {
                            id4 = pageInfo6.getId();
                        } else {
                            id4 = null;
                        }
                        c1015770cQm.LIZ("dito_page_entity_id", id4);
                        c1015770cQm.LIZIZ = poiMonitorChunkMonitorPlugin.g;
                        c1015770cQm.LIZLLL = true;
                        poiChainDurationMonitorLJJIIZ.LJ(c1015770cQm.LIZIZ());
                        PoiMonitorChunkMonitorPlugin.LJJIIZI(poiChainDurationMonitorLJJIIZ, c1908520zeh, ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(poiMonitorChunkMonitorPlugin.h);
                        sb2.append(',');
                        sb2.append(poiChainDurationMonitorLJJIIZ.LIZ);
                        sb2.append("=====poi_request_finish");
                        StringBuilderCache.release(sb2);
                        break;
                    }
                }
                break;
            case -1040011027:
                if (str4.equals("API_REQUEST_START")) {
                    PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin2 = (PoiMonitorChunkMonitorPlugin) aObjectS174S0100000_37.l0;
                    if (poiMonitorChunkMonitorPlugin2.g == 0) {
                        poiMonitorChunkMonitorPlugin2.g = SystemClock.elapsedRealtime();
                        PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin3 = (PoiMonitorChunkMonitorPlugin) aObjectS174S0100000_37.l0;
                        PoiChainDurationMonitor poiChainDurationMonitor2 = poiMonitorChunkMonitorPlugin3.j.get(poiMonitorChunkMonitorPlugin3.h);
                        if (poiChainDurationMonitor2 != null) {
                            PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin4 = (PoiMonitorChunkMonitorPlugin) aObjectS174S0100000_37.l0;
                            C1015770cQm c1015770cQm2 = new C1015770cQm("poi_request_send");
                            c1015770cQm2.LIZ("dito_page_entity_id", (String) ((ConcurrentHashMap) poiChainDurationMonitor2.LJ).get("dito_page_entity_id"));
                            c1015770cQm2.LIZLLL = true;
                            C1015750cQk c1015750cQkLIZIZ = c1015770cQm2.LIZIZ();
                            poiChainDurationMonitor2.LJ(c1015750cQkLIZIZ);
                            poiMonitorChunkMonitorPlugin4.g = c1015750cQkLIZIZ.LIZ;
                            break;
                        }
                    }
                }
                break;
            case -226946541:
                if (str4.equals("REQUEST_SUCCESS")) {
                    final PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin5 = (PoiMonitorChunkMonitorPlugin) aObjectS174S0100000_37.l0;
                    int i3 = poiMonitorChunkMonitorPlugin5.i;
                    if (poiMonitorChunkMonitorPlugin5.f || C1917460zt7.LJ(c1908520zeh.LIZIZ)) {
                        poiMonitorChunkMonitorPlugin5.f = true;
                        final PoiChainDurationMonitor poiChainDurationMonitor3 = poiMonitorChunkMonitorPlugin5.j.get(i3);
                        if (poiChainDurationMonitor3 != null) {
                            C1906330zbA.LJ(poiChainDurationMonitor3);
                            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0zbB
                                @Override // android.view.Choreographer.FrameCallback
                                public final void doFrame(long j) {
                                    String str5;
                                    Map<String, String> map = poiChainDurationMonitor3.LJ;
                                    if (poiMonitorChunkMonitorPlugin5.d) {
                                        str5 = ProfileManager.VERSION;
                                    } else {
                                        str5 = "0";
                                    }
                                    ((ConcurrentHashMap) map).put("is_retry", str5);
                                    C1906330zbA.LJI(poiChainDurationMonitor3, SystemClock.elapsedRealtime(), true, -1, -1L, -1L, null);
                                }
                            });
                        }
                        poiMonitorChunkMonitorPlugin5.i++;
                        break;
                    }
                }
                break;
            case 1306800590:
                if (str4.equals("API_REQUEST_SUCCESS")) {
                    PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin6 = (PoiMonitorChunkMonitorPlugin) aObjectS174S0100000_37.l0;
                    if (poiMonitorChunkMonitorPlugin6.l == null) {
                        DitoPage ditoPage3 = c1908520zeh.LIZIZ;
                        if (ditoPage3 != null) {
                            pageInfo5 = ditoPage3.getPageInfo();
                        } else {
                            pageInfo5 = null;
                        }
                        poiMonitorChunkMonitorPlugin6.l = pageInfo5;
                    }
                    DitoPage ditoPage4 = c1908520zeh.LIZIZ;
                    if (ditoPage4 != null && (pageInfo4 = ditoPage4.getPageInfo()) != null && (data = pageInfo4.getData()) != null) {
                        obj2 = data.get("chunk_name");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                    if (!poiMonitorChunkMonitorPlugin6.e && C1917460zt7.LJ(c1908520zeh.LIZIZ)) {
                        poiMonitorChunkMonitorPlugin6.e = true;
                        PoiMonitorChunkMonitorPlugin.o = poiMonitorChunkMonitorPlugin6.k;
                        PoiChainDurationMonitor poiChainDurationMonitor4 = poiMonitorChunkMonitorPlugin6.j.get(poiMonitorChunkMonitorPlugin6.h);
                        if (poiChainDurationMonitor4 != null) {
                            Map<String, String> map = poiChainDurationMonitor4.LJ;
                            DitoPage ditoPage5 = c1908520zeh.LIZIZ;
                            if (ditoPage5 == null || (pageInfo3 = ditoPage5.getPageInfo()) == null || (id3 = pageInfo3.getId()) == null) {
                                id3 = "";
                            }
                            ((ConcurrentHashMap) map).put("dito_page_entity_id", id3);
                            if (str == null) {
                                str = "";
                            }
                            poiChainDurationMonitor4.LJII("chunk_name", str);
                            PoiBundle poiBundleLJIJJLI = poiMonitorChunkMonitorPlugin6.LJIJJLI();
                            if (poiBundleLJIJJLI != null) {
                                str3 = poiBundleLJIJJLI.bizCode;
                            } else {
                                str3 = null;
                            }
                            poiChainDurationMonitor4.LJII("biz_code", str3);
                            PoiBundle poiBundleLJIJJLI2 = poiMonitorChunkMonitorPlugin6.LJIJJLI();
                            if (poiBundleLJIJJLI2 != null) {
                                i2 = poiBundleLJIJJLI2.routerMode;
                            } else {
                                i2 = PoiRouterExtra.DEFAULT.routerMode;
                            }
                            poiChainDurationMonitor4.LJII("router_mode", String.valueOf(i2));
                            C1903320zWJ.LIZ.LIZIZ(poiChainDurationMonitor4, poiMonitorChunkMonitorPlugin6.l);
                            PoiMonitorChunkMonitorPlugin.LJJIIZI(poiChainDurationMonitor4, c1908520zeh, "0");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(poiMonitorChunkMonitorPlugin6.h);
                            sb3.append(',');
                            sb3.append(poiChainDurationMonitor4.LIZ);
                            sb3.append("=====poi_request_finish");
                            StringBuilderCache.release(sb3);
                            break;
                        }
                    } else if (poiMonitorChunkMonitorPlugin6.e) {
                        PoiChainDurationMonitor poiChainDurationMonitorLJJIIZ2 = poiMonitorChunkMonitorPlugin6.LJJIIZ();
                        Map<String, String> map2 = poiChainDurationMonitorLJJIIZ2.LJ;
                        DitoPage ditoPage6 = c1908520zeh.LIZIZ;
                        if (ditoPage6 == null || (pageInfo2 = ditoPage6.getPageInfo()) == null || (id = pageInfo2.getId()) == null) {
                            id = "";
                        }
                        ((ConcurrentHashMap) map2).put("dito_page_entity_id", id);
                        if (str == null) {
                            str = "";
                        }
                        poiChainDurationMonitorLJJIIZ2.LJII("chunk_name", str);
                        PoiBundle poiBundleLJIJJLI3 = poiMonitorChunkMonitorPlugin6.LJIJJLI();
                        if (poiBundleLJIJJLI3 != null) {
                            str2 = poiBundleLJIJJLI3.bizCode;
                        } else {
                            str2 = null;
                        }
                        poiChainDurationMonitorLJJIIZ2.LJII("biz_code", str2);
                        PoiBundle poiBundleLJIJJLI4 = poiMonitorChunkMonitorPlugin6.LJIJJLI();
                        if (poiBundleLJIJJLI4 != null) {
                            i = poiBundleLJIJJLI4.routerMode;
                        } else {
                            i = PoiRouterExtra.DEFAULT.routerMode;
                        }
                        poiChainDurationMonitorLJJIIZ2.LJII("router_mode", String.valueOf(i));
                        C1906330zbA.LIZIZ(poiChainDurationMonitorLJJIIZ2);
                        C1903320zWJ.LIZ.LIZIZ(poiChainDurationMonitorLJJIIZ2, poiMonitorChunkMonitorPlugin6.l);
                        C1015770cQm c1015770cQm3 = new C1015770cQm("poi_request_send");
                        DitoPage ditoPage7 = c1908520zeh.LIZIZ;
                        if (ditoPage7 != null && (pageInfo = ditoPage7.getPageInfo()) != null) {
                            id2 = pageInfo.getId();
                        } else {
                            id2 = null;
                        }
                        c1015770cQm3.LIZ("dito_page_entity_id", id2);
                        c1015770cQm3.LIZIZ = poiMonitorChunkMonitorPlugin6.g;
                        c1015770cQm3.LIZLLL = true;
                        poiChainDurationMonitorLJJIIZ2.LJ(c1015770cQm3.LIZIZ());
                        PoiMonitorChunkMonitorPlugin.LJJIIZI(poiChainDurationMonitorLJJIIZ2, c1908520zeh, "0");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(poiMonitorChunkMonitorPlugin6.h);
                        sb4.append(',');
                        sb4.append(poiChainDurationMonitorLJJIIZ2.LIZ);
                        sb4.append("=====poi_request_finish");
                        StringBuilderCache.release(sb4);
                        break;
                    }
                }
                break;
        }
    }
}
