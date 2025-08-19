package X;

import Y.AConsumerS112S0100000_25;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.task.tribute.api.IPayTributeRequest;
import com.ss.android.ugc.aweme.task.tribute.api.PayTributeApi$getRequestTag$buildBDNetworkTag$1;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTokenData;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS33S0100100_4;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.ALambdaS35S0010000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: X.0feV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class CallableC1139600feV<V> implements Callable {
    public final /* synthetic */ boolean a;

    public CallableC1139600feV(boolean z) {
        this.a = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z = this.a;
        ALambdaS35S0010000_25 aLambdaS35S0010000_25 = new ALambdaS35S0010000_25(z, 2);
        AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = AFLambdaS383S0000000_25.get$arr$(557);
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(aLambdaS35S0010000_25, (Function1<Object, ? extends Object>) 468);
        ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25(aLambdaS35S0010000_25, (Function1<? super PayTributeTokenData, Unit>) aFLambdaS383S0000000_25, (Function1<? super Throwable, Unit>) 59);
        long jCurrentTimeMillis = System.currentTimeMillis();
        IPayTributeRequest iPayTributeRequest = C1139620feX.LIZ;
        JsonObject jsonObject = new JsonObject();
        IPayTributeRequest iPayTributeRequest2 = C1139620feX.LIZ;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), jsonObject.toString());
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new PayTributeApi$getRequestTag$buildBDNetworkTag$1(z)).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        iPayTributeRequest2.getTimerTaskToken(requestBodyCreate, (String) second).observeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(aLambdaS907S0100000_23, (Function1<? super PayTributeTokenData, Unit>) aLambdaS498S0200000_25, (Function1<? super Throwable, Unit>) jCurrentTimeMillis, 3), 118), new AConsumerS112S0100000_25((Function1) new ALambdaS33S0100100_4(aLambdaS498S0200000_25, (Function1<? super Throwable, Unit>) jCurrentTimeMillis, 4), 118));
        return Unit.INSTANCE;
    }
}
