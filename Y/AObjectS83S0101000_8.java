package Y;

import X.C0F91;
import X.C384570Evk;
import X.C389380F8j;
import com.bytedance.kmp.play_feedback.model.IssueGroup;
import com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePop;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AObjectS83S0101000_8 implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS83S0101000_8 aObjectS83S0101000_8) {
        ((Function1) aObjectS83S0101000_8.l0).invoke(Integer.valueOf(aObjectS83S0101000_8.i1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS83S0101000_8 aObjectS83S0101000_8) {
        List list = (List) aObjectS83S0101000_8.l0;
        int i = aObjectS83S0101000_8.i1;
        IPlayerFeedbackKmpService iPlayerFeedbackKmpService = C384570Evk.LIZ;
        if (iPlayerFeedbackKmpService != null) {
            iPlayerFeedbackKmpService.closeDialog();
        }
        if (Intrinsics.areEqual(((IssueGroup) list.get(i)).LIZ, "播放过程中闪退")) {
            if (iPlayerFeedbackKmpService != null) {
                iPlayerFeedbackKmpService.LJIL();
            }
        } else if (iPlayerFeedbackKmpService != null) {
            iPlayerFeedbackKmpService.LJIJJLI((IssueGroup) list.get(i));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS83S0101000_8 aObjectS83S0101000_8) {
        ArrayList<SubscribeChannel> arrayList;
        SubscribeStatus subscribeStatus;
        SubscribePop subscribePop;
        ServiceAccount serviceAccount;
        ArrayList<Subcategory> arrayList2;
        Subcategory subcategory;
        SubscribeChannel subscribeChannel;
        C0F91 c0f91 = (C0F91) aObjectS83S0101000_8.l0;
        int i = aObjectS83S0101000_8.i1;
        Subcategory value = c0f91.f.getValue();
        if (value != null && (arrayList = value.LJFF) != null) {
            SubscribeChannel subscribeChannel2 = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(subscribeChannel2, "get(...)");
            SubscribeChannel subscribeChannel3 = subscribeChannel2;
            if (C389380F8j.LJI(subscribeChannel3)) {
                subscribeStatus = SubscribeStatus.UN_SUB;
            } else {
                subscribeStatus = SubscribeStatus.SUB;
            }
            subscribeChannel3.LIZLLL = subscribeStatus.getValue();
            Subcategory value2 = c0f91.f.getValue();
            if (value2 != null && value2.LJ && i == 1 && C389380F8j.LJII(Integer.valueOf(subscribeStatus.getValue())) && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0)) != null) {
                subscribeChannel.LIZLLL = subscribeStatus.getValue();
            }
            c0f91.el1();
            if (c0f91.c && (subscribePop = c0f91.b.LIZ) != null && (serviceAccount = subscribePop.LIZ) != null && (arrayList2 = serviceAccount.LIZLLL) != null && (subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2)) != null) {
                c0f91.d.setValue(Boolean.valueOf(C389380F8j.LJFF(subcategory)));
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS83S0101000_8(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
