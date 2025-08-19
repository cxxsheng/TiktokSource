package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.repository;

import X.AbstractC1465370o7w;
import X.C12M5;
import X.C1472930oK8;
import X.C1473230oKc;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C268930AZc;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.api.ChooseApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.utils.MutableMember;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppListRepository extends AbstractC1465370o7w {
    public final C1473230oKc a;
    public final MutableMember<Result<C1472930oK8>> b;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        C268930AZc.LIZJ("choose_list", "destroy MiniAppListRepository");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppListRepository(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new C1473230oKc();
        this.b = new MutableMember<>();
        C268930AZc.LIZJ("choose_list", "init MiniAppListRepository");
    }

    public final void LJI(long j, long j2) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch mini app grouped list, scene: ");
        sb.append(j);
        sb.append(", roomId: ");
        sb.append(j2);
        C268930AZc.LIZJ("choose_list", StringBuilderCache.release(sb));
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        ChooseApi chooseApi = (ChooseApi) C1474120oM3.LIZ().LIZ(ChooseApi.class);
        MiniAppEntranceResponse miniAppEntranceResponse = this.a.LIZ;
        if (miniAppEntranceResponse == null || (str = miniAppEntranceResponse.e) == null) {
            str = "";
        }
        Observable<C12M5<MiniAppEntranceResponse>> observableFetchMiniList = chooseApi.fetchMiniList(j, j2, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableFetchMiniList.compose(new C945080aal()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(this, 866), 28)).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(196), 28)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 867), 384), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 868), 384));
        if (disposableSubscribe != null) {
            autoDispose(disposableSubscribe);
        }
    }
}
