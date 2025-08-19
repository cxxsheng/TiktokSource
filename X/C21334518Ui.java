package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.keva.Keva;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21334518Ui<T> implements Consumer {
    public static final C21334518Ui<T> a = new C21334518Ui<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SplashAdLogger.COMMON.d("SplashAdAppSessionMonitor", "onAppEnterBackground");
            boolean z = C21334318Ug.LIZLLL;
            int i = C21334318Ug.LJ;
            String str = C21334318Ug.LJFF;
            long j = C21334318Ug.LIZIZ;
            if (j > 0) {
                C21334618Uj c21334618Uj = C21334318Ug.LIZJ;
                C21334818Ul c21334818Ul = (C21334818Ul) c21334618Uj.LIZJ(String.valueOf(j));
                if (c21334818Ul == null) {
                    c21334818Ul = new C21334818Ul();
                }
                c21334818Ul.LIZ = i;
                c21334818Ul.LIZJ = !z ? 1 : 0;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c21334818Ul.LIZIZ = str;
                c21334818Ul.LIZLLL = System.currentTimeMillis();
                String key = String.valueOf(C21334318Ug.LIZIZ);
                Intrinsics.checkNotNullParameter(key, "key");
                ((Keva) c21334618Uj.LIZ.getValue()).storeStringArray(key, c21334618Uj.LIZLLL(c21334818Ul));
                c21334618Uj.LIZJ.put(key, c21334818Ul);
            }
            C21334318Ug.LIZLLL = false;
            return;
        }
        SplashAdLogger.COMMON.d("SplashAdAppSessionMonitor", "onAppEnterForeground");
    }
}
