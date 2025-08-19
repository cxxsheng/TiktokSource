package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.settings.FeedComponentSchedulerExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573550qwQ extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "getVideoProgressTime";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF value;
        String aid;
        AdFeedPlayerVM adFeedPlayerVM;
        C1674810tZk c1674810tZkZk1;
        C1573030qva c1573030qva;
        C1673830tYA<C146D> c1673830tYA2;
        C146D value2;
        Aweme aweme;
        C1573600qwV c1573600qwVLIZ;
        C1673830tYA<InterfaceC21326018Rb> c1673830tYA3;
        InterfaceC21326018Rb value3;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null && (c1673740tY1LIZ = C08OV.LIZ(fragmentLIZLLL, 6)) != null && (c1673830tYA = c1673740tY1LIZ.j) != null && (value = c1673830tYA.getValue()) != null && value.LIZ) {
            if (FeedComponentSchedulerExp.LIZ() && (c1573600qwVLIZ = C1573590qwU.LIZ(fragmentLIZLLL)) != null && (c1673830tYA3 = c1573600qwVLIZ.a) != null && (value3 = c1673830tYA3.getValue()) != null) {
                iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("progress_time", Long.valueOf(value3.getProgress())))));
                return;
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
            if (viewModelProviderLIZ != null && (c1573030qva = (C1573030qva) viewModelProviderLIZ.get(C1573030qva.class)) != null && (c1673830tYA2 = c1573030qva.a) != null && (value2 = c1673830tYA2.getValue()) != null && (aweme = value2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragmentLIZLLL, null, true);
            if (viewModelProviderLIZ2 != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ2.get(AdFeedPlayerVM.class)) != null && (c1674810tZkZk1 = adFeedPlayerVM.Zk1(aid)) != null) {
                iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("progress_time", Long.valueOf(c1674810tZkZk1.LIZJ)))));
                return;
            }
        }
        iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("progress_time", -1))));
    }
}
