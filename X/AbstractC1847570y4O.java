package X;

import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1847570y4O implements SendRespSliceFactory {
    public final C1847560y4N LIZ = new AbstractC1847580y4P<C1847620y4T>() { // from class: X.0y4N
        @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
        public final String LIZIZ() {
            String simpleName = this.LIZ.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        @Override // X.AbstractC1847580y4P
        public final Scheduler LJFF() {
            this.LIZ.getClass();
            Scheduler schedulerTrampoline = Schedulers.trampoline();
            Intrinsics.checkNotNullExpressionValue(schedulerTrampoline, "trampoline(...)");
            return schedulerTrampoline;
        }

        @Override // X.AbstractC1847580y4P
        public final void LJ(C1847620y4T c1847620y4T, C1847130y3g shareContext) {
            C1847620y4T input = c1847620y4T;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(shareContext, "shareContext");
            this.LIZ.LJ(input, shareContext);
        }
    };

    public abstract void LJ(C1847620y4T c1847620y4T, C1847130y3g c1847130y3g);

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C1847620y4T, C1847620y4T> LIZLLL() {
        return this.LIZ;
    }
}
