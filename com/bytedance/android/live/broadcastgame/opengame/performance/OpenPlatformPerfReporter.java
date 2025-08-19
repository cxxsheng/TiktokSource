package com.bytedance.android.live.broadcastgame.opengame.performance;

import X.C07CT;
import X.C1458540nwv;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes25.dex */
public final class OpenPlatformPerfReporter implements C07CT {
    public final /* synthetic */ C07CT a;
    public final long b;
    public String c;
    public String d;
    public String e;
    public volatile JSONArray f;

    @Override // X.C07CT
    public final void addDisposable(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.a.addDisposable(d);
    }

    public final void LIZ() {
        if (this.c.length() != 0 && this.d.length() != 0) {
            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
            Disposable disposableSubscribe = ((OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class)).submitPerfTestTask(this.c, this.b, this.d).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(115), 284), new AConsumerS117S0100000_30((Function1) AFLambdaS354S0000000_2.get$arr$(15), 284));
            Intrinsics.checkNotNull(disposableSubscribe);
            addDisposable(disposableSubscribe);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId: ");
        sb.append(this.c);
        sb.append(" or taskId: ");
        sb.append(this.d);
        sb.append(" is empty!!");
        ALogger.d("OpenPlatformPerfReporter", StringBuilderCache.release(sb));
    }

    public OpenPlatformPerfReporter(OpenPlatformPerfRuntime disposer, long j) {
        Intrinsics.checkNotNullParameter(disposer, "disposer");
        this.a = disposer;
        this.b = j;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = new JSONArray();
    }
}
