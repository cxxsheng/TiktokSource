package Y;

import X.AnonymousClass1938;
import X.AnonymousClass1955;
import X.AnonymousClass1957;
import X.C1069280dp5;
import X.C1355280lGN;
import X.C1362180lRV;
import X.C1555030qSY;
import X.C1570200qr1;
import X.C1572940qvR;
import X.C192F;
import X.C195J;
import X.C195Q;
import X.C2128408Fj;
import X.C21426618mT;
import X.C215236195b;
import X.C21604219a1;
import X.C21607119aU;
import X.C21607219aV;
import X.C778640UZn;
import X.InterfaceC1573060qvd;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.bytedance.android.ad.sdk.impl.settings.SettingsManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.ab.EnableCleanModelFallback;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.feed.experiment.FeedRightActionOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ARunnableS11S0210000_44 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    public static final void run$5(ARunnableS11S0210000_44 aRunnableS11S0210000_44) {
        AdLog.Log.sendV3$lambda$16((AdLog.Log) aRunnableS11S0210000_44.l0, (Context) aRunnableS11S0210000_44.l1, aRunnableS11S0210000_44.z2);
    }

    public static final void run$6(ARunnableS11S0210000_44 aRunnableS11S0210000_44) {
        AdLog.Log.sendV1$lambda$15((AdLog.Log) aRunnableS11S0210000_44.l0, (Context) aRunnableS11S0210000_44.l1, aRunnableS11S0210000_44.z2);
    }

    @Override // java.lang.Runnable
    public final void run() {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS11S0210000_44 aRunnableS11S0210000_44) {
        C21607119aU c21607119aU = (C21607119aU) aRunnableS11S0210000_44.l0;
        boolean z = aRunnableS11S0210000_44.z2;
        View view = (View) aRunnableS11S0210000_44.l1;
        if (!z) {
            c21607119aU.getClass();
            if (!FeedRightActionOptAB.LIZ() || !c21607119aU.h.isAd()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                view.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, null);
                view.setLongClickable(false);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, c21607119aU.f4530O);
    }

    public static final void run$2(ARunnableS11S0210000_44 aRunnableS11S0210000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aRunnableS11S0210000_44.l0;
        boolean z = aRunnableS11S0210000_44.z2;
        View view = (View) aRunnableS11S0210000_44.l1;
        c21604219a1.getClass();
        if (z || (FeedRightActionOptAB.LIZ() && c21604219a1.h.isAd())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS81S0100000_44(c21604219a1, 23));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
            view.setClickable(false);
        }
    }

    public static final void run$3(ARunnableS11S0210000_44 aRunnableS11S0210000_44) {
        C21607219aV c21607219aV = (C21607219aV) aRunnableS11S0210000_44.l0;
        boolean z = aRunnableS11S0210000_44.z2;
        View view = (View) aRunnableS11S0210000_44.l1;
        if (!z) {
            c21607219aV.getClass();
            if (!FeedRightActionOptAB.LIZ() || !c21607219aV.h.isAd()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                view.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, null);
                view.setLongClickable(false);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, null);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, c21607219aV.S);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, c21607219aV.T);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, c21607219aV.U);
    }

    public static final void run$4(ARunnableS11S0210000_44 aRunnableS11S0210000_44) {
        C1555030qSY c1555030qSYLIZ;
        String strLIZIZ;
        int size;
        SsResponse response = (SsResponse) aRunnableS11S0210000_44.l0;
        boolean z = aRunnableS11S0210000_44.z2;
        SettingsManager this$0 = (SettingsManager) aRunnableS11S0210000_44.l1;
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C778640UZn c778640UZn = (C778640UZn) response.body();
        if (c778640UZn != null) {
            if (Intrinsics.areEqual(c778640UZn.LIZIZ(), "success") && (c1555030qSYLIZ = c778640UZn.LIZ()) != null && (strLIZIZ = c1555030qSYLIZ.LIZIZ()) != null && strLIZIZ.length() > 0) {
                if (z) {
                    try {
                        JSONObject settings = this$0.getSettings();
                        if (settings == null) {
                            settings = new JSONObject();
                        }
                        ExtensionsKt.LIZJ(settings, new JSONObject(c778640UZn.LIZ().LIZIZ()));
                        this$0.LJ.storeString("settings_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(settings));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.im.set1.SettingsManager$updateSettings$4", "onResponse$lambda$1", "java/lang/Exception", ProfileManager.VERSION);
                        IALogDepend iALogDepend = (IALogDepend) ExtensionsKt.LIZ(IALogDepend.class);
                        if (iALogDepend != null) {
                            iALogDepend.e("BDASdkRuntime", "incremental update settings failed", e);
                        }
                    }
                } else {
                    this$0.LJ.storeString("settings_json", c778640UZn.LIZ().LIZIZ());
                }
                this$0.LJ.storeLong("settings_time", c778640UZn.LIZ().LIZJ());
                this$0.LJ.storeString("settings_ctx_infos", c778640UZn.LIZ().LIZ());
                JSONObject settings2 = this$0.getSettings();
                if (settings2 != null && this$0.LJFF.size() - 1 >= 0) {
                    while (true) {
                        int i = size - 1;
                        this$0.LJFF.get(size).onSettingsUpdateSuccess(settings2);
                        if (i < 0) {
                            break;
                        } else {
                            size = i;
                        }
                    }
                }
            } else {
                int size2 = this$0.LJFF.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i2 = size2 - 1;
                        this$0.LJFF.get(size2).onSettingsUpdateFail(-1, "response error, http_code=" + response.code() + ", body=" + response.raw(), null);
                        if (i2 < 0) {
                            break;
                        } else {
                            size2 = i2;
                        }
                    }
                }
            }
            this$0.LJI.set(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.195V, android.view.View$OnLayoutChangeListener] */
    public static final void run$0(ARunnableS11S0210000_44 aRunnableS11S0210000_44) throws JSONException {
        boolean zLJJIIJZLJL;
        boolean zIsInstalledApp;
        int iLIZ;
        View view;
        AwemeRawAd awemeRawAdLIZIZ;
        final AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) aRunnableS11S0210000_44.l0;
        boolean z = aRunnableS11S0210000_44.z2;
        C1355280lGN c1355280lGN = (C1355280lGN) aRunnableS11S0210000_44.l1;
        if (!anonymousClass1955.LJJIFFI) {
            if (!z && !AdDisableUnusedTraceExp.LIZ()) {
                AdCardTraceLogger adCardTraceLogger = AdCardTraceLogger.LIZ;
                Aweme aweme = anonymousClass1955.LIZLLL;
                adCardTraceLogger.getClass();
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && AdCardTraceLogger.LJIIIIZZ(aweme)) {
                    CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme);
                    AdCardTraceLogger.LJ.set(System.currentTimeMillis());
                    C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(AdCardTraceLogger.LIZIZ(adCardTraceLogger, awemeRawAdLIZIZ, "adtrace_try_show"));
                    c1570200qr1LIZ.LJFF = Integer.valueOf(AdCardTraceLogger.LIZLLL(awemeRawAdLIZIZ));
                    c1570200qr1LIZ.LJIILIIL.LIZ(AdCardTraceLogger.LIZJ(cardStructLIZIZ));
                    c1570200qr1LIZ.LIZIZ();
                    AdCardTraceLogger.LIZJ = new C195Q(aweme);
                }
            }
            String str = c1355280lGN.LIZIZ;
            InterfaceC1573060qvd<AwemeRawAd> interfaceC1573060qvd = anonymousClass1955.LIZIZ;
            boolean z2 = false;
            if (interfaceC1573060qvd != null && !interfaceC1573060qvd.LJFF()) {
                anonymousClass1955.LJII("component render abnormal");
            } else {
                AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                if (adCardDependManager.LIZ() != null && !CommonAdDataBaseUtils.LJJLIIIJL(anonymousClass1955.LIZLLL)) {
                    anonymousClass1955.LJII("not satisfied");
                } else if (adCardDependManager.LIZ() != null && adCardDependManager.LIZ().LJIJ()) {
                    anonymousClass1955.LJII("has shown once");
                } else {
                    Aweme aweme2 = anonymousClass1955.LIZLLL;
                    if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null && AwemeRawAdExtensions.LIZIZ(anonymousClass1955.LIZLLL).canShowLynxBtn2CardAnim()) {
                        anonymousClass1955.LJII("lynx card not satisfied");
                    } else {
                        Boolean value = anonymousClass1955.LJJIJIIJIL.l.getValue();
                        if (((Boolean) EnableCleanModelFallback.LIZ.getValue()).booleanValue() && anonymousClass1955.LJFF.e && (value == null || !value.booleanValue())) {
                            anonymousClass1955.LJII("is in clean mode");
                        } else {
                            if (adCardDependManager.LIZ() != null) {
                                zLJJIIJZLJL = adCardDependManager.LIZ().LJJIIJZLJL(anonymousClass1955.LIZLLL);
                                zIsInstalledApp = ToolUtils.isInstalledApp(anonymousClass1955.LIZJ, adCardDependManager.LIZ().LJIILJJIL(anonymousClass1955.LIZLLL));
                            } else {
                                zLJJIIJZLJL = false;
                                zIsInstalledApp = false;
                            }
                            if (CommonAdDataBaseUtils.LJJLIIIJJIZ(anonymousClass1955.LIZLLL) && (zLJJIIJZLJL || zIsInstalledApp)) {
                                anonymousClass1955.LJII("already download started or installed");
                            } else {
                                AdHalfWebPageContainer adHalfWebPageContainer = anonymousClass1955.LJFF;
                                adHalfWebPageContainer.getClass();
                                if (!ViewUtils.LJII(adHalfWebPageContainer) && !anonymousClass1955.LJJIII) {
                                    AnonymousClass1957 anonymousClass1957 = anonymousClass1955.LJIILLIIL;
                                    if (anonymousClass1957 != null && anonymousClass1957.g) {
                                        anonymousClass1955.LJII("top page is showing");
                                    } else {
                                        String strLIZIZ = anonymousClass1955.LIZIZ();
                                        if (!TextUtils.isEmpty(strLIZIZ) && TextUtils.equals(str, "passive_show") && adCardDependManager.LIZ() != null && adCardDependManager.LIZ().LJIILLIIL()) {
                                            anonymousClass1955.LJII("search: just enter");
                                        } else if (!TextUtils.isEmpty(strLIZIZ)) {
                                            anonymousClass1955.LJIIIIZZ(strLIZIZ);
                                        } else if (!TextUtils.isEmpty(anonymousClass1955.LJJII)) {
                                            anonymousClass1955.LJIIIIZZ(anonymousClass1955.LJJII);
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                } else {
                                    anonymousClass1955.LJII("already shown once");
                                }
                            }
                        }
                    }
                }
            }
            if (!z2) {
                C21426618mT.LIZIZ("卡片", "卡片展示失败");
                return;
            }
            C21426618mT.LIZIZ("卡片", "卡片展示");
            if (anonymousClass1955.LJ == 0 && (view = anonymousClass1955.LJIIIZ) != null) {
                AnonymousClass1938.LIZ(anonymousClass1955.LJFF, view);
                ?? r1 = new View.OnLayoutChangeListener() { // from class: X.195V
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        AnonymousClass1955 anonymousClass19552 = anonymousClass1955;
                        TimonTransmit.android_view_View_post(anonymousClass19552.LJIIIZ, new ARunnableS380S0100000_44(anonymousClass19552, 44));
                    }
                };
                anonymousClass1955.LJJI = r1;
                anonymousClass1955.LJIIIZ.addOnLayoutChangeListener(r1);
            }
            if (anonymousClass1955.LJIIIZ != null) {
                if (AnonymousClass1938.LJIIZILJ(anonymousClass1955.LIZLLL)) {
                    View view2 = anonymousClass1955.LJIIIZ;
                    C2128408Fj.LIZIZ(view2, 200L, view2.getAlpha(), 0.0f);
                } else {
                    if (C1069280dp5.LIZ(anonymousClass1955.LIZJ)) {
                        iLIZ = -C1362180lRV.LIZ(anonymousClass1955.LJIIIZ);
                    } else {
                        iLIZ = C1362180lRV.LIZ(anonymousClass1955.LJIIIZ);
                    }
                    View view3 = anonymousClass1955.LJIIIZ;
                    C2128408Fj.LIZIZ(view3, 200L, view3.getAlpha(), 0.0f);
                    View view4 = anonymousClass1955.LJIIIZ;
                    C1362180lRV.LIZIZ(view4, view4.getTranslationX(), iLIZ);
                }
            }
            C195J c195j = anonymousClass1955.LJJIJL;
            if (c195j != null) {
                c195j.a.setValue(new C192F(true, AnonymousClass1938.LJIIZILJ(anonymousClass1955.LIZLLL)));
                MutableLiveData mutableLiveData = anonymousClass1955.LJJIJL.i;
                C215236195b c215236195b = new C215236195b();
                c215236195b.LIZ(new AObjectS333S0100000_44(anonymousClass1955, 4));
                mutableLiveData.setValue(c215236195b.LIZ);
            }
            anonymousClass1955.LJIJ.postDelayed(new ARunnableS380S0100000_44(anonymousClass1955, 42), 200L);
            AdViewTagService.LIZJ().LIZIZ(anonymousClass1955.LJFF, anonymousClass1955.LIZLLL, "feed_card_picture", "card_web");
        }
    }

    public ARunnableS11S0210000_44(AnonymousClass1955 anonymousClass1955, C1355280lGN c1355280lGN, int i) {
        this.$t = i;
        this.l0 = anonymousClass1955;
        this.z2 = false;
        this.l1 = c1355280lGN;
    }

    public ARunnableS11S0210000_44(Object obj, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z2 = z;
        this.l1 = obj2;
    }
}
