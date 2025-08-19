package X;

import Y.AConsumerS98S0100000_10;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.scene.LiveSceneManager$createIntercepter$1;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461690Hwq {
    public static volatile String LIZ = "";
    public static volatile String LIZIZ = "";
    public static volatile Disposable LIZJ;
    public static volatile Interceptor LIZLLL;

    @JvmStatic
    public static final Interceptor LIZ() {
        return LiveSceneManager$createIntercepter$1.a;
    }

    public static void LIZIZ() {
        List<Interceptor> listInterceptors;
        if (LIZLLL != null) {
            return;
        }
        LIZLLL = LiveSceneManager$createIntercepter$1.a;
        Retrofit retrofit = LiveClient.get().getRetrofit();
        if (retrofit != null && (listInterceptors = retrofit.interceptors()) != null) {
            listInterceptors.add(LIZLLL);
        }
    }

    public static void LIZJ() {
        LIZ = "enter_room";
        LIZIZ = "";
        if (Intrinsics.areEqual("enter_room", "enter_room")) {
            Disposable disposable = LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZJ = Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(Schedulers.computation()).subscribe(new AConsumerS98S0100000_10((Function1) AFLambdaS363S0000000_10.get$arr$(7), 2));
        }
    }
}
