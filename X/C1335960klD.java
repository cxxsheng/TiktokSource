package X;

import Y.AConsumerS115S0100000_28;
import Y.AFunctionS461S0100000_28;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailApiUtil;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester;
import com.ss.android.ugc.aweme.trends.ab.TrendsCollectEnhanceAB;
import com.ss.android.ugc.aweme.trends.ab.TrendsCollectMaterialSaveAB;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectEnhanceUtils;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectRequester$addCollect$1;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectRequester$addCollectEnhance$1;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectRequester$addCollectEnhance$disposable$1;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectRequester$deleteCollect$1;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.TrendsInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS2S0310100_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335960klD extends DefaultCollectRequester<C1335420kkL, AbstractC1335980klF> {
    public final void LIZLLL(Function2<? super Boolean, ? super Exception, Unit> function2, boolean z, C1335420kkL c1335420kkL, long j, Throwable th) {
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z), new Exception(th));
        }
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIILJJIL(c1335420kkL, System.currentTimeMillis() - j, ObjectExtKt.toInt(false));
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester
    public final Function0 LIZJ(InterfaceC1340790kt0 interfaceC1340790kt0, boolean z, String enterFrom, Function2<? super Boolean, ? super AbstractC1335980klF, Unit> function2, Function2 function22) {
        Integer num;
        C1335420kkL collectData = (C1335420kkL) interfaceC1340790kt0;
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z) {
            return new TrendsCollectRequester$deleteCollect$1(FlashMobDetailApiUtil.LIZJ(collectData).map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(209), 17)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS2S0310100_16(this, (C1335960klD) function2, (Function2<? super Boolean, ? super AbstractC1335980klF, Unit>) z, (boolean) collectData, (C1335420kkL) jCurrentTimeMillis, 5L), 133), new AConsumerS115S0100000_28((Function1) new ALambdaS2S0310100_16(this, (C1335960klD) function22, (Function2<? super Boolean, ? super AbstractC1335980klF, Unit>) z, (boolean) collectData, (C1335420kkL) jCurrentTimeMillis, 6L), 133)));
        }
        if (TrendsCollectEnhanceAB.LIZ()) {
            return new TrendsCollectRequester$addCollectEnhance$1(CoroutinesUtilsKt.LJIIIIZZ(new TrendsCollectRequester$addCollectEnhance$disposable$1(collectData, this, function22, z, jCurrentTimeMillis, function2, null)));
        }
        String jSONString = null;
        if (TrendsCollectMaterialSaveAB.LIZ()) {
            TrendsCollectEnhanceUtils trendsCollectEnhanceUtils = TrendsCollectEnhanceUtils.LIZ;
            TrendsInfo trendsInfo = collectData.LIZLLL;
            trendsCollectEnhanceUtils.getClass();
            List listLIZLLL = TrendsCollectEnhanceUtils.LIZLLL(trendsInfo);
            if (listLIZLLL != null) {
                jSONString = FormatExtensionKtKt.toJSONString(listLIZLLL);
            }
            num = 1;
        } else {
            num = null;
        }
        return new TrendsCollectRequester$addCollect$1(FlashMobDetailApiUtil.LIZ(collectData, jSONString, num).map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(208), 17)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS2S0310100_16(this, (C1335960klD) function2, (Function2<? super Boolean, ? super AbstractC1335980klF, Unit>) z, (boolean) collectData, (C1335420kkL) jCurrentTimeMillis, 3L), 133), new AConsumerS115S0100000_28((Function1) new ALambdaS2S0310100_16(this, (C1335960klD) function22, (Function2<? super Boolean, ? super AbstractC1335980klF, Unit>) z, (boolean) collectData, (C1335420kkL) jCurrentTimeMillis, 4L), 133)));
    }
}
