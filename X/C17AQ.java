package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS104S1100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS65S1100000_43;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17AQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AQ {
    public final Context LIZ;
    public boolean LIZIZ;

    public C17AQ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        new CompositeDisposable();
    }

    public final Disposable LIZ(String uid, RevLiveFollowScene scene, AObjectS104S1100000_43 onSuccess, AObjectS332S0100000_43 onFail) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (this.LIZIZ) {
            return Disposables.INSTANCE.fromAction(new AObjectS46S0000000_43(364));
        }
        this.LIZIZ = true;
        Disposable disposableSubscribe = ((C17PT) C658270Pl8.LIZ(C17PT.class)).UB(new C1487790oi6(new AObjectS65S1100000_43(scene, uid, 15))).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, onSuccess, 95), 887), new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, onFail, 96), 884));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final Disposable LIZIZ(String str, String source, AObjectS46S0000000_43 onSuccess, AObjectS332S0100000_43 onFail) {
        long roomId;
        Activity activity;
        IRoom iRoomK6;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (this.LIZIZ) {
            return Disposables.INSTANCE.fromAction(new AObjectS46S0000000_43(363));
        }
        this.LIZIZ = true;
        C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            roomId = iRoomK6.getRoomId();
        } else {
            roomId = 0;
        }
        Context context = this.LIZ;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        Disposable disposableSubscribe = c17pt.Na0(str, roomId, activity, ((C17PT) C658270Pl8.LIZ(C17PT.class)).d20(RevLiveFollowScene.MultiAnchorPanel)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, onSuccess, 93), 885), new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, onFail, 94), 886));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
