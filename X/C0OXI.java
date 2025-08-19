package X;

import Y.AConsumerS102S0100000_15;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$FromSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OXI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXI {
    public final RelatedInfoManager LIZ;
    public final Function3<InterfaceC624370OUe, String, Boolean, Observable<ECCurrentPromotion>> LIZIZ;
    public final Function2<InterfaceC624370OUe, Boolean, Observable<ECCurrentPromotion>> LIZJ;
    public Disposable LIZLLL;
    public volatile boolean LJ;
    public volatile C638110Oti LJFF;
    public Function1<? super ECUIPromotion, Unit> LJI;

    public static void LIZ(String str) {
        ECLogService.INSTANCE.tag("LiveCardLoad").i(str);
    }

    public final void LIZIZ(ECUIPromotion eCUIPromotion) {
        String str = eCUIPromotion.replaceRelatedInfo;
        if (str != null && str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replace related_info to ");
            sb.append(str);
            LIZ(StringBuilderCache.release(sb));
            this.LIZ.LJIIJJI(str, IRelatedInfoManager$FromSource.RELATED_CARD);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0OXI(RelatedInfoManager relatedInfoManager, Function3<? super InterfaceC624370OUe, ? super String, ? super Boolean, ? extends Observable<ECCurrentPromotion>> relatedCardDataSource, Function2<? super InterfaceC624370OUe, ? super Boolean, ? extends Observable<ECCurrentPromotion>> explainCardDataSource) {
        Intrinsics.checkNotNullParameter(relatedInfoManager, "relatedInfoManager");
        Intrinsics.checkNotNullParameter(relatedCardDataSource, "relatedCardDataSource");
        Intrinsics.checkNotNullParameter(explainCardDataSource, "explainCardDataSource");
        this.LIZ = relatedInfoManager;
        this.LIZIZ = relatedCardDataSource;
        this.LIZJ = explainCardDataSource;
        this.LJ = true;
    }

    public final void LIZJ(C2346411GmK ecContext, C624550OUw roomInfo, String str) {
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("instant room, req explain card and related card, disposable = ");
        sb.append(this.LIZLLL);
        LIZ(StringBuilderCache.release(sb));
        if (this.LIZLLL != null) {
            return;
        }
        this.LJ = true;
        Function2<InterfaceC624370OUe, Boolean, Observable<ECCurrentPromotion>> function2 = this.LIZJ;
        Boolean bool = Boolean.TRUE;
        Observable<ECCurrentPromotion> observableInvoke = function2.invoke(roomInfo, bool);
        Observable<ECCurrentPromotion> observableInvoke2 = this.LIZIZ.invoke(roomInfo, str, bool);
        final AFLambdaS457S0000000_42 aFLambdaS457S0000000_42 = AFLambdaS457S0000000_42.get$arr$(0);
        Disposable disposableSubscribe = Observable.combineLatest(observableInvoke, observableInvoke2, new BiFunction(aFLambdaS457S0000000_42) { // from class: X.0P5x
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS457S0000000_42, "function");
                this.LIZ = aFLambdaS457S0000000_42;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS898S0100000_14(this, 205), 314), new AConsumerS102S0100000_15((Function1) new ALambdaS903S0100000_19(this, 50), 314));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZLLL = C623660ORl.LIZ(disposableSubscribe, ecContext.cl1().getValue());
    }
}
