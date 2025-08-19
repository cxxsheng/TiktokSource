package X;

import Y.AFunctionS471S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp.business.api.response.GamePlatformInfo;
import com.bytedance.gamecp.cloudgame_impl.download.RequestStage;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.ALambdaS27S1101000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.121z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197320121z extends AbstractC197319121y {
    public final DownloadProvider LJFF;
    public volatile String LJI;

    public final void LIZ() {
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        C19758012Bz c19758012Bz = this.LJFF.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            int iLJ = C11V9.LJ(context);
            ConcurrentHashMap<Integer, String> concurrentHashMap = C11V9.LJ;
            String str = concurrentHashMap.get(Integer.valueOf(iLJ));
            if (str != null) {
                concurrentHashMap.remove(Integer.valueOf(iLJ));
                C11V9.LIZIZ(str, false);
            }
        }
        String str2 = this.LJI;
        if (str2 != null) {
            C11V9.LIZIZ(str2, true);
        }
        RequestStage requestStage = RequestStage.IDLE;
        Intrinsics.checkNotNullParameter(requestStage, "<set-?>");
        this.LJ = requestStage;
        this.LJI = null;
    }

    public final void LIZJ() {
        C19758012Bz c19758012Bz;
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        String str = this.LJI;
        if (str != null && (c19758012Bz = this.LJFF.a) != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            int iLJ = C11V9.LJ(context);
            ConcurrentHashMap<Integer, String> concurrentHashMap = C11V9.LJ;
            if (concurrentHashMap.get(Integer.valueOf(iLJ)) == null) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ConcurrentHashMap<String, Triple<GamePlatformInfo, C19545211Sd, Throwable>> concurrentHashMap2 = C11V9.LIZIZ;
                Triple<GamePlatformInfo, C19545211Sd, Throwable> triple = concurrentHashMap2.get(str);
                concurrentHashMap.put(Integer.valueOf(iLJ), string);
                if (triple != null) {
                    if (triple.getThird() == null) {
                        concurrentHashMap2.put(string, triple);
                        return;
                    }
                    return;
                }
                C11V9.LJFF.put(str, string);
            }
        }
    }

    public C197320121z(DownloadProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJFF = provider;
    }

    public final Observable LIZIZ(int i, String cloudGameId) {
        Intrinsics.checkNotNullParameter(cloudGameId, "cloudGameId");
        Observable observableJust = Observable.just(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        final AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(164);
        Observable observableFlatMap = observableJust.filter(new Predicate(aFLambdaS397S0000000_39) { // from class: X.1221
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS397S0000000_39, "function");
                this.a = aFLambdaS397S0000000_39;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).flatMap(new AFunctionS471S0100000_39((Function1) new ALambdaS164S1100000_39(this, cloudGameId, 16), 13)).flatMap(new AFunctionS471S0100000_39((Function1) new ALambdaS27S1101000_39(this, cloudGameId, i, 1), 13));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
