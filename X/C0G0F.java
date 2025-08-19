package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0G0F, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0F {
    public static final boolean LIZ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final <T> Observable<T> LIZIZ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableSubscribeOn = observable.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static final long LIZJ(String str) {
        if (str != null && str.length() != 0 && !StringsKt__StringsKt.isBlank(str)) {
            try {
                return Long.parseLong(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ut.CommonUtilsExtKt", "tlonsaf1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0L;
    }
}
