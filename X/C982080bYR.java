package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982080bYR implements JsEventSubscriber, InterfaceC983260baL {
    public static final /* synthetic */ int e = 0;
    public final NearbyPageType a;
    public final NearbyContainerViewModel b;
    public boolean c;
    public final C983270baM d;

    @Override // X.InterfaceC983260baL
    public final void LIZ() {
        LIZIZ("feed");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        LIZIZ("feed");
    }

    public final void LIZIZ(String str) {
        MutableLiveData<String> onC2FullPageClick;
        NearbyContainerViewModel nearbyContainerViewModel = this.b;
        if (nearbyContainerViewModel != null && (onC2FullPageClick = nearbyContainerViewModel.getOnC2FullPageClick()) != null) {
            onC2FullPageClick.setValue(str);
        }
        if (this.c) {
            C979490bUG.LIZ(new C0UPN(str), this.a);
        }
    }

    public C982080bYR(NearbyPageType pageType, NearbyC2BaseFragment lifecycleOwner, NearbyContainerViewModel nearbyContainerViewModel) {
        boolean zBooleanValue;
        MutableLiveData<Boolean> waitToPreconditionSatisfied;
        MutableLiveData<Boolean> waitToPreconditionSatisfied2;
        Boolean value;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = pageType;
        this.b = nearbyContainerViewModel;
        if (nearbyContainerViewModel != null && (waitToPreconditionSatisfied2 = nearbyContainerViewModel.getWaitToPreconditionSatisfied()) != null && (value = waitToPreconditionSatisfied2.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.c = zBooleanValue;
        this.d = new C983270baM(this);
        if (nearbyContainerViewModel != null && (waitToPreconditionSatisfied = nearbyContainerViewModel.getWaitToPreconditionSatisfied()) != null) {
            waitToPreconditionSatisfied.observe(lifecycleOwner, new C507050Jno(new ALambdaS896S0100000_12(this, 83)));
        }
        C995490bu4.LIZJ("life_groupon_tab_banner_card_click", this, pageType);
    }
}
