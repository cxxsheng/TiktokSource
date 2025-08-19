package X;

import Y.AConsumerS119S0100000_32;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livesdk.interactivity.pin.ui.HighlightViewPager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595440rVj {
    public final ViewPager LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public Disposable LJ;

    public final void LIZ() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
        this.LJ = Observable.interval(this.LIZIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS132S0101000_32(this, 0, 18), 361));
    }

    public C1595440rVj(HighlightViewPager viewPager, long j) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.LIZ = viewPager;
        this.LIZIZ = j;
        this.LIZJ = false;
        this.LIZLLL = true;
    }
}
