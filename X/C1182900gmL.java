package X;

import Y.AObserverS256S0100000_26;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import kotlin.jvm.internal.ALambdaS36S1101000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182900gmL extends C0OBJ implements JsEventSubscriber {
    public C1047503wU a;
    public C1182070gl0 b;
    public DuxPopover c;
    public XReadableMap d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LLJJL() {
        String string;
        Integer numValueOf;
        String string2;
        XReadableMap map;
        XReadableMap xReadableMap = this.d;
        String string3 = null;
        if (xReadableMap != null) {
            string = xReadableMap.getString("id");
        } else {
            string = null;
        }
        XReadableMap xReadableMap2 = this.d;
        if (xReadableMap2 != null) {
            numValueOf = Integer.valueOf(xReadableMap2.getInt("address_type"));
        } else {
            numValueOf = null;
        }
        XReadableMap xReadableMap3 = this.d;
        if (xReadableMap3 != null) {
            string2 = xReadableMap3.getString("detail");
        } else {
            string2 = null;
        }
        XReadableMap xReadableMap4 = this.d;
        if (xReadableMap4 != null && (map = xReadableMap4.getMap("poi_info")) != null) {
            string3 = map.getString("poi_name");
        }
        if (string3 != null && string3.length() != 0) {
            string2 = string3;
        }
        if (string != null && numValueOf != null && string2 != null && string2.length() != 0) {
            if (this.b != null) {
                ECSearchAddressService.INSTANCE.showAddressDialog("a1128.b97426.c0.d0");
            }
            int iIntValue = numValueOf.intValue();
            View viewViewNullable = getQuery().find(R.id.l0z).viewNullable();
            if (viewViewNullable != null) {
                this.c = C2210708ec.LIZ(viewViewNullable, getFragment().getActivity(), string2, new ALambdaS36S1101000_26(this, string, iIntValue, 1));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1182900gmL(Fragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        ECSearchResultFragment eCSearchResultFragment;
        Fragment fragment = getFragment();
        C1182070gl0 c1182070gl0 = null;
        if ((fragment instanceof C1175080gZj) && (eCSearchResultFragment = (ECSearchResultFragment) fragment) != null) {
            C1182040gkx c1182040gkxFV = eCSearchResultFragment.FV();
            Intrinsics.checkNotNull(c1182040gkxFV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.result.instant.ECSearchInstantStoreListViewModel");
            c1182070gl0 = (C1182070gl0) c1182040gkxFV;
        }
        this.b = c1182070gl0;
        View viewViewNullable = getQuery().find(R.id.oyy).viewNullable();
        if (viewViewNullable != null) {
            ViewExtensionsKt.LJIIIIZZ(viewViewNullable);
            C1044620dBJ.LJJJLL(viewViewNullable, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 192, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            viewViewNullable.setBackgroundResource(R.drawable.__res_0x7f081a2a);
        }
        C1182070gl0 c1182070gl02 = this.b;
        if (c1182070gl02 != null && (qLiveData2 = c1182070gl02.D) != null) {
            qLiveData2.observe(C0OBO.LIZJ(getQContext()), new AObserverS256S0100000_26(this, 72));
        }
        C1182070gl0 c1182070gl03 = this.b;
        if (c1182070gl03 != null && (qLiveData = c1182070gl03.C) != null) {
            qLiveData.observe(C0OBO.LIZJ(getQContext()), new AObserverS256S0100000_26(this, 73));
        }
        getFragment().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0gmM
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                C1182900gmL c1182900gmL = this.a;
                c1182900gmL.getClass();
                EventCenter.registerJsEventSubscriber("updateAddress", c1182900gmL);
                EventCenter.registerJsEventSubscriber("ecToastAddress", c1182900gmL);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                DuxPopover duxPopover = this.a.c;
                if (duxPopover != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                }
                C1182900gmL c1182900gmL = this.a;
                c1182900gmL.getClass();
                EventCenter.unregisterJsEventSubscriber("updateAddress", c1182900gmL);
                EventCenter.unregisterJsEventSubscriber("ecToastAddress", c1182900gmL);
            }
        });
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        XReadableMap params;
        String string;
        XReadableArray array;
        QLiveData<Boolean> qLiveData;
        XDynamic xDynamic;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        Integer numValueOf = null;
        xReadableMapAsMap = null;
        XReadableMap xReadableMapAsMap = null;
        if (Intrinsics.areEqual(eventName, "ecToastAddress")) {
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null && Intrinsics.areEqual("a1128.b97426.c0.d0", params2.getString("btm")) && (array = params2.getArray("address_list")) != null && array.size() > 0) {
                XReadableMap xReadableMapAsMap2 = array.get(0).asMap();
                if (xReadableMapAsMap2 != null && (xDynamic = xReadableMapAsMap2.get("address")) != null) {
                    xReadableMapAsMap = xDynamic.asMap();
                }
                this.d = xReadableMapAsMap;
                C1182070gl0 c1182070gl0 = this.b;
                if (c1182070gl0 != null && (qLiveData = c1182070gl0.C) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                    this.e = true;
                    return;
                } else {
                    this.e = false;
                    LLJJL();
                    return;
                }
            }
            return;
        }
        if (!Intrinsics.areEqual(eventName, "updateAddress") || (params = jsEvent.getParams()) == null) {
            return;
        }
        String string2 = params.getString("action");
        XReadableMap map = params.getMap("data");
        if (map != null) {
            string = map.getString("id");
            numValueOf = Integer.valueOf(map.getInt("address_type"));
        } else {
            string = null;
        }
        if (params.getInt("source_type") == 1) {
            return;
        }
        if (!TextUtils.equals(string2, "select") && !TextUtils.equals(string2, "update")) {
            return;
        }
        C1182070gl0 c1182070gl02 = this.b;
        if (c1182070gl02 != null) {
            c1182070gl02.nl1(numValueOf, string, false);
        }
        C1182070gl0 c1182070gl03 = this.b;
        if (c1182070gl03 == null) {
            return;
        }
        c1182070gl03.fl1();
    }
}
