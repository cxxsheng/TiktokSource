package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC579130Mgm<T extends BaseContent> implements ParserSliceFactory<T> {
    public final C579120Mgl LIZ = new AbstractC579110Mgk<T>(this) { // from class: X.0Mgl
        public final /* synthetic */ AbstractC579130Mgm<T> LIZ;

        @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
        public final String LIZIZ() {
            return this.LIZ.LJ();
        }

        @Override // X.AbstractC579110Mgk
        public final Scheduler LJFF() {
            this.LIZ.getClass();
            Scheduler schedulerTrampoline = Schedulers.trampoline();
            Intrinsics.checkNotNullExpressionValue(schedulerTrampoline, "trampoline(...)");
            return schedulerTrampoline;
        }

        {
            this.LIZ = this;
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;LX/0y3g;)TT; */
        @Override // X.AbstractC579110Mgk
        public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(shareContext, "shareContext");
            return this.LIZ.LJFF(input, shareContext);
        }
    };

    public abstract T LJFF(SharePackage sharePackage, C1847130y3g c1847130y3g);

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<T>> LIZLLL() {
        return this.LIZ;
    }

    public String LJ() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
