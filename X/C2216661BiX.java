package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.model.LayoutType;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1BiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216661BiX {
    public Disposable LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final List<C2216661BiX> LIZLLL = new ArrayList();
    public final long LJ;
    public final long LJFF;
    public final String LJI;
    public final IDragonPage LJII;
    public final LayoutType LJIIIIZZ;
    public final ObservableEmitter<IDragonPage> LJIIIZ;
    public final IRedirectProcessor LJIIJ;

    public final boolean LJ() {
        return this.LIZIZ.get();
    }

    public final List<C2216661BiX> LIZLLL() {
        List<C2216661BiX> list;
        synchronized (this.LIZLLL) {
            if (((ArrayList) this.LIZLLL).isEmpty()) {
                list = CollectionsKt__CollectionsKt.emptyList();
            } else {
                list = CollectionsKt___CollectionsKt.toList(this.LIZLLL);
            }
        }
        return list;
    }

    public final void LIZIZ() {
        if (!LJ() && this.LIZIZ.compareAndSet(false, true)) {
            Iterator<T> it = LIZLLL().iterator();
            while (it.hasNext()) {
                ((C2216661BiX) it.next()).LIZIZ();
            }
            ObservableEmitter<IDragonPage> observableEmitter = this.LJIIIZ;
            if (observableEmitter != null && !observableEmitter.isDisposed()) {
                observableEmitter.onComplete();
            }
        }
    }

    public final List<C2216661BiX> LJFF() {
        List<C2216661BiX> list;
        synchronized (this.LIZLLL) {
            if (((ArrayList) this.LIZLLL).isEmpty()) {
                list = CollectionsKt__CollectionsKt.emptyList();
            } else {
                list = CollectionsKt___CollectionsKt.toList(this.LIZLLL);
                ((ArrayList) this.LIZLLL).clear();
            }
        }
        return list;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutTask{cid:");
        sb.append(this.LJI);
        sb.append(", id:");
        sb.append(this.LJ);
        sb.append(", tag:");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(C2216661BiX c2216661BiX) {
        synchronized (this.LIZLLL) {
            ((ArrayList) this.LIZLLL).add(c2216661BiX);
            ((ArrayList) this.LIZLLL).addAll(c2216661BiX.LJFF());
        }
    }

    public final void LIZJ(Throwable th) {
        if (!LJ() && this.LIZIZ.compareAndSet(false, true)) {
            Iterator<T> it = LIZLLL().iterator();
            while (it.hasNext()) {
                ((C2216661BiX) it.next()).LIZJ(th);
            }
            ObservableEmitter<IDragonPage> observableEmitter = this.LJIIIZ;
            if (observableEmitter != null && !observableEmitter.isDisposed()) {
                observableEmitter.onError(th);
            }
        }
    }

    public C2216661BiX(long j, long j2, String str, IDragonPage iDragonPage, LayoutType layoutType, ObservableEmitter observableEmitter, IRedirectProcessor iRedirectProcessor) {
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = str;
        this.LJII = iDragonPage;
        this.LJIIIIZZ = layoutType;
        this.LJIIIZ = observableEmitter;
        this.LJIIJ = iRedirectProcessor;
    }
}
