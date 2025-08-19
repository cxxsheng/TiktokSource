package X;

import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.render_priority.Scene;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.basic.utils.ForceDoFrameMessage;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977450bQy extends AbstractC977160bQV {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C087F LIZIZ;
    public final TransmitHandler LIZJ;

    @Override // X.AbstractC977160bQV
    public final void LIZIZ() {
    }

    public final boolean LJ(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String[] strArrLIZIZ = this.LIZIZ.LIZIZ();
        if (strArrLIZIZ == null || strArrLIZIZ.length == 0) {
            return false;
        }
        if (ArraysKt___ArraysKt.contains(this.LIZIZ.LIZIZ(), Scene.ALL.getValue())) {
            return true;
        }
        return ArraysKt___ArraysKt.contains(this.LIZIZ.LIZIZ(), scene.getValue());
    }

    public final void LJFF(final Scene scene, final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(task, "task");
        AsyncStackHandler.postAtFrontOfQueue(this.LIZJ, new Runnable() { // from class: X.0bQz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                task.invoke();
                C977450bQy c977450bQy = this;
                Scene scene2 = scene;
                String[] strArrLIZ = c977450bQy.LIZIZ.LIZ();
                if (strArrLIZ != null && strArrLIZ.length != 0) {
                    if (ArraysKt___ArraysKt.contains(c977450bQy.LIZIZ.LIZ(), Scene.ALL.getValue()) || ArraysKt___ArraysKt.contains(c977450bQy.LIZIZ.LIZ(), scene2.getValue())) {
                        ForceDoFrameMessage.LIZ();
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C977450bQy(C977220bQb pagePerfContext, C087F config) {
        super(pagePerfContext);
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RenderPriorityBoostAbility_<init>_mainHandler");
        this.LIZJ = transmitHandler;
    }
}
