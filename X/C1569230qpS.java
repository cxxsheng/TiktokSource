package X;

import Y.AObserverS261S0100000_31;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdDataSyncExtKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569230qpS extends BaseAdFeedComponent {
    public boolean A;
    public final RunnableC1569220qpR B;
    public final AObserverS261S0100000_31 C;
    public final C1569240qpT D;
    public final C1569210qpQ E;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_ROUTER_MONITOR;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.A = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJIJLIJ();
        EventCenter.registerJsEventSubscriber("ecom.sku.show", this.D);
        C1565020qif.LIZJ(this.E);
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.k) != null) {
            c1673830tYA.observe(fragment, this.C, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJJJL();
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.k) != null) {
            c1673830tYA.removeObserver(this.C);
        }
        EventCenter.unregisterJsEventSubscriber("ecom.sku.show", this.D);
        C1569210qpQ routerListener = this.E;
        Intrinsics.checkNotNullParameter(routerListener, "routerListener");
        ArrayList arrayList = (ArrayList) C1565020qif.LIZIZ;
        if (arrayList.contains(routerListener)) {
            arrayList.remove(routerListener);
        }
        this.A = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qpR] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0qpT] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0qpQ] */
    public C1569230qpS(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new Runnable() { // from class: X.0qpR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.A = false;
            }
        };
        this.C = new AObserverS261S0100000_31(this, 22);
        this.D = new JsEventSubscriber() { // from class: X.0qpT
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("sku_session_id");
                } else {
                    string = null;
                }
                C1565020qif.LIZIZ(string, RouterType.PRODUCT_SKU, new HashMap());
            }
        };
        this.E = new InterfaceC1565080qil() { // from class: X.0qpQ
            @Override // X.InterfaceC1565080qil
            public final void LIZIZ(C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC1565080qil
            public final void LIZLLL(C1554520qRj params, String handler) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(handler, "handler");
            }

            @Override // X.InterfaceC1565080qil
            public final void LIZ(C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.A = false;
            }

            @Override // X.InterfaceC1565080qil
            public final void LIZJ(C1554520qRj params) {
                boolean z;
                String strLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ;
                Aweme aweme;
                AwemeRawAd awemeRawAdLIZIZ2;
                Long creativeId;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZ.LJIJJ;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    try {
                        String strLJJLIIIJJIZ = this.LIZ.LJJLIIIJJIZ(params.LIZJ.LIZ);
                        if (strLJJLIIIJJIZ == null || strLJJLIIIJJIZ.length() == 0) {
                            C1569230qpS c1569230qpS = this.LIZ;
                            Aweme aweme2 = params.LIZ.LIZ;
                            if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                                strLIZIZ = AwemeRawAdDataSyncExtKt.LIZIZ(awemeRawAdLIZIZ);
                            } else {
                                strLIZIZ = null;
                            }
                            strLJJLIIIJJIZ = c1569230qpS.LJJLIIIJJIZ(strLIZIZ);
                        }
                        params.LIZ.LJIJJ = strLJJLIIIJJIZ;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.com3.AdRouterTaskMonitorComponent$routerTaskListener$1", "onPrepare", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                C1558850qYi c1558850qYi = params.LIZ;
                if (c1558850qYi.LIZIZ <= 0 && (aweme = c1558850qYi.LIZ) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
                    long jLongValue = creativeId.longValue();
                    if (jLongValue > 0) {
                        params.LIZ.LIZIZ = jLongValue;
                    }
                }
                C1569230qpS c1569230qpS2 = this.LIZ;
                c1569230qpS2.A = true;
                c1569230qpS2.a.LJIIIIZZ(0, null).postDelayed(c1569230qpS2.B, 5000L);
            }
        };
    }

    public final String LJJLIIIJJIZ(String str) {
        String queryParameter;
        if (str != null) {
            Uri uri = Uri.parse(str);
            String queryParameter2 = uri.getQueryParameter("sku_session_id");
            if ((queryParameter2 == null || queryParameter2.length() == 0) && (queryParameter = uri.getQueryParameter("client_params")) != null) {
                return new JSONObject(queryParameter).optString("sku_session_id");
            }
            return queryParameter2;
        }
        return "";
    }
}
