package X;

import Y.AConsumerS127S0100000_40;
import android.util.LruCache;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.preload.LyricPreloadManager;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS121S1200000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.14Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20274714Es<NECINFO, OUTPUT> {
    public final Map<String, Disposable> LIZ = new ConcurrentHashMap();
    public final LruCache<String, OUTPUT> LIZIZ = new LruCache<>(10);
    public final CompositeDisposable LIZJ = new CompositeDisposable();

    public abstract String LIZ(C20274514Eq c20274514Eq);

    public abstract String LIZIZ();

    public abstract Observable LIZLLL(C20274514Eq c20274514Eq);

    public AbstractC20274714Es(int i) {
    }

    public final void LIZJ(C20274514Eq c20274514Eq) {
        final String strLIZ = LIZ(c20274514Eq);
        if (((ConcurrentHashMap) this.LIZ).get(strLIZ) == null) {
            Observable observableLIZLLL = LIZLLL(c20274514Eq);
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io(...)");
            final LyricPreloadManager lyricPreloadManager = (LyricPreloadManager) this;
            this.LIZJ.add(observableLIZLLL.subscribeOn(schedulerIo).doFinally(new Action() { // from class: X.14Et
                @Override // io.reactivex.functions.Action
                public final void run() throws JSONException {
                    Disposable disposable = (Disposable) ((ConcurrentHashMap) lyricPreloadManager.LIZ).remove(strLIZ);
                    if (disposable != null) {
                        lyricPreloadManager.LIZJ.remove(disposable);
                    }
                    if (((ConcurrentHashMap) lyricPreloadManager.LIZ).isEmpty()) {
                        C20275014Ev.LIZIZ.LJ(lyricPreloadManager.LIZIZ(), "All preload tasks executed");
                    }
                }
            }).doOnSubscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS121S1200000_40((AbstractC20274714Es) this, (AbstractC20274714Es<Object, Object>) strLIZ, (String) c20274514Eq, (Object) 0), 41)).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS165S1100000_40((AbstractC20274714Es) this, (AbstractC20274714Es<Object, Object>) strLIZ, (String) 17), 41), new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40((AbstractC20274714Es) this, (AbstractC20274714Es<Object, Object>) c20274514Eq, (Object) 16), 41)));
        }
    }
}
