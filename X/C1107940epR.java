package X;

import com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.service.DyDataAssistantService;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107940epR implements IDataAssistantService {
    public static final C1107940epR LIZIZ = new C1107940epR();
    public final /* synthetic */ IDataAssistantService LIZ = DyDataAssistantService.LIZ();

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final boolean containsTriggerGuideType(String str) {
        return this.LIZ.containsTriggerGuideType(str);
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final Disposable doRequest(Function1<? super C1136690fZo, Unit> onSuccess, Function1<? super String, Unit> onFailed, String str) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        return this.LIZ.doRequest(onSuccess, onFailed, str);
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final BehaviorSubject<C964640b6J> getCurrentLuckyBagGuideBehavior() {
        return this.LIZ.getCurrentLuckyBagGuideBehavior();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final C964640b6J getCurrentLuckyBagGuideTime() {
        return this.LIZ.getCurrentLuckyBagGuideTime();
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyLuckyBagGuideTime(C964640b6J c964640b6J) {
        this.LIZ.notifyLuckyBagGuideTime(c964640b6J);
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyResponse(C1136690fZo c1136690fZo) {
        this.LIZ.notifyResponse(c1136690fZo);
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void notifyShowGuideConf(CoinPendantConf coinPendantConf) {
        this.LIZ.notifyShowGuideConf(coinPendantConf);
    }

    @Override // com.ss.android.ugc.aweme.dylite_assistant.IDataAssistantService
    public final void updateTriggerGuideTypes(List<String> list) {
        this.LIZ.updateTriggerGuideTypes(list);
    }
}
