package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1845060y0L<T extends BaseContent> implements AfterSendSliceFactory<T> {
    public final C1845070y0M LIZ = new AbstractC1847580y4P<C579520MhP<T>>(this) { // from class: X.0y0M
        public final /* synthetic */ AbstractC1845060y0L<T> LIZ;

        @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
        public final String LIZIZ() {
            return this.LIZ.LJFF();
        }

        @Override // X.AbstractC1847580y4P
        public final Scheduler LJFF() {
            this.LIZ.getClass();
            Scheduler schedulerTrampoline = Schedulers.trampoline();
            Intrinsics.checkNotNullExpressionValue(schedulerTrampoline, "trampoline(...)");
            return schedulerTrampoline;
        }

        {
            this.LIZ = this;
        }

        @Override // X.AbstractC1847580y4P
        public final void LJ(Object obj, C1847130y3g shareContext) {
            C579520MhP input = (C579520MhP) obj;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(shareContext, "shareContext");
            this.LIZ.LJ(input, shareContext);
        }
    };

    public abstract void LJ(C579520MhP<T> c579520MhP, C1847130y3g c1847130y3g);

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<T>, C579520MhP<T>> LIZLLL() {
        return this.LIZ;
    }

    public String LJFF() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
