package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS1S0002000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17AS, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AS {
    public static final Observable LIZ(int i, String str) {
        IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        iImageModel.setUrls(arrayList);
        Observable<R> map = LiveImageUtils.LJIIJ(iImageModel).map(new AFunctionS475S0100000_43((Object) new AObjectS1S0002000_43(i, 0), 66));
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = map.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
