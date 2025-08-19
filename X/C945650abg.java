package X;

import X.C945650abg;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.live_ad.lottery.model.result.LotteryResultResp;
import com.ss.android.ugc.aweme.live_ad.lottery.utils.ILotteryQueryResultApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0abg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945650abg {
    public static ILotteryQueryResultApi LIZ;
    public static LotteryResultResp LIZIZ;

    @JvmStatic
    public static final void LIZ(final Context context, int i, final int i2, final String str, final String str2) {
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && i != i2) {
            LIZIZ = null;
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = i;
            if (LIZ == null) {
                LIZ = (ILotteryQueryResultApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com").create(ILotteryQueryResultApi.class);
            }
            ILotteryQueryResultApi iLotteryQueryResultApi = LIZ;
            if (iLotteryQueryResultApi != null) {
                Observable<LotteryResultResp> observableObserveOn = iLotteryQueryResultApi.queryLotteryResult(str, str2, Boolean.TRUE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                if (intRef.element == 0) {
                    j = 0;
                } else {
                    j = 1000;
                }
                observableObserveOn.delaySubscription(j, TimeUnit.MILLISECONDS).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(context, 611), 237), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.live_ad.lottery.utils.LotteryResultModel$requestLotteryResult$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Ref.IntRef intRef2 = intRef;
                        int i3 = intRef2.element + 1;
                        intRef2.element = i3;
                        C945650abg.LIZ(context, i3, i2, str, str2);
                        return Unit.INSTANCE;
                    }
                }, 237));
            }
        }
    }
}
