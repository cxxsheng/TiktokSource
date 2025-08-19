package X;

import Y.AObserverS244S0100000_14;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0NLG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NLG extends QFragmentPresenter implements InterfaceC594720NEd {
    public C594740NEf a;
    public String b;
    public IMarketingServiceV2 c;
    public FrameLayout d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final C0NLJ h;
    public final C0NLK i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventCenter.unregisterJsEventSubscriber("ecom.mall.coin_pendant_continue_task_completed", this.h);
        EventCenter.unregisterJsEventSubscriber("ecom.mall.coin_pendant_dismissed", this.i);
    }

    public final void LLJJL() {
        LinkedHashMap linkedHashMap;
        if (this.g) {
            return;
        }
        this.g = true;
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            IMarketingServiceV2 iMarketingServiceV2 = this.c;
            String strLJ = null;
            if (iMarketingServiceV2 != null) {
                ServiceBuilder serviceBuilder = new ServiceBuilder(null, getFragment(), 1);
                serviceBuilder.LJIIJJI = "homepage_mall_coin_feed";
                serviceBuilder.LJIIL.put("page_name", "homepage_mall_coin_feed");
                C594740NEf c594740NEf = this.a;
                if (c594740NEf != null) {
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(c594740NEf.a);
                    linkedHashMap.put("page_name", "homepage_mall_coin_feed");
                } else {
                    linkedHashMap = new LinkedHashMap();
                }
                serviceBuilder.LJIIL = linkedHashMap;
                serviceBuilder.setPageContainer(frameLayout);
                strLJ = iMarketingServiceV2.LJ(serviceBuilder, null);
            }
            this.b = strLJ;
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0NLI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C0NLG c0nlg = this.a;
                    IMarketingServiceV2 iMarketingServiceV22 = c0nlg.c;
                    if (iMarketingServiceV22 != null) {
                        String str = c0nlg.b;
                        if (str == null) {
                            str = "";
                        }
                        iMarketingServiceV22.LJFF(str, c0nlg.d, new InterfaceC2339261Gan() { // from class: X.0NLH
                            @Override // X.InterfaceC2339261Gan
                            public final void LIZ(String message) {
                                Intrinsics.checkNotNullParameter(message, "message");
                                c0nlg.g = false;
                            }

                            @Override // X.InterfaceC2339261Gan
                            public final void LIZIZ(String rit, String component) {
                                C0NLG c0nlg2;
                                IMarketingServiceV2 iMarketingServiceV23;
                                Intrinsics.checkNotNullParameter(rit, "rit");
                                Intrinsics.checkNotNullParameter(component, "component");
                                c0nlg.g = false;
                                if (Intrinsics.areEqual(component, "coin_incentive_widget")) {
                                    c0nlg.e = true;
                                    EzMallMultiTab.INSTANCE.getClass();
                                    InterfaceC594700NEb interfaceC594700NEbLIZIZ = EzMallMultiTab.LIZIZ();
                                    if (interfaceC594700NEbLIZIZ != null && interfaceC594700NEbLIZIZ.PA() && (iMarketingServiceV23 = (c0nlg2 = c0nlg).c) != null) {
                                        Context context = c0nlg2.getFragment().getContext();
                                        String str2 = c0nlg.b;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        iMarketingServiceV23.LIZLLL(context, "ecom.marketing.event.scrollStart", null, null, null, str2);
                                    }
                                }
                            }
                        }, null, null, null);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0NLJ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0NLK] */
    public C0NLG(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = new JsEventSubscriber() { // from class: X.0NLJ
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("page_name");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "homepage_mall_coin_feed")) {
                    this.a.f = true;
                }
            }
        };
        this.i = new JsEventSubscriber() { // from class: X.0NLK
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("page_name");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "homepage_mall_coin_feed")) {
                    this.a.e = false;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        QLiveData<Boolean> qLiveData;
        this.c = MarketingServiceImplV2.LJIIIZ();
        this.a = (C594740NEf) getQContext().vmOfFragment(C594740NEf.class);
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(InterfaceC594720NEd.class, this);
        this.d = (FrameLayout) getQuery().find(R.id.rnv).viewNullable();
        EventCenter.registerJsEventSubscriber("ecom.mall.coin_pendant_continue_task_completed", this.h);
        EventCenter.registerJsEventSubscriber("ecom.mall.coin_pendant_dismissed", this.i);
        LLJJL();
        C594740NEf c594740NEf = this.a;
        if (c594740NEf != null && (qLiveData = c594740NEf.d) != null) {
            qLiveData.observe(getFragment(), new AObserverS244S0100000_14(this, 0));
        }
    }

    @Override // X.InterfaceC594720NEd
    public final void pd(Object obj, String eventName) {
        IMarketingServiceV2 iMarketingServiceV2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String str = this.b;
        if (str != null && (iMarketingServiceV2 = this.c) != null) {
            iMarketingServiceV2.LIZLLL(null, eventName, obj, null, null, str);
        }
    }
}
