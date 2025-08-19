package X;

import Y.AConsumerS112S0100000_25;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.pendant_base.presenter.CountTimePresenter$startEnhanceTimer$1;
import com.ss.android.ugc.pendant_base.presenter.CountTimePresenter$startTimer$1;
import com.ss.android.ugc.pendant_base.presenter.exp.PendantProgressOptExp;
import com.ss.android.ugc.pendant_base.presenter.exp.PendantUpdatePeriodExp;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S1100100_25;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0fRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131790fRu {
    public Disposable LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public Disposable LJIIIIZZ;
    public long LJIIIZ;
    public final List<InterfaceC1102320egN> LIZ = new ArrayList();
    public long LJ = 20000;
    public float LJFF = 1.0f;
    public String LJI = "";
    public final List<InterfaceC1131990fSE> LJII = new ArrayList();
    public final long LJIIJ = 5000;

    public final void LIZJ() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1102320egN) it.next()).fX0();
        }
    }

    public static void LIZIZ(C1131790fRu c1131790fRu) {
        synchronized (c1131790fRu) {
            long jIntValue = ((Number) PendantUpdatePeriodExp.LIZ.getValue()).intValue();
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = ((Number) PendantProgressOptExp.LIZ.getValue()).intValue();
            if (c1131790fRu.LIZIZ == null) {
                c1131790fRu.LIZIZ = Observable.interval(jIntValue, TimeUnit.MILLISECONDS).filter(new C1131900fS5((CountTimePresenter$startTimer$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.pendant_base.presenter.CountTimePresenter$startTimer$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                        Long it = l;
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                    }
                })).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(jIntValue, c1131790fRu, intRef, 10), 167), new AConsumerS112S0100000_25(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.pendant_base.presenter.CountTimePresenter$startTimer$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("e=");
                        sb.append(th2.getMessage());
                        ALog.e("CountTimePresenter", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("e=");
                        sb2.append(th2.getStackTrace());
                        Log.e("CountTimePresenter", StringBuilderCache.release(sb2));
                        return Unit.INSTANCE;
                    }
                }, 167));
            }
        }
    }

    public final synchronized void LIZ(long j, String videoTag) {
        Intrinsics.checkNotNullParameter(videoTag, "videoTag");
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = Observable.interval(j, TimeUnit.MILLISECONDS).filter(new C1131900fS5((CountTimePresenter$startEnhanceTimer$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.pendant_base.presenter.CountTimePresenter$startEnhanceTimer$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            })).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS19S1100100_25(this, j, videoTag, 6), 167));
        }
    }
}
