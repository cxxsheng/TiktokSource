package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20658515ls {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C20658615lt requestParam, final Bundle logBundle, final Function2 callBack) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(logBundle, "logBundle");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1076710e14 c1076710e14 = new C1076710e14();
        c1076710e14.LIZ(C20658715lu.LIZ(logBundle));
        c1076710e14.LJI();
        int i = requestParam.LIZ;
        int i2 = requestParam.LIZIZ;
        String str = requestParam.LIZLLL;
        if (str == null) {
            str = "";
        }
        String str2 = requestParam.LIZJ;
        String str3 = requestParam.LJ;
        if (str3 == null) {
            str3 = "";
        }
        C1076690e12.LIZ(i, i2, str2, str, str3, requestParam.LJFF, requestParam.LJI, requestParam.LJII, requestParam.LJIIIIZZ, requestParam.LJIIIZ).subscribe(new Observer<C20660015m7>() { // from class: X.15m1
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                String strValueOf = String.valueOf(e.getMessage());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error reason:net error,e.msg :");
                sb.append(e.getMessage());
                C20658715lu.LJ("net_error", logBundle, "net_error", strValueOf, StringBuilderCache.release(sb));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Bundle bundle = logBundle;
                bundle.putString("status", ProfileManager.VERSION);
                C20658715lu.LIZIZ(jCurrentTimeMillis2, bundle);
                callBack.invoke(Boolean.FALSE, null);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C20660015m7 c20660015m7) {
                boolean z;
                C20661115mI c20661115mILIZJ;
                C20660015m7 t2 = c20660015m7;
                Intrinsics.checkNotNullParameter(t2, "t");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Bundle bundle = logBundle;
                bundle.putString("status", "0");
                C20658715lu.LIZIZ(jCurrentTimeMillis2, bundle);
                if (t2.LIZJ() == 0) {
                    callBack.invoke(Boolean.TRUE, t2);
                    return;
                }
                String strValueOf = String.valueOf(t2.LIZJ());
                if (strValueOf == null) {
                    strValueOf = "empty_response";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error reason:server error,st：");
                sb.append(t2.LIZJ());
                sb.append(",product:");
                C20661015mH c20661015mHLIZ = t2.LIZ();
                if (c20661015mHLIZ != null && c20661015mHLIZ.LJII() != null) {
                    z = false;
                } else {
                    z = true;
                }
                sb.append(z);
                sb.append(",ecom_activity:");
                C20661015mH c20661015mHLIZ2 = t2.LIZ();
                if (c20661015mHLIZ2 != null) {
                    c20661115mILIZJ = c20661015mHLIZ2.LIZJ();
                } else {
                    c20661115mILIZJ = null;
                }
                sb.append(c20661115mILIZJ);
                C20658715lu.LJ(strValueOf, logBundle, "server_error", "error_response", StringBuilderCache.release(sb));
                callBack.invoke(Boolean.FALSE, null);
            }
        });
    }
}
