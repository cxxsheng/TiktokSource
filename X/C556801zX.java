package X;

import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C556801zX {
    public final String LIZ;
    public final Function0<Unit> LIZIZ;
    public volatile boolean LIZJ;

    public C556801zX(String scene, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = scene;
        this.LIZIZ = block;
    }

    public final void LIZ(final String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        if ((!z && !IMServiceInitOptAB.LIZIZ().LJIIIIZZ()) || this.LIZJ) {
            return;
        }
        synchronized (this) {
            if (this.LIZJ) {
                return;
            }
            this.LIZIZ.invoke();
            this.LIZJ = true;
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                Task.callInBackground(new Callable() { // from class: X.01yu
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.a.LIZ);
                        sb.append('-');
                        sb.append(from);
                        C1866710yZG.LJFF("im_init_monitor", MapsKt__MapsKt.mutableMapOf(new Pair("is_in_main_thread", StringBuilderCache.release(sb))));
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}
