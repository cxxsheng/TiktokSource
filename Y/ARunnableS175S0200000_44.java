package Y;

import X.AbstractC21365618cd;
import X.AbstractC21601019Yv;
import X.AnonymousClass1955;
import X.AnonymousClass1956;
import X.C049Y;
import X.C09BC;
import X.C0X7D;
import X.C0ZRH;
import X.C1234850i88;
import X.C1289940jYz;
import X.C1355280lGN;
import X.C1556320qUd;
import X.C1567880qnH;
import X.C1570190qr0;
import X.C1653010t0a;
import X.C18N9;
import X.C18WQ;
import X.C195Y;
import X.C19Z4;
import X.C202371140g;
import X.C21326618Rh;
import X.C21326718Ri;
import X.C21342218Xh;
import X.C21342318Xi;
import X.C21342518Xk;
import X.C21344018Xz;
import X.C21344218Yb;
import X.C21362118c4;
import X.C21364818cV;
import X.C21365018cX;
import X.C21366118ci;
import X.C21366218cj;
import X.C21366318ck;
import X.C21366518cm;
import X.C21366718co;
import X.C21366818cp;
import X.C21386818g3;
import X.C21386918g4;
import X.C21387018g5;
import X.C21399618i7;
import X.C21414318kU;
import X.C21423118lu;
import X.C21462818sJ;
import X.C21463218sN;
import X.C21470318tW;
import X.C21506318zK;
import X.C21604219a1;
import X.C21606819aR;
import X.C21607119aU;
import X.C21607619aZ;
import X.C21607919ac;
import X.C21609119ao;
import X.C21610119ay;
import X.C2168808Ux;
import X.C2312151FVq;
import X.C289450BGa;
import X.C289460BGb;
import X.InterfaceC21363318cG;
import X.InterfaceC21372118dg;
import X.RunnableC780560Uct;
import X.ViewOnClickListenerC21413818kP;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.SensorEventListener;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.ITemplateReadCallback;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.IAdSDKMonitorDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.impl.settings.SettingsManager;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.ies.hunter.ability.ApiType;
import com.bytedance.ies.hunter.ability.HunterBindStartEventAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.ad.splash.button.variant.SplashVariantButtonContainer;
import com.ss.android.ad.splash.core.shake.BDASplashShakeStrategy;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ad.splash.core.ui.material.view.VideoSplashAdMaterialViewHolder;
import com.ss.android.ad.splash.gesture.SplashGestureInteractView;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.network.BaseRequest;
import com.ss.android.mannor_data.model.ComponentRelation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS169S1200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ARunnableS175S0200000_44 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$18(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        ((BaseRequest) aRunnableS175S0200000_44.l0).lambda$onResponseReceived$0((Response) aRunnableS175S0200000_44.l1);
    }

    public static final void run$5(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        ALambdaS169S1200000_44.lambda$semisugar$invoke$lambda$1$lambda$0$0$0((C21399618i7) aRunnableS175S0200000_44.l0, (C21344018Xz) aRunnableS175S0200000_44.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, NumberFormatException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                run$38(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                run$39(this);
                break;
            case 40:
                run$40(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                run$41(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                run$43(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$26(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21609119ao c21609119ao = (C21609119ao) aRunnableS175S0200000_44.l0;
        c21609119ao.a.LJJLIIIJJIZ((Aweme) aRunnableS175S0200000_44.l1);
    }

    public static final void run$27(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21607619aZ c21607619aZ = (C21607619aZ) aRunnableS175S0200000_44.l0;
        c21607619aZ.b.LJJJLL((Exception) aRunnableS175S0200000_44.l1);
    }

    public static final void run$29(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21607919ac c21607919ac = (C21607919ac) aRunnableS175S0200000_44.l0;
        c21607919ac.b.LJIJ((Exception) aRunnableS175S0200000_44.l1);
    }

    public static final void run$30(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        ((C19Z4) aRunnableS175S0200000_44.l0).LJJIII((Map) aRunnableS175S0200000_44.l1);
    }

    public static final void run$33(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        ((C21462818sJ) aRunnableS175S0200000_44.l0).xV((TemplateDataInfo) aRunnableS175S0200000_44.l1);
    }

    public static final void run$43(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        ((AbstractC21601019Yv) aRunnableS175S0200000_44.l0).LIZLLL((C09BC) aRunnableS175S0200000_44.l1);
    }

    public static final void run$12(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21366118ci this$0 = (C21366118ci) aRunnableS175S0200000_44.l0;
        View it = (View) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        AbstractC21365618cd.LJIILIIL(this$0, it);
    }

    public static final void run$13(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21366518cm this$0 = (C21366518cm) aRunnableS175S0200000_44.l0;
        View it = (View) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        AbstractC21365618cd.LJIILIIL(this$0, it);
    }

    public static final void run$19(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21463218sN this$0 = (C21463218sN) aRunnableS175S0200000_44.l0;
        TemplateDataInfo templateDataInfo = (TemplateDataInfo) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(templateDataInfo, "$templateDataInfo");
        this$0.LIZJ(templateDataInfo);
    }

    public static final void run$23(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        ((AnonymousClass1955) aRunnableS175S0200000_44.l0).LIZJ((C1556320qUd) aRunnableS175S0200000_44.l1);
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            adCardDependManager.LIZ().LJJIJIIJI();
        }
    }

    public static final void run$32(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C049Y this_apply = (C049Y) aRunnableS175S0200000_44.l0;
        AbstractC21365618cd this$0 = (AbstractC21365618cd) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.setMiddleHeight(C0X7D.LIZLLL(this$0.getMiddleHeight(), this_apply));
    }

    public static final void run$4(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        SplashVariantButtonContainer this$0 = (SplashVariantButtonContainer) aRunnableS175S0200000_44.l0;
        C2168808Ux variantButtonView = (C2168808Ux) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(variantButtonView, "$variantButtonView");
        this$0.e = variantButtonView.getClickArea();
    }

    public static final void run$41(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        AbstractC21601019Yv abstractC21601019Yv = (AbstractC21601019Yv) aRunnableS175S0200000_44.l0;
        Map map = (Map) aRunnableS175S0200000_44.l1;
        abstractC21601019Yv.getClass();
        abstractC21601019Yv.l = (String) map.get("enterMethod");
        abstractC21601019Yv.f = (JSONObject) map.get("reqId");
    }

    public static final void run$6(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        BDASplashShakeStrategy this$0 = (BDASplashShakeStrategy) aRunnableS175S0200000_44.l0;
        SensorEventListener listener = (SensorEventListener) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        this$0.LIZJ(listener);
    }

    public static final void run$0(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21470318tW c21470318tW = (C21470318tW) aRunnableS175S0200000_44.l0;
        ITemplateReadCallback iTemplateReadCallback = (ITemplateReadCallback) aRunnableS175S0200000_44.l1;
        TemplateDataInfo templateDataInfoLIZIZ = c21470318tW.LIZIZ();
        if (!c21470318tW.LIZLLL.get()) {
            if (templateDataInfoLIZIZ != null && templateDataInfoLIZIZ.getTemplateData() != null && templateDataInfoLIZIZ.getTemplateData().length != 0) {
                iTemplateReadCallback.onSuccess(templateDataInfoLIZIZ);
            } else {
                iTemplateReadCallback.onFail();
            }
            c21470318tW.LIZJ.set(true);
        }
    }

    public static final void run$16(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21344218Yb this$0 = (C21344218Yb) aRunnableS175S0200000_44.l0;
        C21342518Xk videoInfo = (C21342518Xk) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(videoInfo, "$videoInfo");
        FrameLayout.LayoutParams layoutParamsLIZJ = C21342318Xi.LIZJ(this$0.LIZJ.getWidth(), this$0.LIZJ.getHeight(), videoInfo.LJFF, videoInfo.LJ);
        if (layoutParamsLIZJ != null) {
            this$0.LIZJ.setSurfaceLayoutParams(layoutParamsLIZJ);
        }
    }

    public static final void run$17(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        View clickView = (View) aRunnableS175S0200000_44.l0;
        C21364818cV this$0 = (C21364818cV) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(clickView, "$clickView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(clickView, new int[2]);
        InterfaceC21363318cG interfaceC21363318cG = this$0.d;
        if (interfaceC21363318cG != null) {
            interfaceC21363318cG.LIZJ(new RectF(r9[0], r9[1], clickView.getWidth() + r9[0], r9[1] + clickView.getHeight()));
        }
    }

    public static final void run$2(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        List list = (List) aRunnableS175S0200000_44.l0;
        HunterContainerView this$0 = (HunterContainerView) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C21326618Rh.LIZ(this$0.f, new C18N9(ApiType.ABILITY, it.next().getClass().getSimpleName()));
            }
        }
    }

    public static final void run$24(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C1567880qnH c1567880qnH;
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aRunnableS175S0200000_44.l0;
        C1355280lGN c1355280lGN = (C1355280lGN) aRunnableS175S0200000_44.l1;
        C195Y c195y = anonymousClass1955.LJIIJJI;
        if ((c195y instanceof AnonymousClass1956) && (c1567880qnH = ((AnonymousClass1956) c195y).j) != null && c1567880qnH.LIZ == 0 && C1570190qr0.LIZ(anonymousClass1955.LIZLLL)) {
            return;
        }
        if (!AdDisableUnusedTraceExp.LIZ()) {
            AdCardTraceLogger adCardTraceLogger = AdCardTraceLogger.LIZ;
            Boolean bool = Boolean.FALSE;
            adCardTraceLogger.getClass();
            AdCardTraceLogger.LIZ(bool, "is_retry_show_card");
        }
        anonymousClass1955.LJIILJJIL(c1355280lGN, c1355280lGN.LIZ);
    }

    public static final void run$28(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21607119aU c21607119aU = (C21607119aU) aRunnableS175S0200000_44.l0;
        ((C21610119ay) ViewModelProviders.of(c21607119aU.g.feedItemFragment).get(C21610119ay.class)).a.observe((Fragment) aRunnableS175S0200000_44.l1, new AObserverS272S0100000_44(c21607119aU, 22));
    }

    public static final void run$3(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        List list = (List) aRunnableS175S0200000_44.l0;
        HunterPopup this$0 = (HunterPopup) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (list != null) {
            for (Object obj : list) {
                HunterContext hunterContext = this$0.a;
                if (hunterContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                    hunterContext = null;
                }
                C21326618Rh.LIZ(hunterContext, new C18N9(ApiType.ABILITY, obj.getClass().getSimpleName()));
            }
        }
    }

    public static final void run$31(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21606819aR c21606819aR = (C21606819aR) aRunnableS175S0200000_44.l0;
        Aweme aweme = (Aweme) aRunnableS175S0200000_44.l1;
        c21606819aR.h.bl1(5, "video_digg");
        HashMap map = new HashMap();
        c21606819aR.LJJIIJ(aweme, map, true);
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS93S0300000_44(c21606819aR, aweme, map, 5), false));
    }

    public static final void run$34(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        ViewGroup viewGroup = (ViewGroup) aRunnableS175S0200000_44.l0;
        C21362118c4 this$0 = (C21362118c4) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (viewGroup != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = this$0.getWidth() + i;
            int height = this$0.getHeight() + i2;
            C21365018cX c21365018cX = this$0.e;
            if (c21365018cX != null) {
                c21365018cX.a.LIZJ(new RectF(i, i2, width, height));
            }
        }
    }

    public static final void run$36(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        long[] jArr = (long[]) aRunnableS175S0200000_44.l0;
        long[][] jArr2 = (long[][]) aRunnableS175S0200000_44.l1;
        try {
            C18WQ.LJIIJ().getClass();
            C18WQ.LJI(jArr, jArr2, 10016);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl3", "lam58buf4", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static final void run$37(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        SettingsManager this$0 = (SettingsManager) aRunnableS175S0200000_44.l0;
        Throwable t2 = (Throwable) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(t2, "$t");
        int size = this$0.LJFF.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                this$0.LJFF.get(size).onSettingsUpdateFail(-1, "network error", t2);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        this$0.LJI.set(false);
    }

    public static final void run$38(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        List<C289450BGa> reportItemList = (List) aRunnableS175S0200000_44.l0;
        ViewOnClickListenerC21413818kP this$0 = (ViewOnClickListenerC21413818kP) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (reportItemList != null && reportItemList.isEmpty()) {
            return;
        }
        this$0.getClass();
        TimonTransmit.android_view_View_post(this$0, new ARunnableS380S0100000_44(this$0, 99));
        C289460BGb c289460BGb = this$0.a;
        if (c289460BGb == null) {
            return;
        }
        Intrinsics.checkNotNull(reportItemList);
        Intrinsics.checkNotNullParameter(reportItemList, "reportItemList");
        c289460BGb.c = reportItemList;
        c289460BGb.notifyDataSetChanged();
    }

    public static final void run$39(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        List<C21423118lu> list = (List) aRunnableS175S0200000_44.l0;
        ViewOnClickListenerC21413818kP this$0 = (ViewOnClickListenerC21413818kP) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (list != null && !list.isEmpty()) {
            this$0.LIZ(R.id.oa__res_0x7f0a5ff5).setVisibility(0);
            C21414318kU c21414318kU = this$0.c;
            if (c21414318kU != null) {
                c21414318kU.c = list;
                c21414318kU.notifyDataSetChanged();
            }
        }
    }

    public static final void run$40(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C0ZRH extraVideoView = (C0ZRH) aRunnableS175S0200000_44.l0;
        C21342518Xk videoInfo = (C21342518Xk) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(extraVideoView, "$extraVideoView");
        Intrinsics.checkNotNullParameter(videoInfo, "$videoInfo");
        FrameLayout.LayoutParams layoutParamsLIZJ = C21342318Xi.LIZJ(extraVideoView.getWidth(), extraVideoView.getHeight(), videoInfo.LJFF, videoInfo.LJ);
        if (layoutParamsLIZJ != null) {
            extraVideoView.setSurfaceLayoutParams(layoutParamsLIZJ);
        }
        extraVideoView.setSurfaceViewVisibility(0);
    }

    public static final void run$7(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        VideoSplashAdMaterialViewHolder this$0 = (VideoSplashAdMaterialViewHolder) aRunnableS175S0200000_44.l0;
        C21342518Xk videoInfo = (C21342518Xk) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(videoInfo, "$videoInfo");
        FrameLayout.LayoutParams layoutParamsLIZJ = C21342318Xi.LIZJ(this$0.LIZJ.getWidth(), this$0.LIZJ.getHeight(), videoInfo.LJFF, videoInfo.LJ);
        if (layoutParamsLIZJ != null) {
            this$0.LIZJ.setSurfaceLayoutParams(layoutParamsLIZJ);
        }
    }

    public static final void run$8(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        NormalAdButton buttonView = (NormalAdButton) aRunnableS175S0200000_44.l0;
        SplashGestureInteractView this$0 = (SplashGestureInteractView) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(buttonView, "$buttonView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(buttonView, iArr);
        Rect rect = new Rect();
        rect.left = iArr[0];
        rect.top = iArr[1];
        rect.right = buttonView.getWidth() + rect.left;
        rect.bottom = buttonView.getHeight() + rect.top;
        this$0.g = rect;
    }

    public static final void run$1(ARunnableS175S0200000_44 aRunnableS175S0200000_44) throws JSONException {
        String queryParameter;
        HunterBindStartEventAbility this$0 = (HunterBindStartEventAbility) aRunnableS175S0200000_44.l0;
        HunterContext hunterContext = (HunterContext) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C21326718Ri c21326718Ri = this$0.a;
        Uri uri = hunterContext.LIZIZ;
        c21326718Ri.getClass();
        c21326718Ri.LIZIZ = String.valueOf(uri);
        Pair<String, String> pairLIZIZ = HunterUtilsKt.LIZIZ(uri);
        if (pairLIZIZ == null) {
            pairLIZIZ = TuplesKt.to("", "");
        }
        String first = pairLIZIZ.getFirst();
        String second = pairLIZIZ.getSecond();
        if (uri != null) {
            queryParameter = uri.getQueryParameter(Scene.SCENE_SERVICE);
        } else {
            queryParameter = null;
        }
        c21326718Ri.LIZ.putOpt(Scene.SCENE_SERVICE, queryParameter);
        c21326718Ri.LIZ.putOpt("schema", c21326718Ri.LIZIZ);
        c21326718Ri.LIZ.putOpt("channel", first);
        c21326718Ri.LIZ.putOpt("bundle", second);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("douyin_fe_lynx_container_start", c21326718Ri.LIZ, "com.bytedance.ies.hunter.loadHelper.HunterBindStartEvent", "com.bytedance.ies.hunter.loadHelper.HunterBindStartEvent", "sendLog", "()V", "0");
    }

    public static final void run$11(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21366218cj this$0 = (C21366218cj) aRunnableS175S0200000_44.l0;
        C21366818cp goodsButton = (C21366818cp) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(goodsButton, "$goodsButton");
        this$0.getClass();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this$0, iArr);
        int i = iArr[0];
        Rect rect = this$0.k;
        int i2 = i + rect.left;
        int height = iArr[1] - ((this$0.l + rect.bottom) - this$0.getHeight());
        int i3 = this$0.l;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i3);
        layoutParams.topMargin = height;
        layoutParams.leftMargin = i2;
        this$0.LIZLLL(goodsButton.LIZ, layoutParams, null, new ALambdaS928S0100000_44(this$0, 31));
        int iLIZLLL = C0X7D.LIZLLL(105, this$0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iLIZLLL, iLIZLLL);
        int i4 = (iLIZLLL - this$0.l) / 2;
        layoutParams2.leftMargin = i2 - i4;
        layoutParams2.topMargin = height - i4;
        this$0.f4469m = this$0.LIZJ(goodsButton.LJIIL, layoutParams2, 0, true, null, 0);
    }

    public static final void run$15(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21366318ck this$0 = (C21366318ck) aRunnableS175S0200000_44.l0;
        C21366718co storeButtonArea = (C21366718co) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(storeButtonArea, "$storeButtonArea");
        this$0.getClass();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this$0, iArr);
        int i = iArr[0];
        Rect rect = this$0.j;
        int i2 = i + rect.left;
        int height = iArr[1] - ((this$0.k + rect.bottom) - this$0.getHeight());
        int i3 = this$0.k;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i3);
        layoutParams.topMargin = height;
        layoutParams.leftMargin = i2;
        this$0.LIZJ(storeButtonArea.LIZIZ, layoutParams, null, new ALambdaS928S0100000_44(this$0, 33));
    }

    public static final void run$20(ARunnableS175S0200000_44 aRunnableS175S0200000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS175S0200000_44.l0;
        ComponentRelation componentRelation = (ComponentRelation) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentRelation, "$componentRelation");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = componentRelation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "right_in");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.RIGHT_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
    }

    public static final void run$21(ARunnableS175S0200000_44 aRunnableS175S0200000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS175S0200000_44.l0;
        ComponentRelation componentRelation = (ComponentRelation) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentRelation, "$componentRelation");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = componentRelation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "alpha_ion");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.ALPHA_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
    }

    public static final void run$22(ARunnableS175S0200000_44 aRunnableS175S0200000_44) throws JSONException {
        List<String> listEmptyList;
        C21506318zK moveComponentsMethod = (C21506318zK) aRunnableS175S0200000_44.l0;
        ComponentRelation componentRelation = (ComponentRelation) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(moveComponentsMethod, "$moveComponentsMethod");
        Intrinsics.checkNotNullParameter(componentRelation, "$componentRelation");
        JSONObject jSONObject = new JSONObject();
        ComponentRelation.ContainerInfo hide2showContainers = componentRelation.getHide2showContainers();
        if (hide2showContainers == null || (listEmptyList = hide2showContainers.getNameList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectPut = jSONObject.put("target_views", new JSONArray((Collection) listEmptyList)).put("animation", "alpha_ion");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(MannorM…omponentsMethod.ALPHA_IN)");
        moveComponentsMethod.LIZJ(jSONObjectPut);
    }

    public static final void run$25(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aRunnableS175S0200000_44.l0;
        FollowStatus followStatus = (FollowStatus) aRunnableS175S0200000_44.l1;
        c21604219a1.getClass();
        if (!TextUtils.isEmpty(followStatus.getUserId()) && c21604219a1.LJJJLIIL(c21604219a1.h) != null && TextUtils.equals(c21604219a1.LJJJLIIL(c21604219a1.h).getUid(), followStatus.getUserId())) {
            if (c21604219a1.LJJJLIIL(c21604219a1.h) != null) {
                c21604219a1.LJJJLIIL(c21604219a1.h).setFollowStatus(followStatus.getFollowStatus());
            }
            c21604219a1.LLJZ();
            if (followStatus.getFollowStatus() == 0) {
                C202371140g.LIZJ(C202371140g.LIZ, "follow", 5000L, null, 4);
            }
            c21604219a1.LJJLJ(followStatus.getFollowStatus(), true);
        }
    }

    public static final void run$42(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        AbstractC21601019Yv abstractC21601019Yv = (AbstractC21601019Yv) aRunnableS175S0200000_44.l0;
        C09BC c09bc = (C09BC) aRunnableS175S0200000_44.l1;
        if (c09bc != null) {
            abstractC21601019Yv.getClass();
            if (!c09bc.LIZ.equals("video_params")) {
                String str = c09bc.LIZ;
                str.getClass();
                if (!str.equals("on_viewpager_page_selected")) {
                    if (str.equals("async_widget_unsafe_data")) {
                        Object obj = c09bc.LIZIZ;
                        if (obj == null) {
                            obj = null;
                        }
                        abstractC21601019Yv.LJIIZILJ((Map) obj);
                    }
                } else {
                    abstractC21601019Yv.LJIILIIL();
                }
                abstractC21601019Yv.LJIIL(c09bc);
                return;
            }
        }
        C09BC c09bcLJIILLIIL = abstractC21601019Yv.LJIILLIIL(c09bc);
        abstractC21601019Yv.LIZIZ();
        C1653010t0a c1653010t0a = C1653010t0a.LIZ;
        ARunnableS175S0200000_44 aRunnableS175S0200000_442 = new ARunnableS175S0200000_44(abstractC21601019Yv, 0, c09bcLJIILLIIL, 43);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abstractC21601019Yv.getClass().getSimpleName());
        sb.append(" dispathDiffStateOnMainThread");
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        c1653010t0a.LIZ(new RunnableC780560Uct(aRunnableS175S0200000_442, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.18dO] */
    public static final void run$9(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        final C21366218cj this$0 = (C21366218cj) aRunnableS175S0200000_44.l0;
        C21366818cp goodsButton = (C21366818cp) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(goodsButton, "$goodsButton");
        this$0.getClass();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this$0, iArr);
        int i = iArr[0];
        Rect rect = this$0.k;
        int i2 = i + rect.left;
        int height = iArr[1] - ((this$0.l + rect.bottom) - this$0.getHeight());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C0X7D.LIZLLL(80, this$0), C0X7D.LIZLLL(80, this$0));
        layoutParams.leftMargin = i2;
        layoutParams.topMargin = height;
        ImageView imageViewLIZJ = this$0.LIZJ(goodsButton.LJIIJJI, layoutParams, 1, false, new InterfaceC21372118dg() { // from class: X.18dO
            @Override // X.InterfaceC21372118dg
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZ() {
                InterfaceC21372118dg interfaceC21372118dg = this$0.o;
                if (interfaceC21372118dg != null) {
                    interfaceC21372118dg.LIZ();
                }
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZLLL() {
                InterfaceC21372118dg interfaceC21372118dg = this$0.o;
                if (interfaceC21372118dg != null) {
                    interfaceC21372118dg.LIZLLL();
                }
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZJ(InterfaceC21355618b1 animatable) {
                Intrinsics.checkNotNullParameter(animatable, "animatable");
                this$0.n = animatable;
            }

            @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
            public final void onSuccess(AdImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                InterfaceC21372118dg interfaceC21372118dg = this$0.o;
                if (interfaceC21372118dg != null) {
                    interfaceC21372118dg.onSuccess(imageInfo);
                }
            }

            @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
            public final void onFailed(String str, Throwable th) {
                InterfaceC21372118dg interfaceC21372118dg = this$0.o;
                if (interfaceC21372118dg != null) {
                    interfaceC21372118dg.onFailed(str, th);
                }
            }
        }, 1);
        this$0.j = imageViewLIZJ;
        this$0.p = imageViewLIZJ;
        int iLIZLLL = C0X7D.LIZLLL(105, this$0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iLIZLLL, iLIZLLL);
        int i3 = (iLIZLLL - this$0.l) / 2;
        layoutParams2.leftMargin = i2 - i3;
        layoutParams2.topMargin = height - i3;
        this$0.f4469m = this$0.LIZJ(goodsButton.LJIIL, layoutParams2, 0, true, null, 0);
    }

    public static final void run$10(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21366218cj this$0 = (C21366218cj) aRunnableS175S0200000_44.l0;
        C21366818cp goodsButton = (C21366818cp) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(goodsButton, "$goodsButton");
        this$0.getClass();
        float fLIZIZ = C0X7D.LIZIZ(12.0f, this$0);
        C2312151FVq c2312151FVq = new C2312151FVq(null, Float.valueOf(goodsButton.LIZLLL), Integer.valueOf(C21342318Xi.LJIILIIL(goodsButton.LIZJ, "#26161823")), Float.valueOf(fLIZIZ), 115);
        C21342218Xh c21342218Xh = goodsButton.LIZ;
        if (goodsButton.LJIILJJIL) {
            c21342218Xh = goodsButton.LJIILIIL.LJFF;
            c2312151FVq = new C2312151FVq(Boolean.TRUE, Float.valueOf(C0X7D.LIZIZ(goodsButton.LIZLLL, this$0)), Integer.valueOf(C21342318Xi.LJIILIIL(goodsButton.LIZJ, "#26161823")), null, 242);
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this$0, iArr);
        int i = iArr[0] + this$0.k.left;
        int height = iArr[1] + ((this$0.getHeight() - this$0.l) / 2);
        int i2 = this$0.l;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.setMargins(i, height, 0, 0);
        this$0.LIZLLL(c21342218Xh, layoutParams, c2312151FVq, new ALambdaS928S0100000_44(this$0, 30));
        if (goodsButton.LJIILJJIL) {
            int i3 = this$0.l;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i3);
            layoutParams2.setMargins(i, height, 0, 0);
            this$0.LIZLLL(goodsButton.LJIILIIL.LJI, layoutParams2, null, AFLambdaS403S0000000_44.get$arr$(27));
        }
    }

    public static final void run$14(ARunnableS175S0200000_44 aRunnableS175S0200000_44) {
        C21342218Xh c21342218Xh;
        C21366318ck this$0 = (C21366318ck) aRunnableS175S0200000_44.l0;
        C21366718co storeButtonArea = (C21366718co) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(storeButtonArea, "$storeButtonArea");
        this$0.getClass();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this$0, iArr);
        int i = iArr[0] + this$0.j.left;
        int height = iArr[1] + ((this$0.getHeight() - this$0.k) / 2);
        int i2 = this$0.k;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.setMargins(i, height, 0, 0);
        if (storeButtonArea.LJIILLIIL) {
            c21342218Xh = storeButtonArea.LJIILL.LJFF;
        } else {
            c21342218Xh = storeButtonArea.LIZIZ;
        }
        this$0.LIZJ(c21342218Xh, layoutParams, new C2312151FVq(Boolean.TRUE, Float.valueOf(C0X7D.LIZIZ(storeButtonArea.LJFF, this$0)), Integer.valueOf(C21342318Xi.LJIILIIL(storeButtonArea.LJ, "#26161823")), null, 242), new ALambdaS928S0100000_44(this$0, 32));
        if (storeButtonArea.LJIILLIIL) {
            int i3 = this$0.k;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i3);
            layoutParams2.setMargins(i, height, 0, 0);
            this$0.LIZJ(storeButtonArea.LJIILL.LJI, layoutParams2, null, AFLambdaS403S0000000_44.get$arr$(28));
        }
    }

    public static final void run$35(ARunnableS175S0200000_44 aRunnableS175S0200000_44) throws JSONException, NumberFormatException {
        JSONObject jSONObject;
        SDKMonitor sDKMonitorRegisterSDKMonitor;
        C21387018g5 this$0 = (C21387018g5) aRunnableS175S0200000_44.l0;
        JSONObject jSONObject2 = (JSONObject) aRunnableS175S0200000_44.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
        if (iAppContextDepend != null) {
            C21386818g3 c21386818g3 = new C21386818g3();
            c21386818g3.LIZ.putOpt(Constants.APP_ID, iAppContextDepend.getAppId());
            c21386818g3.LIZ.putOpt("app_name", iAppContextDepend.getAppName());
            c21386818g3.LIZ.putOpt("version_code", iAppContextDepend.getVersionCode());
            c21386818g3.LIZ.putOpt("update_version_code", iAppContextDepend.getUpdateVersionCode());
            c21386818g3.LIZ.putOpt("channel", iAppContextDepend.getChannel());
            c21386818g3.LIZ.putOpt("sdk_version", "0.0.65");
            c21386818g3.LIZ.putOpt("params_for_special", "unify_ad_sdk");
            c21386818g3.LIZ.putOpt("ui_scene", this$0.LIZ);
            c21386818g3.LIZIZ.putOpt("duration", Long.valueOf(this$0.LJFF));
            c21386818g3.LIZIZ.putOpt("ui_fps", Double.valueOf(this$0.LJI * 1.01d));
            JSONObject jSONObject3 = c21386818g3.LIZIZ;
            if (jSONObject2 != null && jSONObject2.length() != 0) {
                float f = C1289940jYz.LIZ;
                int iLIZ = this$0.LIZIZ.LIZ();
                List<C1234850i88> listLIZIZ = this$0.LIZIZ.LIZIZ();
                int size = listLIZIZ.size();
                int[] iArr = new int[size];
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "dropFrames.keys()");
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    int i4 = Integer.parseInt(key);
                    int iOptInt = jSONObject2.optInt(key);
                    if (iOptInt > 0) {
                        i += iOptInt;
                        if (i3 < i4) {
                            i3 = i4;
                        }
                        if (i4 >= iLIZ) {
                            i2 += (int) (iOptInt * i4 * f);
                        }
                        Iterator<C1234850i88> it = listLIZIZ.iterator();
                        int i5 = 0;
                        while (it.hasNext()) {
                            int i6 = i5 + 1;
                            if (i4 >= it.next().LIZ()) {
                                iArr[i5] = iArr[i5] + iOptInt;
                            }
                            i5 = i6;
                        }
                    }
                }
                jSONObject = new JSONObject();
                jSONObject.putOpt("all_frame", Integer.valueOf(i));
                jSONObject.putOpt("block_duration", Integer.valueOf(i2));
                jSONObject.putOpt("drop_max", Integer.valueOf(i3));
                ArrayList arrayList = new ArrayList(size);
                int i7 = 0;
                int i8 = 0;
                while (i8 < size) {
                    int i9 = i7 + 1;
                    int iLIZJ = listLIZIZ.get(i7).LIZJ() * iArr[i8];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("level_");
                    sb.append(i9);
                    jSONObject.putOpt(StringBuilderCache.release(sb), Integer.valueOf(iLIZJ));
                    arrayList.add(Integer.valueOf(iLIZJ));
                    i8++;
                    i7 = i9;
                }
                jSONObject.putOpt("drop_x_count", Integer.valueOf(CollectionsKt___CollectionsKt.sumOfInt(arrayList)));
            } else {
                jSONObject = null;
            }
            ExtensionsKt.LIZJ(jSONObject3, jSONObject);
            IAdEventDepend iAdEventDepend = (IAdEventDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdEventDepend.class));
            if (iAdEventDepend != null) {
                JSONObject jSONObject4 = new JSONObject();
                ExtensionsKt.LIZJ(jSONObject4, c21386818g3.LIZ);
                ExtensionsKt.LIZJ(jSONObject4, c21386818g3.LIZIZ);
                ExtensionsKt.LIZJ(jSONObject4, c21386818g3.LIZJ);
                iAdEventDepend.onEventV3("bdad_ui_sample_report", jSONObject4);
            }
            if (C21386918g4.LIZ == null) {
                IAdSDKMonitorDepend iAdSDKMonitorDepend = (IAdSDKMonitorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdSDKMonitorDepend.class));
                if (iAdSDKMonitorDepend != null) {
                    sDKMonitorRegisterSDKMonitor = iAdSDKMonitorDepend.registerSDKMonitor(4264, "0.0.65", null, null, null);
                } else {
                    sDKMonitorRegisterSDKMonitor = null;
                }
                C21386918g4.LIZ = sDKMonitorRegisterSDKMonitor;
            }
            SDKMonitor sDKMonitor = C21386918g4.LIZ;
            if (sDKMonitor != null) {
                sDKMonitor.monitorEvent("bdad_ui_sample_report", c21386818g3.LIZ, c21386818g3.LIZIZ, c21386818g3.LIZJ);
            }
        }
    }

    public ARunnableS175S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public ARunnableS175S0200000_44(AbstractC21601019Yv abstractC21601019Yv, int i, C09BC c09bc, int i2) {
        this.$t = i2;
        this.l0 = abstractC21601019Yv;
        this.l1 = c09bc;
    }
}
