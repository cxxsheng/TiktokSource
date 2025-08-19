package Y;

import X.C0OOI;
import X.C0OTT;
import X.C0OTX;
import X.C0OWV;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListListingPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListRootPresenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListTopPresenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil;
import com.bytedance.android.livesdk.livecommerce.utils.LiveSettingKeys;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionCallback;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionDsl;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ARunnableS149S0000000_14 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                ECPreloadGeckoChannelUtil.LIZ();
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ARunnableS149S0000000_14(int r2) {
        /*
            r1 = this;
            r1.$t = r2
            switch(r2) {
                case 0: goto La;
                case 1: goto L5;
                case 2: goto La;
                default: goto L5;
            }
        L5:
            r0 = r1
        L6:
            r0.<init>()
            return
        La:
            r0 = r1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS149S0000000_14.<init>(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0OTO] */
    public static final void run$0(ARunnableS149S0000000_14 aRunnableS149S0000000_14) {
        Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
        C0OOI.LIZ().LIZ(new C0OTX() { // from class: X.0OTO
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0OTX
            public void onEvent(String eventName, Object obj) {
                InterfaceC621790OKg interfaceC621790OKgLJJIJLIJ;
                String str;
                ILigoStrategyService iLigoStrategyService;
                ILigoEventSource iLigoEventSourceWithCustomEventSource;
                String str2;
                String str3;
                IECAPTService iECAPTService;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (Intrinsics.areEqual(eventName, "product_click")) {
                    if ((obj instanceof C623810OSa) && obj != null) {
                        C623810OSa c623810OSa = (C623810OSa) obj;
                        String str4 = c623810OSa.LIZ;
                        String str5 = c623810OSa.LIZIZ;
                        C0OP6 c0op6 = c623810OSa.LIZJ;
                        int i = c623810OSa.LIZLLL;
                        if (i != 3 && (iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class)) != null) {
                            iECAPTService.record(new C347630DdG(c0op6));
                        }
                        if (i == 3) {
                            C0OTQ c0otqLJJIL = ControllerCenter.LIZLLL(str4, str5).LJJIL();
                            String productId = c0op6.getProductId();
                            c0otqLJJIL.getClass();
                            if (productId != null && productId.length() != 0) {
                                Map<String, C0OTR> map = c0otqLJJIL.LIZIZ;
                                C0OTR c0otr = (C0OTR) ((LinkedHashMap) map).get(productId);
                                if (c0otr == null) {
                                    c0otr = new C0OTR();
                                }
                                c0otr.LIZLLL(System.currentTimeMillis());
                                c0otr.LIZJ(c0otr.LIZ() + 1);
                                Iterator<C0OTU> it = c0otqLJJIL.LJ.iterator();
                                while (it.hasNext()) {
                                    C0OTU next = it.next();
                                    if (productId == null) {
                                        str3 = "";
                                    } else {
                                        str3 = productId;
                                    }
                                    next.LIZ(str3, c0otr);
                                }
                                map.put(productId, c0otr);
                            }
                        } else {
                            C0OTQ c0otqLJJIL2 = ControllerCenter.LIZLLL(str4, str5).LJJIL();
                            String productId2 = c0op6.getProductId();
                            c0otqLJJIL2.getClass();
                            if (productId2 != null && productId2.length() != 0) {
                                Map<String, C0OTR> map2 = c0otqLJJIL2.LIZ;
                                C0OTR c0otr2 = (C0OTR) ((LinkedHashMap) map2).get(productId2);
                                if (c0otr2 == null) {
                                    c0otr2 = new C0OTR();
                                }
                                c0otr2.LIZLLL(System.currentTimeMillis());
                                c0otr2.LIZJ(c0otr2.LIZ() + 1);
                                Iterator<C0OTU> it2 = c0otqLJJIL2.LJ.iterator();
                                while (it2.hasNext()) {
                                    C0OTU next2 = it2.next();
                                    if (productId2 == null) {
                                        str2 = "";
                                    } else {
                                        str2 = productId2;
                                    }
                                    next2.LIZ(str2, c0otr2);
                                }
                                map2.put(productId2, c0otr2);
                            }
                            if (i != 3 && (iLigoStrategyService = (ILigoStrategyService) ECSdk.INSTANCE.getService(ILigoStrategyService.class)) != null && (iLigoEventSourceWithCustomEventSource = iLigoStrategyService.withCustomEventSource("live")) != null) {
                                iLigoEventSourceWithCustomEventSource.sendEvent("click_product", new JSONObject());
                            }
                        }
                        InterfaceC621790OKg interfaceC621790OKgLJJIJLIJ2 = ControllerCenter.LIZLLL(str4, str5).LJJIJLIJ();
                        if (interfaceC621790OKgLJJIJLIJ2 != null) {
                            interfaceC621790OKgLJJIJLIJ2.LJFF(c0op6.getProductId());
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(eventName, "product_show") && (obj instanceof C0OT7) && obj != null) {
                    C0OT7 c0ot7 = (C0OT7) obj;
                    String str6 = c0ot7.LIZ;
                    String str7 = c0ot7.LIZIZ;
                    C0OP6 c0op62 = c0ot7.LIZJ;
                    int i2 = c0ot7.LIZLLL;
                    C0OTQ c0otqLJJIL3 = ControllerCenter.LIZLLL(str6, str7).LJJIL();
                    String productId3 = c0op62.getProductId();
                    c0otqLJJIL3.getClass();
                    if (StringUtilKt.isNotNullOrEmpty(productId3) && productId3 != null) {
                        Map<String, C0OTV> map3 = c0otqLJJIL3.LIZJ;
                        C0OTV c0otv = (C0OTV) ((LinkedHashMap) map3).get(productId3);
                        C0OTV c0otv2 = c0otv;
                        if (c0otv == null) {
                            c0otv2 = new Object() { // from class: X.0OTV

                                @SerializedName("show_times")
                                public int LIZ;

                                public final int LIZ() {
                                    return this.LIZ;
                                }

                                public final void LIZIZ(int i3) {
                                    this.LIZ = i3;
                                }
                            };
                        }
                        c0otv2.LIZIZ(c0otv2.LIZ() + 1);
                        Iterator<C0OTU> it3 = c0otqLJJIL3.LJ.iterator();
                        while (it3.hasNext()) {
                            C0OTU next3 = it3.next();
                            if (productId3 == null) {
                                str = "";
                            } else {
                                str = productId3;
                            }
                            next3.LIZIZ(str, c0otv2);
                        }
                        map3.put(productId3, c0otv2);
                    }
                    if (i2 == 1 && (interfaceC621790OKgLJJIJLIJ = ControllerCenter.LIZLLL(str6, str7).LJJIJLIJ()) != null) {
                        interfaceC621790OKgLJJIJLIJ.LIZJ(c0op62.getProductId());
                    }
                }
            }
        });
        ILigoStrategyService iLigoStrategyService = (ILigoStrategyService) ECSdk.INSTANCE.getService(ILigoStrategyService.class);
        if (iLigoStrategyService != null) {
            iLigoStrategyService.registerEventProcessDecisionHandler(null, new ILigoDecisionHandler() { // from class: X.1Gk6
                @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler
                public final void execute(String decision) {
                    Intrinsics.checkNotNullParameter(decision, "decision");
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LIGO");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on decision:: ");
                    sb.append(decision);
                    sb.append(", ignore");
                    eCLoggerTag.d(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler
                public final void execute(LigoDecisionDsl decision, final ILigoDecisionCallback iLigoDecisionCallback) {
                    String service;
                    String action;
                    Intrinsics.checkNotNullParameter(decision, "decision");
                    InterfaceC2346711Gmo interfaceC2346711Gmo = null;
                    Context contextLJJIJL = ControllerCenter.LIZLLL(null, null).LJJIJL();
                    if (contextLJJIJL != null && (service = decision.getService()) != null && (action = decision.getAction()) != null) {
                        C0OSP c0osp = new C0OSP(service, action, C2345331Gka.LIZ(action, decision.getParams()));
                        Lazy<LiveDynamicContext> lazy2 = LiveDynamicContext.LIZJ;
                        InterfaceC624920OWh interfaceC624920OWhLIZ = C623880OSh.LIZ().LIZ();
                        if (iLigoDecisionCallback != null) {
                            interfaceC2346711Gmo = new InterfaceC2346711Gmo() { // from class: X.1Gk7
                                @Override // X.InterfaceC2346711Gmo
                                public final void onSuccess() {
                                    iLigoDecisionCallback.onSuccess();
                                }

                                @Override // X.InterfaceC2346711Gmo
                                public final void onFail(int i, String str) {
                                    if (i != 0) {
                                        if (i == 1) {
                                            i = 1;
                                        }
                                    } else {
                                        i = 0;
                                    }
                                    iLigoDecisionCallback.onFail(i, str);
                                }
                            };
                        }
                        interfaceC624920OWhLIZ.LIZ(contextLJJIJL, c0osp, null, null, interfaceC2346711Gmo);
                    }
                }
            });
        }
    }

    public static final void run$2(ARunnableS149S0000000_14 aRunnableS149S0000000_14) {
        try {
            try {
                if (ECSdk.INSTANCE.isInitialized() && LiveSettingKeys.getEC_LIVE_EVENT_BUS_REGISTER_OPT() && !C0OWV.LIZ.booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(EntryController.class);
                    arrayList.add(ExtraController.class);
                    arrayList.add(LivePromotionListRootPresenter.class);
                    arrayList.add(LivePromotionListTopPresenter.class);
                    arrayList.add(LivePromotionListListingPresenter.class);
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.greenrobot.eventbus.SubscriberMethodFinder");
                    Class<?> cls = Boolean.TYPE;
                    Constructor declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(EventBus.class, List.class, cls, cls);
                    declaredConstructor.setAccessible(true);
                    Object objNewInstance = declaredConstructor.newInstance(EventBus.getDefault(), new ArrayList(), Boolean.FALSE, Boolean.TRUE);
                    Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("findSubscriberMethods", cls, cls, Class.class, Object.class);
                    declaredMethod.setAccessible(true);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Class cls2 = (Class) it.next();
                        Boolean bool = Boolean.FALSE;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{bool, bool, cls2, null});
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.eve6", "preebus1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e, "preload eventbus failed");
            }
        } finally {
            C0OWV.LIZ = Boolean.TRUE;
        }
    }
}
