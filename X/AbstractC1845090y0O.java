package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1845090y0O<T extends BaseContent> implements BeforeSendSliceFactory<T> {
    public final C1845080y0N LIZ = new AbstractC1847580y4P<C579520MhP<T>>(this) { // from class: X.0y0N
        public final /* synthetic */ AbstractC1845090y0O<T> LIZ;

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
}
