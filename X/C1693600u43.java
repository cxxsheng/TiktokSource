package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.pay.PayViewModel;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u43, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693600u43 extends PayViewModel implements InterfaceC1693990u4g {
    public final List<String> k = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_fresh", "homepage_familiar"});
    public final Map<String, JsEventSubscriber> l = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.pay.PayViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        cl1();
    }

    public final void cl1() {
        for (Map.Entry entry : ((LinkedHashMap) this.l).entrySet()) {
            EventCenter.unregisterJsEventSubscriber((String) entry.getKey(), (JsEventSubscriber) entry.getValue());
        }
        ((LinkedHashMap) this.l).clear();
    }

    @Override // X.InterfaceC1693990u4g
    public final void Vv0(C1693640u47 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        bl1(result);
    }

    @Override // X.InterfaceC1693990u4g
    public final void Ws0(C1693640u47 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        bl1(result);
    }

    public final void bl1(C1693640u47 c1693640u47) {
        Integer numValueOf;
        int i;
        String str = c1693640u47.LJ;
        FragmentActivity fragmentActivityYk1 = Yk1();
        if (fragmentActivityYk1 != null) {
            numValueOf = Integer.valueOf(fragmentActivityYk1.hashCode());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(numValueOf)) && (c1693640u47 instanceof C1693890u4W)) {
            C1693890u4W c1693890u4W = (C1693890u4W) c1693640u47;
            if (Intrinsics.areEqual(c1693890u4W.LJIIZILJ, C1695730u7U.LJIIZILJ(null))) {
                FragmentActivity fragmentActivityYk12 = Yk1();
                if (fragmentActivityYk12 != null) {
                    DialogShowingManager.Companion.getInstance(fragmentActivityYk12).setPaymentPayDialogShowing(false);
                }
                cl1();
                int i2 = c1693640u47.LIZ;
                PayStatus payStatus = PayStatus.SUCCESS;
                if (i2 == payStatus.getType()) {
                    C1694080u4p c1694080u4p = C1694080u4p.LIZIZ;
                    c1694080u4p.LJFF(c1693640u47.LIZLLL, c1693640u47.LIZIZ, c1693890u4W.LJIIZILJ, c1693640u47.LJFF);
                    c1694080u4p.LJFF(OrderType.ALL_CONTENT.getType(), null, null, null);
                    EventCenter.enqueueEvent(new Event("lvideo.did.pay.event", System.currentTimeMillis(), c1693890u4W.LJIJ));
                    i = 3;
                } else if (i2 == PayStatus.FAILURE.getType()) {
                    i = 2;
                } else {
                    i = 1;
                }
                NextLiveData<Pair<Boolean, Integer>> nextLiveData = this.d;
                Boolean bool = Boolean.FALSE;
                nextLiveData.setValue(new Pair<>(bool, Integer.valueOf(i)));
                this.c.setValue(bool);
                C09EK c09ek = new C09EK(i);
                c09ek.LIZIZ = null;
                EventBusWrapper.post(c09ek);
                if (c1693640u47.LIZ != payStatus.getType()) {
                    C1694070u4o.LIZIZ(c1693640u47, null, null);
                }
            }
        }
    }
}
