package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC579110Mgk<T extends BaseContent> extends MonitorPipeLine<SharePackage, C579520MhP<T>> {
    public abstract T LJ(SharePackage sharePackage, C1847130y3g c1847130y3g);

    public Scheduler LJFF() {
        Scheduler schedulerTrampoline = Schedulers.trampoline();
        Intrinsics.checkNotNullExpressionValue(schedulerTrampoline, "trampoline(...)");
        return schedulerTrampoline;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final Observable LIZLLL(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        BaseContent baseContentLJ = LJ(shareContext.LIZJ, shareContext);
        if (baseContentLJ != null) {
            Observable observableSubscribeOn = Observable.just(new C579520MhP(baseContentLJ, (Map) null, (List) null, 14)).subscribeOn(LJFF());
            Intrinsics.checkNotNull(observableSubscribeOn);
            return observableSubscribeOn;
        }
        Observable observableEmpty = Observable.empty();
        Intrinsics.checkNotNull(observableEmpty);
        return observableEmpty;
    }
}
