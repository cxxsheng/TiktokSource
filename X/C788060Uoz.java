package X;

import Y.AConsumerS182S0000000_19;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Uoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788060Uoz {
    public static ActivityStack.OnAppBackGroundListener LIZ;
    public static boolean LIZIZ;
    public static Keva LIZJ;

    public static synchronized void LIZ() {
        Single.just(1).observeOn(Schedulers.io()).delay(5L, TimeUnit.SECONDS).subscribe(new AConsumerS182S0000000_19(32));
    }
}
