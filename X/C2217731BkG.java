package X;

import bolts.Task;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodingMaximumTime;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217731BkG implements InterfaceC2217741BkH {
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public volatile int LJI;
    public volatile boolean LJIIIIZZ;
    public boolean LJIIJ;
    public final CountDownLatch LIZ = new CountDownLatch(2);
    public volatile String LIZIZ = "";
    public volatile String LIZJ = "";
    public volatile String LIZLLL = "";
    public volatile String LJII = "";
    public String LJIIIZ = "";

    public final void LIZ(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.LIZ.countDown();
        }
    }

    public final void LIZIZ(final String mark, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03) {
        Intrinsics.checkNotNullParameter(mark, "mark");
        if (this.LJIIJ) {
            return;
        }
        this.LJIIJ = true;
        Task.callInBackground(new Callable() { // from class: X.12p4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (this.a.LIZ.await(((Number) VideoTranscodingMaximumTime.LIZ.getValue()).intValue(), TimeUnit.SECONDS)) {
                    C2217731BkG c2217731BkG = this.a;
                    String str = mark;
                    Function0<Unit> function04 = function0;
                    if (Intrinsics.areEqual(str, c2217731BkG.LIZLLL) && function04 != null) {
                        function04.invoke();
                    }
                } else {
                    C2217731BkG c2217731BkG2 = this.a;
                    String str2 = mark;
                    Function0<Unit> function05 = function02;
                    if (Intrinsics.areEqual(str2, c2217731BkG2.LIZLLL) && function05 != null) {
                        function05.invoke();
                    }
                }
                Function0<Unit> function06 = function03;
                if (function06 != null) {
                    function06.invoke();
                    return Unit.INSTANCE;
                }
                return null;
            }
        });
    }
}
