package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm;

import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C268700AYf;
import X.C309490Bxw;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvChallengeSettingViewModel extends ViewModel {
    public final MutableLiveData<Pair<Integer, Integer>> a = new MutableLiveData<>(new Pair(0, 0));
    public final ArrayList<C268700AYf> b;
    public Pair<Integer, Long> c;
    public KtvSingingChallengeOptionParamsResponse d;
    public final CompositeDisposable e;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e.clear();
        ALogger.i("KtvChallengeSettingViewModel", "onCleared");
    }

    public KtvChallengeSettingViewModel() {
        ArrayList<C268700AYf> arrayList = new ArrayList<>();
        this.b = arrayList;
        this.e = new CompositeDisposable();
        int value = KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d9b);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        arrayList.add(new C268700AYf(value, 1, strLJJIII, false));
        int value2 = KtvChallengeType.KTV_CHALLENGE_TYPE_MIDI.getValue();
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119daa);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        arrayList.add(new C268700AYf(value2, 1, strLJJIII2, false));
        int value3 = KtvChallengeType.KTV_CHALLENGE_TYPE_LIKE.getValue();
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119d9c);
        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
        arrayList.add(new C268700AYf(value3, 1, strLJJIII3, false));
    }

    public final int Yk1() {
        Pair<Integer, Integer> value = this.a.getValue();
        int value2 = KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue();
        if (value != null && value.getFirst() != null && value.getFirst().intValue() >= 0 && value.getFirst().intValue() < this.b.size()) {
            C268700AYf c268700AYf = (C268700AYf) CollectionsKt___CollectionsKt.getOrNull(this.b, value.getFirst().intValue());
            if (c268700AYf != null) {
                return c268700AYf.LIZ;
            }
            return 0;
        }
        return value2;
    }

    public final void Zk1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C12M5<KtvSingingChallengeOptionParamsResponse>> singingChallengeOptionParams = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getSingingChallengeOptionParams(C309490Bxw.LIZJ().getRoomId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singingChallengeOptionParams.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 86), 40), new AConsumerS93S0100000_5((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 10), 40)), this.e);
    }

    public final void al1(int i, int i2) {
        int iIntValue = 0;
        if (i2 != 1) {
            if (i2 == 2) {
                MutableLiveData<Pair<Integer, Integer>> mutableLiveData = this.a;
                Pair<Integer, Integer> value = mutableLiveData.getValue();
                if (value != null) {
                    iIntValue = value.getFirst().intValue();
                }
                mutableLiveData.setValue(new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(i)));
                return;
            }
            return;
        }
        this.a.setValue(new Pair<>(Integer.valueOf(i), 0));
    }
}
