package com.bytedance.android.live.broadcast.preview.mock;

import X.C1408880mep;
import X.C1440720nUB;
import X.C1637570sbg;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS131S0101000_30;
import kotlin.jvm.internal.ALambdaS44S0001000_30;
import kotlin.jvm.internal.ALambdaS4S0001100_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveVisibilityRangeMockHelper {
    public static final List<Long> LIZ;

    @JvmStatic
    public static final List<Long> getVisibilityRangeList() {
        return LIZ;
    }

    static {
        new LiveVisibilityRangeMockHelper();
        LIZ = new ArrayList();
    }

    @JvmStatic
    public static final void requestVisibilityRangeList(int i) {
        ((ArrayList) LIZ).clear();
        StartLiveVisibilityApi startLiveVisibilityApi = (StartLiveVisibilityApi) LiveBroadcastBaseClient.LIZ(StartLiveVisibilityApi.class);
        Integer value = C1408880mep.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        int iIntValue = value.intValue();
        StartLiveVisibilityApi.LIZ.getClass();
        Observable<C941030aUE<StartLiveVisibilityUserList>> visibleList = startLiveVisibilityApi.getVisibleList(0, iIntValue, i, "create_room", C1440720nUB.LIZ(i));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        visibleList.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS44S0001000_30(i, 2), 120), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(50), 120));
    }

    @JvmStatic
    public static final void addVisibilityRangeUid(int i, long j) {
        requestVisibilityRangeListWithCallback(i, new ALambdaS4S0001100_30(j, i, 0));
    }

    @JvmStatic
    public static final void delVisibilityRangeUid(int i, long j) {
        requestVisibilityRangeListWithCallback(i, new ALambdaS4S0001100_30(j, i, 1));
    }

    @JvmStatic
    public static final void requestVisibilityRangeListWithCallback(int i, Function0<Unit> function0) {
        ((ArrayList) LIZ).clear();
        StartLiveVisibilityApi startLiveVisibilityApi = (StartLiveVisibilityApi) LiveBroadcastBaseClient.LIZ(StartLiveVisibilityApi.class);
        Integer value = C1408880mep.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        int iIntValue = value.intValue();
        StartLiveVisibilityApi.LIZ.getClass();
        Observable<C941030aUE<StartLiveVisibilityUserList>> visibleList = startLiveVisibilityApi.getVisibleList(0, iIntValue, i, "create_room", C1440720nUB.LIZ(i));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        visibleList.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(i, (int) function0, (Function0<Unit>) 11), 120), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(51), 120));
    }
}
