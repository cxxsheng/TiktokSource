package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.PublicSettingApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y55, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848000y55 {
    public static boolean LIZ = C1754050vdY.LJ().LIZ.getBoolean("vitual_avatar_in_top_windows", true);
    public static boolean LIZIZ = true;

    public static void LIZ() {
        LIZ = false;
        C1754050vdY.LJ().LIZ.storeBoolean("vitual_avatar_in_top_windows", false);
        C1866710yZG.LJFF("remove_avatar_guide", ((C1849320y7D) C1866710yZG.LIZLLL()).builder());
        PublicSettingApi.LIZ.getClass();
        Single.fromObservable(C1848010y56.LIZIZ.setItem("disable_skylight_virtual_avatar", 1)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0y52
            public final /* synthetic */ boolean a = false;

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the error is ");
                sb.append(e);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                boolean z = C1848000y55.LIZ;
                boolean z2 = this.a;
                C1848000y55.LIZ = z2;
                C1754050vdY.LJ().LIZ.storeBoolean("vitual_avatar_in_top_windows", z2);
            }
        });
        EventBusWrapper.post(new Object() { // from class: X.0y57
        });
    }
}
