package com.bytedance.android.live.browser.jsbridge.prefetch;

import O.O;
import X.C1482060oYr;
import X.C708002ip;
import X.C708602iv;
import X.InterfaceC708202ir;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes.dex */
public final class OnlinePrefetchConfig implements InterfaceC708202ir {
    @Override // X.InterfaceC708202ir
    public final Observable<C708002ip> getConfig() {
        Collection collectionAllLocalChannels;
        if (new SSettingKey<Boolean>() { // from class: X.02it
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            collectionAllLocalChannels = LiveResourcesDistribution.INSTANCE.allLocalChannels();
        } else {
            List<String> list = C1482060oYr.LIZ;
            List<? extends String> value = C708602iv.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ArrayList arrayList = (ArrayList) list;
            arrayList.addAll(value);
            collectionAllLocalChannels = arrayList;
        }
        Observable observableSubscribeOn = Observable.fromIterable(collectionAllLocalChannels).subscribeOn(Schedulers.io());
        final OnlinePrefetchConfig$config$2 onlinePrefetchConfig$config$2 = (OnlinePrefetchConfig$config$2) new Function1<String, C708002ip>() { // from class: com.bytedance.android.live.browser.jsbridge.prefetch.OnlinePrefetchConfig$config$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C708002ip invoke(String str) {
                String channel = str;
                Intrinsics.checkNotNullParameter(channel, "channel");
                InputStream prefetchDataForPath = LiveResourcesDistribution.INSTANCE.getPrefetchDataForPath(O.C("prefetch.", channel, ".json"), channel);
                if (prefetchDataForPath != null) {
                    Reader inputStreamReader = new InputStreamReader(prefetchDataForPath, Charsets.UTF_8);
                    if (!(inputStreamReader instanceof BufferedReader)) {
                        inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                    }
                    try {
                        String text = TextStreamsKt.readText(inputStreamReader);
                        CloseableKt.closeFinally(inputStreamReader, null);
                        if (text != null) {
                            return new C708002ip(channel, text);
                        }
                    } finally {
                        th = th;
                    }
                }
                C708002ip c708002ip = C708002ip.LIZJ;
                return C708002ip.LIZJ;
            }
        };
        Observable map = observableSubscribeOn.map(new Function(onlinePrefetchConfig$config$2) { // from class: X.02iu
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(onlinePrefetchConfig$config$2, "function");
                this.a = onlinePrefetchConfig$config$2;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.a.invoke(obj);
            }
        });
        final OnlinePrefetchConfig$config$3 onlinePrefetchConfig$config$3 = (OnlinePrefetchConfig$config$3) new Function1<Throwable, C708002ip>() { // from class: com.bytedance.android.live.browser.jsbridge.prefetch.OnlinePrefetchConfig$config$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C708002ip invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                C708002ip c708002ip = C708002ip.LIZJ;
                return C708002ip.LIZJ;
            }
        };
        Observable observableOnErrorReturn = map.onErrorReturn(new Function(onlinePrefetchConfig$config$3) { // from class: X.02iu
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(onlinePrefetchConfig$config$3, "function");
                this.a = onlinePrefetchConfig$config$3;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.a.invoke(obj);
            }
        });
        final OnlinePrefetchConfig$config$4 onlinePrefetchConfig$config$4 = (OnlinePrefetchConfig$config$4) new Function1<C708002ip, Boolean>() { // from class: com.bytedance.android.live.browser.jsbridge.prefetch.OnlinePrefetchConfig$config$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C708002ip c708002ip) {
                boolean z;
                C708002ip it = c708002ip;
                Intrinsics.checkNotNullParameter(it, "it");
                C708002ip c708002ip2 = C708002ip.LIZJ;
                if (it != C708002ip.LIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Observable<C708002ip> observableFilter = observableOnErrorReturn.filter(new Predicate(onlinePrefetchConfig$config$4) { // from class: X.02is
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(onlinePrefetchConfig$config$4, "function");
                this.a = onlinePrefetchConfig$config$4;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }
}
