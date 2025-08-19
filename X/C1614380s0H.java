package X;

import Y.AOSubscribeS70S0110000_32;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s0H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614380s0H {
    public static Observable LIZ(NextLiveData nextLiveData) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Observable observableCreate = Observable.create(new AOSubscribeS70S0110000_32(nextLiveData, false, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(source)");
        return observableCreate;
    }
}
