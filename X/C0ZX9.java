package X;

import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.feedback.api.IFeedbackApi;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;

/* renamed from: X.0ZX9, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZX9 implements C0ZW0 {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    @Override // X.C0ZW0
    public final void release() {
        this.LIZ.clear();
    }

    @Override // X.C0ZW0
    public final void LIZ(FeedbackCard feedbackCard, Room room) {
        long jLongValue;
        int iIntValue;
        LiveMode streamType;
        int iIntValue2;
        int scene;
        Integer index;
        Integer num;
        Long l;
        IFeedbackApi iFeedbackApi = (IFeedbackApi) LiveClient.get().getService(IFeedbackApi.class);
        long id = 0;
        if (feedbackCard != null && (l = feedbackCard.feedbackId) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (room != null) {
            id = room.getId();
        }
        if (feedbackCard != null && (num = feedbackCard.feedbackType) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        String strLIZ = C0C7G.LIZ(streamType);
        if (feedbackCard != null && (index = feedbackCard.getIndex()) != null) {
            iIntValue2 = index.intValue();
        } else {
            iIntValue2 = -1;
            if (feedbackCard == null) {
                scene = -1;
            }
            Observable observableFeedbackCardShow$default = IFeedbackApi.CC.feedbackCardShow$default(iFeedbackApi, jLongValue, id, 0, iIntValue, strLIZ, iIntValue2, false, scene, 64, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableFeedbackCardShow$default.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(101), 90), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(102), 90)), this.LIZ);
        }
        scene = feedbackCard.getScene();
        Observable observableFeedbackCardShow$default2 = IFeedbackApi.CC.feedbackCardShow$default(iFeedbackApi, jLongValue, id, 0, iIntValue, strLIZ, iIntValue2, false, scene, 64, null);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableFeedbackCardShow$default2.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(101), 90), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(102), 90)), this.LIZ);
    }
}
