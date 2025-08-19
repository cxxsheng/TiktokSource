package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.bottomnav.CartAnimationManager;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325920CjL implements InterfaceC336240Czz, ByteXGenericLifecycleObserver {
    public final AnchorV4VM a;
    public final C325890CjI b;
    public final SlcContext c;
    public final Map<String, Object> d;
    public final CartAnimationManager e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPagePause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onPageResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onPageDestroy();
        }
    }

    @Override // X.InterfaceC336240Czz
    public final SlcContext LIZLLL() {
        return this.c;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPagePause() {
        this.e.LIZJ = true;
        LJIIIIZZ(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onPageResume() {
        this.e.LIZJ = false;
        LJIIIIZZ(true);
    }

    @Override // X.InterfaceC336240Czz
    public final void LJFF() {
        this.d.put("cart_animating", Boolean.TRUE);
        C325890CjI c325890CjI = this.b;
        if (c325890CjI != null) {
            c325890CjI.LIZIZ("std_deal_button", this.d);
        }
        this.d.put("cart_animating", Boolean.FALSE);
    }

    public final void LJII() {
        Lifecycle lifecycle;
        CartAnimationManager cartAnimationManager = this.e;
        cartAnimationManager.getClass();
        EventBusWrapper.unregister(cartAnimationManager);
        AnchorV4VM anchorV4VM = this.a;
        anchorV4VM.T1 = null;
        LifecycleOwner lifecycleOwner = anchorV4VM.C2;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onPageDestroy() {
        CartAnimationManager cartAnimationManager = this.e;
        cartAnimationManager.getClass();
        EventBusWrapper.unregister(cartAnimationManager);
        C325890CjI c325890CjI = this.b;
        if (c325890CjI != null) {
            Iterator it = ((LinkedHashMap) c325890CjI.c).entrySet().iterator();
            while (it.hasNext()) {
                ((IECLiveHybridComponent) ((C325930CjM) ((Map.Entry) it.next()).getValue()).LIZ).release();
            }
        }
    }

    @Override // X.InterfaceC336240Czz
    public final View LIZIZ() {
        C325930CjM c325930CjM;
        IECLiveHybridComponent iECLiveHybridComponent;
        C325890CjI c325890CjI = this.b;
        if (c325890CjI == null || (c325930CjM = (C325930CjM) ((LinkedHashMap) c325890CjI.c).get("std_deal_button")) == null || (iECLiveHybridComponent = (IECLiveHybridComponent) c325930CjM.LIZ) == null) {
            return null;
        }
        View hybridView = iECLiveHybridComponent.getHybridView();
        if (hybridView == null) {
            return iECLiveHybridComponent.getImplView();
        }
        return hybridView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC336240Czz
    public final View LIZ() {
        C325930CjM c325930CjM;
        SlcTemplateViewHelper slcTemplateViewHelper;
        SlcContext slcContext;
        View viewFindViewBySliceKey;
        C325890CjI c325890CjI = this.b;
        if (c325890CjI != null && (c325930CjM = (C325930CjM) ((LinkedHashMap) c325890CjI.b).get("std_deal_button")) != null && (slcTemplateViewHelper = (SlcTemplateViewHelper) c325930CjM.LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("std_deal_button");
            sb.append('_');
            sb.append("cart");
            String strRelease = StringBuilderCache.release(sb);
            View view = (View) ((LinkedHashMap) c325890CjI.e).get(strRelease);
            if (view == null) {
                View view2 = slcTemplateViewHelper.LIZLLL;
                if (view2 != null && (slcContext = slcTemplateViewHelper.LIZIZ) != null && (viewFindViewBySliceKey = slcContext.findViewBySliceKey(view2, "cart")) != null) {
                    c325890CjI.e.put(strRelease, viewFindViewBySliceKey);
                    return viewFindViewBySliceKey;
                }
            } else {
                return view;
            }
        }
        return null;
    }

    @Override // X.InterfaceC336240Czz
    public final void LJ(int i) {
        this.d.put("cart_num", Integer.valueOf(i));
        C325890CjI c325890CjI = this.b;
        if (c325890CjI != null) {
            c325890CjI.LIZIZ("std_deal_button", this.d);
        }
    }

    public final void LJI(BottomNavVO bottomNavVO) {
        this.d.put("cart_num", null);
        C325890CjI c325890CjI = this.b;
        if (c325890CjI != null) {
            c325890CjI.LIZ(this.a, bottomNavVO, this.d);
        }
    }

    public final void LJIIIZ(Boolean bool) {
        if (bool != null) {
            this.d.put("instant_cart_visible", Boolean.valueOf(!bool.booleanValue()));
            C325890CjI c325890CjI = this.b;
            if (c325890CjI != null) {
                c325890CjI.LIZIZ(null, this.d);
            }
        }
    }

    public final void LJIIIIZZ(boolean z) {
        if (!ECSettingKeys.getENABLE_SEND_VISIBILITY_TO_BOTTOM_LYNX()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("visible", z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot28.AnchorV4BottomNavComponent", "senvis1e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LIZJ("pageVisibilityChange", jSONObject);
        if (!z && ECSettingKeys.getENABLE_SEND_VISIBILITY_TO_ALL_BOTTOM_LYNX()) {
            try {
                ECLiveHybridUtil.enqueueEvent("androidInstantProductDetailHide", new JSONObject());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot28.AnchorV4BottomNavComponent", "senvis1e", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    @Override // X.InterfaceC336240Czz
    public final Boolean LIZJ(String eventName, JSONObject jSONObject) {
        boolean z;
        IECLiveHybridComponent iECLiveHybridComponent;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C325890CjI c325890CjI = this.b;
        if (c325890CjI != null) {
            C325930CjM c325930CjM = (C325930CjM) ((LinkedHashMap) c325890CjI.c).get("std_deal_button");
            if (c325930CjM != null && (iECLiveHybridComponent = (IECLiveHybridComponent) c325930CjM.LIZ) != null) {
                iECLiveHybridComponent.sendJsEvent(eventName, jSONObject);
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    public C325920CjL(AnchorV4VM anchorV4VM, C325890CjI c325890CjI, SlcContext slcContext) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
        this.b = c325890CjI;
        this.c = slcContext;
        Boolean bool = Boolean.FALSE;
        this.d = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cart_animating", bool), TuplesKt.to("instant_cart_visible", bool), TuplesKt.to("is_android", Boolean.TRUE));
        this.e = new CartAnimationManager(this, anchorV4VM);
        anchorV4VM.T1 = this;
        if (c325890CjI != null) {
            c325890CjI.setSlcContext(slcContext);
        }
        LifecycleOwner lifecycleOwner = anchorV4VM.C2;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
