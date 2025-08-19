package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340790DHm extends FrameLayout {
    public static final /* synthetic */ int d = 0;
    public String a;
    public C0DE8 b;
    public final C340740DHh c;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.lyn117", "com_bytedance_android_shopping_feed_resourcecard_view_LynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0DHh] */
    public C340790DHm(Context context, final ProductFeedAdapter adapter) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.c = new IECLynxCardLifeCycle.Base() { // from class: X.0DHh
            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onFirstScreen() {
                C340790DHm c340790DHm = this.a;
                ViewGroup.LayoutParams layoutParams = c340790DHm.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c340790DHm, layoutParams);
                }
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadSuccess() {
                ProductFeedViewModel productFeedViewModel;
                AnchorV3Param anchorV3ParamAl1;
                String str;
                ECLogService.INSTANCE.tag("InFlowLynxView").i("onLoadSuccess");
                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                C340790DHm c340790DHm = this.a;
                String str2 = c340790DHm.a;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                C0DE8 c0de8 = c340790DHm.b;
                if (c0de8 != null && (str = c0de8.LJIJJ) != null) {
                    str3 = str;
                }
                feedProductEventTracker.getClass();
                FeedProductEventTracker.LJIIZILJ(str2, "0", str3, "", "", "");
                if (adapter.H) {
                    C0DE8 c0de82 = this.a.b;
                    if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null) {
                        C340790DHm c340790DHm2 = this.a;
                        ProductFeedAdapter productFeedAdapter = adapter;
                        C0E5M c0e5m = C0E5M.LIZ;
                        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                        if (interfaceC338530D8u != null) {
                            interfaceC338530D8u.LIZ("guess_u_like_render_end");
                        }
                        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                        if (interfaceC338530D8u2 != null) {
                            String str4 = c340790DHm2.a;
                            if (str4 == null) {
                                str4 = "lynx_default";
                            }
                            interfaceC338530D8u2.LIZIZ(str4, "guess_u_like_type");
                        }
                        if (!productFeedAdapter.G) {
                            InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                            if (interfaceC338530D8u3 != null) {
                                interfaceC338530D8u3.LIZ("render_end");
                            }
                            InterfaceC338530D8u interfaceC338530D8u4 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                            if (interfaceC338530D8u4 != null) {
                                interfaceC338530D8u4.report();
                            }
                        }
                    }
                    adapter.H = false;
                }
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                String str2;
                String string;
                C0DE8 c0de8;
                ProductFeedViewModel productFeedViewModel;
                AnchorV3Param anchorV3ParamAl1;
                InterfaceC338530D8u interfaceC338530D8u;
                Intrinsics.checkNotNullParameter(type, "type");
                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("InFlowLynxView"), "onLoadFailed", null, 2, null);
                C340790DHm c340790DHm = this.a;
                ViewGroup.LayoutParams layoutParams = c340790DHm.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = 0;
                    layoutParams.height = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c340790DHm, layoutParams);
                }
                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                C340790DHm c340790DHm2 = this.a;
                String str3 = c340790DHm2.a;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                C0DE8 c0de82 = c340790DHm2.b;
                if (c0de82 == null || (str2 = c0de82.LJIJJ) == null) {
                    str2 = "";
                }
                if (num == null || (string = num.toString()) == null) {
                    string = "";
                }
                if (str != null) {
                    str4 = str;
                }
                String string2 = type.toString();
                feedProductEventTracker.getClass();
                FeedProductEventTracker.LJIIZILJ(str3, ProfileManager.VERSION, str2, string, str4, string2);
                if (adapter.H && (c0de8 = this.a.b) != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (interfaceC338530D8u = C0E5M.LIZ.get(anchorV3ParamAl1.getFullPageMonitorName())) != null) {
                    interfaceC338530D8u.LIZIZ(1, "lynx_card_fail");
                }
            }
        };
    }
}
