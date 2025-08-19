package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.TetrisLogEnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AK8, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AK8<T> extends MutableLiveData<T> {
    public int a = -1;
    public final List<C1AK8<T>.a<T>> b = Collections.synchronizedList(new ArrayList());

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observeForever(observer, true);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(T t2) {
        this.a++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setValue:");
        sb.append(t2);
        sb.append(", mLatestVersion: ");
        sb.append(this.a);
        sb.append(", hasActiveObservers:");
        sb.append(hasActiveObservers());
        C1AKA.LIZ("Tetris-NextLiveData", StringBuilderCache.release(sb));
        super.setValue(t2);
    }

    /* renamed from: X.1AK8$a */
    public final class a<T> implements Observer<T> {
        public final int a;
        public final Observer<T> b;
        public final boolean c;
        public final /* synthetic */ C1AK8<T> d;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(T t2) {
            if (!this.c && this.a >= this.d.a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onChanged failed, initVersion: ");
                sb.append(this.a);
                sb.append(", mLatestVersion: ");
                sb.append(this.d.a);
                sb.append(", notifyWhenObserve:");
                sb.append(this.c);
                String strRelease = StringBuilderCache.release(sb);
                if (TetrisLogEnable.LIZ()) {
                    ALog.e("Tetris-NextObserver", strRelease);
                    return;
                }
                return;
            }
            if (!this.d.hasActiveObservers()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onChanged, initVersion: ");
                sb2.append(this.a);
                sb2.append(", mLatestVersion: ");
                sb2.append(this.d.a);
                sb2.append(", value:");
                sb2.append(t2);
                String strRelease2 = StringBuilderCache.release(sb2);
                if (TetrisLogEnable.LIZ()) {
                    ALog.w("Tetris-NextObserver", strRelease2);
                }
            }
            this.b.onChanged(t2);
        }

        public a(C1AK8 c1ak8, int i, Observer<T> originObserver, boolean z) {
            Intrinsics.checkNotNullParameter(originObserver, "originObserver");
            this.d = c1ak8;
            this.a = i;
            this.b = originObserver;
            this.c = z;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        T next;
        Intrinsics.checkNotNullParameter(observer, "observer");
        List<C1AK8<T>.a<T>> nextObservers = this.b;
        Intrinsics.checkNotNullExpressionValue(nextObservers, "nextObservers");
        Iterator<T> it = nextObservers.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((a) next).b, observer)) {
                    break;
                }
            } else {
                next = (T) null;
                break;
            }
        }
        a aVar = next;
        if (aVar != null) {
            this.b.remove(aVar);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeObserver:");
            sb.append(getValue());
            sb.append(", observer:");
            sb.append(observer.hashCode());
            C1AKA.LIZ("Tetris-NextLiveData", StringBuilderCache.release(sb));
            super.removeObserver(aVar);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        observe(owner, observer, true);
    }

    public static boolean LIZ(List list, Observer observer) {
        for (T t2 : list) {
            if (Intrinsics.areEqual(((a) t2).b, observer)) {
                if (t2 != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void observeForever(Observer<? super T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        List<C1AK8<T>.a<T>> nextObservers = this.b;
        Intrinsics.checkNotNullExpressionValue(nextObservers, "nextObservers");
        if (!LIZ(nextObservers, observer)) {
            C1AK8<T>.a<T> aVar = new a<>(this, this.a, observer, z);
            this.b.add(aVar);
            super.observeForever(aVar);
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    public final synchronized void observe(LifecycleOwner owner, Observer<? super T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        List<C1AK8<T>.a<T>> nextObservers = this.b;
        Intrinsics.checkNotNullExpressionValue(nextObservers, "nextObservers");
        if (!LIZ(nextObservers, observer)) {
            C1AK8<T>.a<T> aVar = new a<>(this, this.a, observer, z);
            this.b.add(aVar);
            super.observe(owner, aVar);
        } else {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
    }
}
