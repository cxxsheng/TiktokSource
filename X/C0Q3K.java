package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.business.container.AnnieXLiveCard;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.SubtitleEventType;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Q3K, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3K {
    public final Context LIZ;
    public final IRoom LIZIZ;
    public final DataCenter LIZJ;
    public final ViewGroup LIZLLL;
    public final C0Q2G LJ;
    public final int LJFF;
    public C0Q3O LJI;
    public C1486630ogE LJII;
    public final AtomicBoolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public final void LIZIZ() {
        AnnieXLynxView annieXLynxView;
        C1486630ogE c1486630ogE;
        AnnieXLynxView annieXLynxView2;
        C1486630ogE c1486630ogE2 = this.LJII;
        if (c1486630ogE2 != null && (annieXLynxView = c1486630ogE2.a) != null && annieXLynxView.getVisibility() == 0 && (c1486630ogE = this.LJII) != null && (annieXLynxView2 = c1486630ogE.a) != null) {
            UtilityKotlinExtentionsKt.LJIJJ(annieXLynxView2);
        }
    }

    public final void LJFF() {
        C1486630ogE c1486630ogE;
        AnnieXLynxView annieXLynxView;
        AnnieXLynxView annieXLynxView2;
        C1486630ogE c1486630ogE2 = this.LJII;
        if ((c1486630ogE2 != null && (annieXLynxView2 = c1486630ogE2.a) != null && annieXLynxView2.getVisibility() == 0) || (c1486630ogE = this.LJII) == null || (annieXLynxView = c1486630ogE.a) == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(annieXLynxView);
    }

    public final void LIZJ() {
        ALogger.i("RadioStageContainerWidget", "onSubtitleStateStart onStart--");
        this.LJIIIZ = true;
        LJI("subtitle");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", Integer.valueOf(SubtitleEventType.STATE_START.ordinal()));
        LJ(jsonObject);
    }

    public final void LIZLLL() {
        ALogger.i("RadioStageContainerWidget", "onSubtitleStateStop onStop--");
        this.LJIIIZ = false;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", Integer.valueOf(SubtitleEventType.STATE_STOP.ordinal()));
        LJ(jsonObject);
        LJII("subtitle");
    }

    public final void LJ(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("data", jsonObject);
        jsonObject2.addProperty("type", "subtitle");
        C1486630ogE c1486630ogE = this.LJII;
        if (c1486630ogE != null) {
            c1486630ogE.sendJsEvent("onLinkmicStatusChange", jsonObject2);
        }
    }

    public final void LIZ(boolean z) {
        final AnnieXLynxView annieXLynxView;
        C1486630ogE c1486630ogE = this.LJII;
        if (c1486630ogE != null && (annieXLynxView = c1486630ogE.a) != null) {
            ViewGroup.LayoutParams layoutParams = annieXLynxView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            final FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (!z) {
                TimonTransmit.android_view_View_post(this.LIZLLL, new Runnable() { // from class: X.0Q3L
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iLJJI;
                        Integer numValueOf = Integer.valueOf(this.a.LIZLLL.getWidth());
                        if (numValueOf.intValue() > 0) {
                            iLJJI = numValueOf.intValue();
                        } else {
                            iLJJI = C1621630sBy.LJJI();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("adapterSize !isPortrait width:");
                        sb.append(iLJJI);
                        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
                        FrameLayout.LayoutParams layoutParams3 = layoutParams2;
                        int i = iLJJI / 4;
                        layoutParams3.leftMargin = i;
                        layoutParams3.rightMargin = i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxView, layoutParams3);
                    }
                });
                return;
            }
            layoutParams2.leftMargin = C1621630sBy.LIZJ(0.0f);
            layoutParams2.rightMargin = C1621630sBy.LIZJ(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxView, layoutParams2);
        }
    }

    public final void LJII(String str) {
        ViewParent parent;
        ViewGroup viewGroup;
        AnnieXLynxView annieXLynxView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUnLoadMainCard--");
        sb.append(str);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        if (!this.LJIIIZ && !this.LJIIJ) {
            ALogger.i("RadioStageContainerWidget", "real--unloadMessageMainCard");
            C1486630ogE c1486630ogE = this.LJII;
            if (c1486630ogE != null) {
                c1486630ogE.release();
            }
            C1486630ogE c1486630ogE2 = this.LJII;
            AnnieXLynxView annieXLynxView2 = null;
            if (c1486630ogE2 != null && (annieXLynxView = c1486630ogE2.a) != null) {
                parent = annieXLynxView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                C1486630ogE c1486630ogE3 = this.LJII;
                if (c1486630ogE3 != null) {
                    annieXLynxView2 = c1486630ogE3.a;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, annieXLynxView2);
            }
            this.LJIIIIZZ.set(false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.gqu);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            C0Q3O c0q3o = this.LJI;
            if (c0q3o != null) {
                c0q3o.onStop();
            }
        }
    }

    public final void LJI(String str) {
        BaseMultiLinkWindowManager baseMultiLinkWindowManager;
        WindowListHelper windowListHelper;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryLoadMainCard start--");
        sb.append(str);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        boolean z = false;
        if (this.LJIIIIZZ.compareAndSet(false, true)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real LoadMainCard--");
            sb2.append(str);
            ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb2));
            final DataCenter dataCenter = this.LIZJ;
            if (dataCenter != null) {
                Context context = this.LIZ;
                int iLJJIJ = 108;
                if (C314080CCt.LIZ.getValue().booleanValue() && C1503405np.LIZJ()) {
                    iLJJIJ = 108 + ((int) C1621630sBy.LJJIJ(C1503405np.LIZ(C1621630sBy.LJI())));
                }
                int i = (iLJJIJ + 120) - 19;
                C0Q3M c0q3m = new SSettingKey<C0Q3N>() { // from class: X.0Q3M
                    {
                        new C0Q3N();
                        new C0Q3N();
                    }
                };
                final String strLIZIZ = c0q3m.getValue().LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "http://10.71.189.224:60006/pages/radio_message_text_contaienr/template.js?business_type=livelinkmic&business_group=livelinkmic";
                }
                Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
                builderBuildUpon.appendQueryParameter("avatar_bottom", String.valueOf(i));
                if (str.equals("subtitle")) {
                    builderBuildUpon.appendQueryParameter("subtitle_state", ProfileManager.VERSION);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loadMessageMainCard initGuestSize:");
                sb3.append(this.LJFF);
                ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb3));
                int i2 = this.LJFF;
                AnnieXLynxView annieXLynxView = null;
                if (i2 > 0) {
                    builderBuildUpon.appendQueryParameter("radiolink_guest_size", String.valueOf(i2 - 1));
                } else if (C669130Q6i.LIZ()) {
                    C0CAV c0cavLJI = C309840ByV.LJI();
                    if ((c0cavLJI instanceof BaseMultiLinkWindowManager) && (baseMultiLinkWindowManager = (BaseMultiLinkWindowManager) c0cavLJI) != null && (windowListHelper = baseMultiLinkWindowManager.q) != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
                        builderBuildUpon.appendQueryParameter("radiolink_guest_size", String.valueOf(value.size() - 1));
                    }
                }
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String strLIZ = c0q3m.getValue().LIZ();
                if (strLIZ == null) {
                    strLIZ = "sslocal://webcast_lynxview?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";
                }
                Uri uriBuild = Uri.parse(strLIZ).buildUpon().appendQueryParameter("url", string).build();
                CommonLifecycle commonLifecycle = new CommonLifecycle() { // from class: X.0Q3G
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        super.onLoadSuccess(view);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("HybridCard load success:");
                        sb4.append(strLIZIZ);
                        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb4));
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInnerFallback(int i3, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        super.onInnerFallback(i3, errorMessage);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("HybridCard onInnerFallback errorMessage=");
                        sb4.append(errorMessage);
                        sb4.append(", url:");
                        sb4.append(strLIZIZ);
                        ALogger.e("RadioStageContainerWidget", StringBuilderCache.release(sb4));
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadFail(View view, String str2, String str3) {
                        super.onLoadFail(view, str2, str3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("HybridCard load fail reason=");
                        sb4.append(str3);
                        sb4.append(", url:");
                        sb4.append(strLIZIZ);
                        ALogger.e("RadioStageContainerWidget", StringBuilderCache.release(sb4));
                    }
                };
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intrinsics.checkNotNull(uriBuild);
                C1486630ogE c1486630ogELIZ = C1486600ogB.LIZ(context, uriBuild, commonLifecycle, jCurrentTimeMillis, dataCenter);
                final C0Q2G c0q2g = this.LJ;
                if (c1486630ogELIZ.a instanceof AnnieXLiveCard) {
                    c1486630ogELIZ.registerMethod("registerMessage", new BaseStatefulMethod.Provider() { // from class: X.0Pix
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            MessageHub messageHubLJIILIIL;
                            DataCenter dataCenter2 = dataCenter;
                            C0Q2G c0q2g2 = c0q2g;
                            if (c0q2g2 != null) {
                                messageHubLJIILIIL = c0q2g2.LJIILIIL();
                            } else {
                                messageHubLJIILIIL = null;
                            }
                            return new C0Q4O(dataCenter2, messageHubLJIILIIL);
                        }
                    });
                } else {
                    c1486630ogELIZ.registerMethod("registerMessage", new BaseStatefulMethod.Provider(dataCenter, c0q2g) { // from class: com.bytedance.android.live.liveinteract.utils.LynxJSRegisterUtil$registerImWrdsMessage$3
                        public final Lazy a;

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod<?, ?> provideMethod() {
                            return (BaseStatefulMethod) this.a.getValue();
                        }

                        {
                            this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS540S0200000_15(dataCenter, c0q2g, 27));
                        }
                    });
                }
                c1486630ogELIZ.Z90();
                c1486630ogELIZ.registerMethod("registerMessageLatch", new BaseStatefulMethod.Provider() { // from class: X.0Piz
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).provideRegisterMessageLatchMethod(dataCenter);
                    }
                });
                c1486630ogELIZ.registerMethod("registerWrds", new BaseStatefulMethod.Provider() { // from class: X.0Pmt
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        C0Q2G c0q2g2 = c0q2g;
                        if (c0q2g2 != null) {
                            return new C670610QCa(c0q2g2.LJIILIIL());
                        }
                        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).provideRegisterWRDSMethod(dataCenter);
                    }
                });
                c1486630ogELIZ.yp0(null, null);
                this.LJII = c1486630ogELIZ;
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.gqu);
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                if (viewGroup != null) {
                    C1486630ogE c1486630ogE = this.LJII;
                    if (c1486630ogE != null) {
                        annieXLynxView = c1486630ogE.a;
                    }
                    viewGroup.addView(annieXLynxView, layoutParams);
                }
                if (this.LIZ.getResources().getConfiguration().orientation == 1) {
                    z = true;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("loadMessageMainCard isPortrait:");
                sb4.append(z);
                ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb4));
                if (!z) {
                    LIZ(z);
                }
            }
            C0Q3O c0q3o = this.LJI;
            if (c0q3o != null) {
                c0q3o.onStart();
            }
        }
    }

    public C0Q3K(Context context, IRoom iRoom, DataCenter dataCenter, ViewGroup mLinkRootView, C0Q2G c0q2g, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        this.LIZ = context;
        this.LIZIZ = iRoom;
        this.LIZJ = dataCenter;
        this.LIZLLL = mLinkRootView;
        this.LJ = c0q2g;
        this.LJFF = i;
        this.LJIIIIZZ = new AtomicBoolean(false);
    }

    public /* synthetic */ C0Q3K(Context context, IRoom iRoom, DataCenter dataCenter, ViewGroup viewGroup, boolean z, C0Q2G c0q2g, int i) {
        this(context, iRoom, dataCenter, viewGroup, (i & 32) != 0 ? null : c0q2g, 0);
    }
}
