package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import io.reactivex.functions.Consumer;
import java.util.Deque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443170HJg<T> implements Consumer<Boolean> {
    public final /* synthetic */ C443160HJf a;
    public final /* synthetic */ boolean b;

    public C443170HJg(C443160HJf c443160HJf, boolean z) {
        this.a = c443160HJf;
        this.b = z;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Boolean bool) {
        if (this.a.a) {
            C305600Brf.LIZ(new Runnable() { // from class: X.0icX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if ((!Intrinsics.areEqual(C0HB9.LIZJ, "common")) && System.currentTimeMillis() - C0HB9.LJFF > PageSessionHandleDelay.DEFAULT) {
                        boolean z = this.a.b;
                        Intent intent = new Intent();
                        Deque<C1253710icY> deque = C1253670icU.LIZIZ;
                        ComponentType componentType = ComponentType.UNKNOWN;
                        String str = C0HB9.LIZJ;
                        ControlRule.Companion.getClass();
                        C1253680icV c1253680icV = new C1253680icV(null, intent, deque, componentType, str, C1254500idp.LIZ(""), null, null);
                        if ((true ^ Intrinsics.areEqual(C0HB9.LIZJ, "back")) || z) {
                            C1253670icU.LJIIIIZZ(c1253680icV);
                        }
                        C0HB9.LIZJ = "common";
                    }
                }
            }, 1000L);
        }
    }
}
