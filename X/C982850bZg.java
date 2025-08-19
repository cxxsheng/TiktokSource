package X;

import Y.ASListenerS14S0100000_23;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task.NearbyC2DeleteCardInFeedInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task.NearbyC2InsertCardInFeedInfo;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0bZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982850bZg extends AbstractC982700bZR {
    public final Type j;
    public final C978050bRw k;

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        MutableLiveData mutableLiveData;
        LiveData<Aweme> transportAwemeLD;
        MutableLiveData<NearbyC2InsertCardInFeedInfo> mutableLiveData2;
        MutableLiveData<NearbyC2DeleteCardInFeedInfo> mutableLiveData3;
        MutableLiveData<C982910bZm> mutableLiveData4;
        MutableLiveData<C982910bZm> mutableLiveData5;
        EventBusWrapper.register(this);
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel = this.a.LJIJI;
        if (nearbyC2BridgeViewModel != null && (mutableLiveData5 = nearbyC2BridgeViewModel.h) != null) {
            mutableLiveData5.observe(this.d, new C507670Joo(new ALambdaS907S0100000_23(this, 235)));
        }
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel2 = this.a.LJIJI;
        if (nearbyC2BridgeViewModel2 != null && (mutableLiveData4 = nearbyC2BridgeViewModel2.f) != null) {
            mutableLiveData4.observe(this.d, new C507670Joo(new ALambdaS907S0100000_23(this, 236)));
        }
        C978050bRw c978050bRw = this.k;
        if (c978050bRw != null && (mutableLiveData3 = c978050bRw.b) != null) {
            mutableLiveData3.observe(this.d, new C507670Joo(new ALambdaS907S0100000_23(this, 237)));
        }
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null) {
            c2Feed.LIZIZ(new ASListenerS14S0100000_23(this, 16));
        }
        C978050bRw c978050bRw2 = this.k;
        if (c978050bRw2 != null && (mutableLiveData2 = c978050bRw2.a) != null) {
            mutableLiveData2.observe(this.d, new C507670Joo(new ALambdaS907S0100000_23(this, 238)));
        }
        NearbyContainerViewModel nearbyContainerViewModel = this.a.LJII;
        if (nearbyContainerViewModel != null && (transportAwemeLD = nearbyContainerViewModel.getTransportAwemeLD()) != null) {
            transportAwemeLD.observe(this.d, new C507670Joo(new ALambdaS907S0100000_23(this, 239)));
        }
        C980760bWJ c980760bWJ = this.a.LJIIIIZZ;
        if (c980760bWJ != null && (mutableLiveData = c980760bWJ.i) != null) {
            mutableLiveData.observe(this.d, new C507670Joo(new ALambdaS907S0100000_23(this, ReportExperiment.MASK_REPORT)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRemoveCard(C982230bYg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC982860bZh interfaceC982860bZhS0 = this.b.s0();
        if (interfaceC982860bZhS0 != null) {
            interfaceC982860bZhS0.LJIIIZ(false);
        }
        InterfaceC982860bZh interfaceC982860bZhS02 = this.b.s0();
        if (interfaceC982860bZhS02 != null) {
            interfaceC982860bZhS02.LJJLIIIIJ(event.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C982850bZg(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new TypeToken<List<? extends String>>() { // from class: X.01mZ
        }.getType();
        this.k = C981900bY9.LIZ(this.f.getFragment(), this.f.getPageType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInsertCard(C982870bZi event) {
        T t2;
        Intrinsics.checkNotNullParameter(event, "event");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        InterfaceC982860bZh interfaceC982860bZhS0 = this.b.s0();
        T t3 = 0;
        if (interfaceC982860bZhS0 != null) {
            interfaceC982860bZhS0.LJJLI(event.LIZ, event.LIZLLL, event.LJ);
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        callResult.value = t2;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            InterfaceC982860bZh interfaceC982860bZhS02 = this.b.s0();
            if (interfaceC982860bZhS02 != null) {
                interfaceC982860bZhS02.LJIILIIL(event.LIZ, event.LIZIZ, event.LIZJ);
                t3 = Unit.INSTANCE;
            }
            callResult2.value = t3;
        }
        callScope.getCallResult();
    }
}
