package X;

import Y.AActionS417S0200000_36;
import Y.AConsumerS123S0100000_36;
import Y.AConsumerS284S0200000_36;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0xeU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831510xeU {
    public static final HashMap<String, Disposable> LIZ = new HashMap<>();

    public static <T> T LIZ(Class<T> cls) {
        return (T) LIZIZ(cls, Constants.LIZ, null);
    }

    public static Object LIZIZ(Class cls, String str, List list) {
        return PlatformAbility.LIZIZ.getNetwork().LJII(cls, str, list);
    }

    public static Disposable LIZJ(Observable observable, ApiObserver apiObserver, RequestControl requestControl) {
        Disposable disposable;
        apiObserver.c = requestControl;
        if (requestControl != null) {
            RequestControl.ControlType controlType = requestControl.LIZIZ;
            if (controlType == RequestControl.ControlType.CancelLast) {
                Disposable disposable2 = LIZ.get(requestControl.LIZ);
                if (disposable2 != null && !disposable2.isDisposed()) {
                    disposable2.dispose();
                }
            } else if (controlType == RequestControl.ControlType.CancelThis && (disposable = LIZ.get(requestControl.LIZ)) != null && !disposable.isDisposed()) {
                return null;
            }
        }
        Disposable disposableSubscribe = observable.subscribeOn(ImThreadManager.LIZLLL()).unsubscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36(apiObserver, 92), new AConsumerS284S0200000_36(apiObserver, requestControl, 1), new AActionS417S0200000_36(apiObserver, requestControl, 1), new AConsumerS123S0100000_36(apiObserver, 93));
        if (requestControl != null) {
            LIZ.put(requestControl.LIZ, disposableSubscribe);
        }
        return disposableSubscribe;
    }
}
