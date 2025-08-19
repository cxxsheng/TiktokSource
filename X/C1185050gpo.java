package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.AddressResultItem;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185050gpo {
    public static boolean LJIIJ;
    public final Fragment LIZ;
    public final FrameLayout LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public IECLiveHybridComponent LJ;
    public BulletContainerView LJFF;
    public final C1185080gpr LJI;
    public final C1185070gpq LJII;
    public final C1185060gpp LJIIIIZZ;
    public final C0OIL LJIIIZ;

    public final void LIZ() {
        this.LIZJ = null;
        if (this.LIZIZ.getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
            IECLiveHybridComponent iECLiveHybridComponent = this.LJ;
            if (iECLiveHybridComponent != null) {
                iECLiveHybridComponent.release();
            }
            BulletContainerView bulletContainerView = this.LJFF;
            if (bulletContainerView != null) {
                bulletContainerView.release();
            }
            LJIIJ = false;
            CopyOnWriteArrayList<InterfaceC1182780gm9> copyOnWriteArrayList = C1182770gm8.LIZ;
            C1185070gpq listener = this.LJII;
            Intrinsics.checkNotNullParameter(listener, "listener");
            C1182770gm8.LIZ.remove(listener);
            EventCenter.unregisterJsEventSubscriber("live_search.event_srp", this.LJIIIZ);
            EventCenter.unregisterJsEventSubscriber("ecom_search.close_page", this.LJIIIIZZ);
        }
    }

    public final void LIZJ() throws JSONException {
        AddressResultItem addressResultItem;
        String strOptString;
        AddressResult address$default;
        List<AddressResultItem> addressList;
        Object next;
        String str = this.LIZJ;
        if (str == null || str.length() == 0 || !this.LIZ.isAdded()) {
            return;
        }
        IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = null;
        if (this.LIZLLL == 1) {
            FragmentActivity activity = this.LIZ.getActivity();
            if (activity != null) {
                this.LIZIZ.setVisibility(0);
                CopyOnWriteArrayList<InterfaceC1182780gm9> copyOnWriteArrayList = C1182770gm8.LIZ;
                C1185070gpq listener = this.LJII;
                Intrinsics.checkNotNullParameter(listener, "listener");
                C1182770gm8.LIZ.add(listener);
                EventCenter.registerJsEventSubscriber("live_search.event_srp", this.LJIIIZ);
                IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
                if (iAddressService != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, this.LIZ, null, 0, 6, null)) != null && (addressList = address$default.getAddressList()) != null) {
                    Iterator<T> it = addressList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((AddressResultItem) next).getBizCode(), "xiaodian.supermarket_pop")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    addressResultItem = (AddressResultItem) next;
                } else {
                    addressResultItem = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (addressResultItem != null) {
                    JSONObject address = addressResultItem.getAddress();
                    if (address != null && (strOptString = address.optString("id")) != null) {
                        linkedHashMap.put("receive_address_id", strOptString);
                    }
                    JSONObject address2 = addressResultItem.getAddress();
                    if (address2 != null) {
                        Integer numValueOf = Integer.valueOf(address2.optInt("address_type", -1));
                        if (numValueOf.intValue() > 0) {
                            linkedHashMap.put("address_type", Integer.valueOf(numValueOf.intValue()));
                        }
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("load_start", jCurrentTimeMillis);
                linkedHashMap.put("dynamic_region_perf_params", jSONObject);
                linkedHashMap.put("cart_height_percent", 100);
                IECBulletService iECBulletService = (IECBulletService) ECSdk.INSTANCE.getService(IECBulletService.class);
                if (iECBulletService != null) {
                    String str2 = this.LIZJ;
                    Intrinsics.checkNotNull(str2);
                    iECLiveHybridComponentCreateLiveHybridComponent = iECBulletService.createLiveHybridComponent(activity, str2, linkedHashMap, this.LIZIZ, null, true);
                }
                this.LJ = iECLiveHybridComponentCreateLiveHybridComponent;
                if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                    LJIIJ = true;
                    return;
                }
                return;
            }
            return;
        }
        FragmentActivity activity2 = this.LIZ.getActivity();
        if (activity2 == null) {
            return;
        }
        this.LIZIZ.setVisibility(0);
        EventCenter.registerJsEventSubscriber("ecom_search.close_page", this.LJIIIIZZ);
        BulletContainerView bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.gzg);
        this.LJFF = bulletContainerView;
        if (bulletContainerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZIZ, bulletContainerView);
            BulletContainerView bulletContainerView2 = this.LJFF;
            if (bulletContainerView2 != null) {
                bulletContainerView2.release();
            }
        }
        BulletContainerView bulletContainerView3 = new BulletContainerView(activity2, null, 0);
        this.LJFF = bulletContainerView3;
        bulletContainerView3.setId(R.id.gzg);
        SceneContextHookUtil.setViewInvokePoint(bulletContainerView3, "com.ss.android.ugc.aweme.search.common.layers.floating.SearchFloatBottomCart.loadBottomBag()");
        this.LIZIZ.addView(this.LJFF, new FrameLayout.LayoutParams(-1, -2));
        BulletContainerView bulletContainerView4 = this.LJFF;
        if (bulletContainerView4 != null) {
            C1541590q6s c1541590q6s = new C1541590q6s(activity2);
            c1541590q6s.LJFF(activity2);
            bulletContainerView4.setActivityWrapper(c1541590q6s);
        }
        Uri uri = Uri.parse(this.LIZJ);
        BulletContainerView bulletContainerView5 = this.LJFF;
        if (bulletContainerView5 == null) {
            return;
        }
        Intrinsics.checkNotNull(uri);
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.0Efp
            @Override // X.InterfaceC373400Edj
            public final Map<String, Object> OD() {
                return new LinkedHashMap();
            }
        });
        contextProviderFactory.registerHolder(InterfaceC893040Ytv.class, new InterfaceC893040Ytv() { // from class: X.0cSx
            @Override // X.InterfaceC893040Ytv
            public final void LJIL(Class<?> bridge, JSONObject param) {
                Intrinsics.checkNotNullParameter(bridge, "bridge");
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // X.InterfaceC893040Ytv
            public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject2) {
                C892770YtU.LIZ(cls, jSONObject2);
                return null;
            }
        });
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.fromString(""));
        bulletContainerView5.loadUri(uri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0gps
        });
    }

    public final void LIZIZ(boolean z) {
        IECLiveHybridComponent iECLiveHybridComponent = this.LJ;
        if (iECLiveHybridComponent != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            jSONObject.put("source", "page");
            iECLiveHybridComponent.sendJsEvent("pageVisibilityChange", jSONObject);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0gpq] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0gpp] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0OIL] */
    public C1185050gpo(FrameLayout containerView, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = fragment;
        this.LIZIZ = containerView;
        this.LIZLLL = 1;
        this.LJI = new C1185080gpr(new ALambdaS882S0100000_51(this, 320), new ALambdaS882S0100000_51(this, 321));
        this.LJII = new InterfaceC1182780gm9() { // from class: X.0gpq
            @Override // X.InterfaceC1182780gm9
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                C1185080gpr c1185080gpr = this.a.LJI;
                if (i != 0) {
                    if (i == 1) {
                        c1185080gpr.LIZLLL = true;
                    }
                } else {
                    if (c1185080gpr.LIZJ != 0 && c1185080gpr.LJ != 1) {
                        c1185080gpr.LIZIZ.invoke();
                        c1185080gpr.LJ = 1;
                    }
                    c1185080gpr.LIZLLL = false;
                }
                c1185080gpr.LIZJ = i;
            }

            @Override // X.InterfaceC1182780gm9
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                C1185080gpr c1185080gpr = this.a.LJI;
                if (c1185080gpr.LIZLLL && i2 != 0) {
                    c1185080gpr.LIZ.invoke();
                    c1185080gpr.LJ = 0;
                    c1185080gpr.LIZLLL = false;
                }
            }
        };
        this.LJIIIIZZ = new JsEventSubscriber() { // from class: X.0gpp
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Activity activityLIZ = C0WV8.LIZ(this.a.LIZIZ.getContext());
                if (activityLIZ == null || !Intrinsics.areEqual(jsEvent.getEventName(), "ecom_search.close_page")) {
                    return;
                }
                activityLIZ.finish();
            }
        };
        this.LJIIIZ = new JsEventSubscriber() { // from class: X.0OIL
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Pair<Integer, Integer> pairLJJJJI;
                IECCommonService iECCommonService;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Context context = this.a.LIZIZ.getContext();
                if (context == null || !Intrinsics.areEqual(jsEvent.getEventName(), "live_search.event_srp")) {
                    return;
                }
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    XCollectionsKt.optStringOrNull(params, "event_type", "");
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    float fApplyDimension = TypedValue.applyDimension(1, (float) XCollectionsKt.optDouble(params2, "x", 0.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 != null) {
                        float fApplyDimension2 = TypedValue.applyDimension(1, (float) XCollectionsKt.optDouble(params3, "y", 0.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        if (fApplyDimension > 1.0f && fApplyDimension2 > 1.0f) {
                            EcommerceService.LIZ.getClass();
                            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                            if (ecommerceServiceLIZIZ != null && (pairLJJJJI = ecommerceServiceLIZIZ.LJJJJI()) != null && (iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class)) != null) {
                                IECCommonService.DefaultImpls.addCartMotion$default(iECCommonService, context, new float[]{fApplyDimension, fApplyDimension2}, new float[]{pairLJJJJI.getFirst().intValue(), pairLJJJJI.getSecond().intValue()}, 0L, null, null, null, null, null, null, null, 1920, null);
                            }
                        }
                    }
                }
            }
        };
    }
}
