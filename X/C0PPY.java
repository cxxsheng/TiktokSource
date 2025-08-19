package X;

import Y.AOSubscribeS364S0200000_15;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PPY {
    public static void LIZ(C648510PPa info, WeakReference callback) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observable.create(new AOSubscribeS364S0200000_15(info, callback, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver());
    }
}
