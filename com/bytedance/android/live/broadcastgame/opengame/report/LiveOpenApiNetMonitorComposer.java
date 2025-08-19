package com.bytedance.android.live.broadcastgame.opengame.report;

import X.C1431020nEX;
import Y.AConsumerS117S0100000_30;
import android.net.Uri;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class LiveOpenApiNetMonitorComposer<T> implements ObservableTransformer<T, T> {
    public final PluginContext a;
    public final String b;
    public final String c;

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        Observable<T> observableDoOnError = upstream.doOnNext(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((LiveOpenApiNetMonitorComposer) this, 616), 286)).doOnError(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((LiveOpenApiNetMonitorComposer) this, 617), 286));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public LiveOpenApiNetMonitorComposer(PluginContext pluginContext, String path, String str) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(path, "path");
        this.a = pluginContext;
        this.b = path;
        this.c = str;
    }

    public final void LIZ(int i, String str, String str2) {
        String path;
        if (str2 != null && str2.length() != 0) {
            path = Uri.parse(str2).getPath();
        } else {
            path = this.b;
        }
        C1431020nEX.LIZ(this.a, i, str, path, this.c);
    }
}
