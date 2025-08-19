package X;

import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicApi;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.ReplaySubject;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RGM {
    public final RecommendMusicApi LIZ;
    public final RenamedLruCache<String, C0RGI> LIZIZ;
    public Triple<String, ReplaySubject<C0RGI>, ? extends Disposable> LIZJ;
    public Triple<String, ReplaySubject<C0RGI>, ? extends Disposable> LIZLLL;
    public long LJ;

    public final void LIZ() {
        Triple<String, ReplaySubject<C0RGI>, ? extends Disposable> triple = this.LIZJ;
        if (triple != null && !triple.getSecond().hasObservers()) {
            if (!triple.getThird().isDisposed()) {
                triple.getThird().dispose();
                C1G59.LIZLLL(C1DWT.LIZIZ, "RecommendMusicPreloadHelper", "dispose preloading");
            }
            this.LIZJ = null;
        }
    }

    public final void LIZIZ() {
        Triple<String, ReplaySubject<C0RGI>, ? extends Disposable> triple = this.LIZLLL;
        if (triple != null) {
            if (!triple.getThird().isDisposed()) {
                triple.getThird().dispose();
                C1G59.LIZLLL(C1DWT.LIZIZ, "RecommendMusicPreloadHelper", "dispose preloading");
            }
            this.LIZLLL = null;
        }
    }

    public C0RGM(RecommendMusicApi api, RenamedLruCache<String, C0RGI> musicListCache, C0RGI emptyData) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(musicListCache, "musicListCache");
        Intrinsics.checkNotNullParameter(emptyData, "emptyData");
        this.LIZ = api;
        this.LIZIZ = musicListCache;
    }
}
