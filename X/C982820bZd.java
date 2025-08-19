package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task.NearbyC2DeleteCardInFeedInfo;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0bZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982820bZd extends AbstractC982660bZN {
    public final Type h;
    public final C978050bRw i;

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void onDestroy() {
        C1009660cGv.LIZJ(this);
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        MutableLiveData<C982910bZm> mutableLiveData;
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData<C982910bZm> mutableLiveData4;
        MutableLiveData<NearbyC2DeleteCardInFeedInfo> mutableLiveData5;
        MutableLiveData<C982910bZm> mutableLiveData6;
        C1009660cGv.LIZIZ(this);
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel = this.a.LJIILIIL;
        if (nearbyC2BridgeViewModel != null && (mutableLiveData6 = nearbyC2BridgeViewModel.f) != null) {
            mutableLiveData6.observe(this.c, new C507090Jns(new ALambdaS907S0100000_23(this, 71)));
        }
        C978050bRw c978050bRw = this.i;
        if (c978050bRw != null && (mutableLiveData5 = c978050bRw.b) != null) {
            mutableLiveData5.observe(this.c, new C507090Jns(new ALambdaS907S0100000_23(this, 72)));
        }
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel2 = this.a.LJIILIIL;
        if (nearbyC2BridgeViewModel2 != null && (mutableLiveData4 = nearbyC2BridgeViewModel2.e) != null) {
            mutableLiveData4.observe(this.c, new C507090Jns(new ALambdaS907S0100000_23(this, 70)));
        }
        C983130ba8 c983130ba8 = this.a.LJII;
        if (c983130ba8 != null && (mutableLiveData3 = c983130ba8.h) != null) {
            mutableLiveData3.observe(this.c, new C507090Jns(new ALambdaS907S0100000_23(this, 73)));
        }
        C983130ba8 c983130ba82 = (C983130ba8) this.d.LIZJ(C983130ba8.class);
        if (c983130ba82 != null && (mutableLiveData2 = c983130ba82.f) != null) {
            mutableLiveData2.observe(this.c, new C507090Jns(new ALambdaS907S0100000_23(this, 74)));
        }
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel3 = this.a.LJIILIIL;
        if (nearbyC2BridgeViewModel3 != null && (mutableLiveData = nearbyC2BridgeViewModel3.g) != null) {
            mutableLiveData.observe(this.c, new C507090Jns(new ALambdaS907S0100000_23(this, 75)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfigChanged(C1000820c2f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null) {
            interfaceC982810bZc.LJIILL(event);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C982820bZd(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.h = new TypeToken<List<? extends String>>() { // from class: X.01m6
        }.getType();
        this.i = C981900bY9.LIZ(this.d.getFragment(), this.d.getPageType());
    }
}
