package X;

import Y.AConsumerS138S0100000_51;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.webp.WebpAnimatedWidget;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347261Gnh implements InterfaceC2347251Gng {
    public final long LIZ;
    public final long LIZIZ;
    public final InterfaceC2347241Gnf LIZJ;
    public final CompositeDisposable LIZLLL;
    public Function2<? super InterfaceC2347251Gng, ? super Boolean, Unit> LJ;
    public final boolean LJFF;

    @Override // X.InterfaceC2347251Gng
    public final void stop() {
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC2347251Gng
    public final void release() {
        this.LJ = null;
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC2347251Gng
    public final void start() {
        WebpAnimatedWidget webpAnimatedWidget;
        if (this.LIZLLL.size() == 0) {
            long j = this.LIZ;
            long j2 = this.LIZIZ;
            InterfaceC2347241Gnf interfaceC2347241Gnf = this.LIZJ;
            if ((interfaceC2347241Gnf instanceof WebpAnimatedWidget) && (webpAnimatedWidget = (WebpAnimatedWidget) interfaceC2347241Gnf) != null && webpAnimatedWidget.l) {
                j = j2;
            }
            Disposable disposableSubscribe = C1630880sQt.LIZ(j, j2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 118), 21));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LIZLLL.add(disposableSubscribe);
            System.currentTimeMillis();
        }
    }

    public C2347261Gnh(WebpAnimatedWidget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = 0L;
        this.LIZIZ = 10L;
        this.LIZJ = target;
        this.LIZLLL = new CompositeDisposable();
        this.LJFF = true;
    }
}
