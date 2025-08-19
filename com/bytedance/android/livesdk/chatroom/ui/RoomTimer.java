package com.bytedance.android.livesdk.chatroom.ui;

import X.C1743106lO;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomTimer {
    public final long LIZ;
    public final long LIZIZ;
    public Disposable LIZJ;
    public final List<C1743106lO> LIZLLL = new ArrayList();
    public boolean LJ;

    public interface Listener {
        String getTag();

        boolean onTick(long j, long j2, int i);
    }

    public final void destroy() {
        LIZ();
    }

    public final void LIZ() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = null;
        ((ArrayList) this.LIZLLL).clear();
        this.LJ = true;
    }

    public final void removeListener(Listener listener) {
        C1743106lO next;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJ) {
            return;
        }
        Iterator<C1743106lO> it = this.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, listener.getTag())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1743106lO c1743106lO = next;
        if (c1743106lO != null) {
            c1743106lO.LIZJ = null;
        }
    }

    public final void addListener(Listener listener) {
        Object next;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJ) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(((C1743106lO) next).LIZ, listener.getTag()));
        C1743106lO c1743106lO = (C1743106lO) next;
        if (c1743106lO == null) {
            ((ArrayList) this.LIZLLL).add(new C1743106lO(listener.getTag(), listener));
        } else {
            c1743106lO.LIZJ = listener;
        }
        if (!this.LJ && this.LIZJ == null) {
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            long j = this.LIZIZ;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            observableCompat.getClass();
            ObservableCompat.LIZ(0L, j, timeUnit).take(this.LIZ).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: X.06lN
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    this.a.LIZ();
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.LIZJ = d;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("timer error: ");
                    sb.append(e.getMessage());
                    ALogger.e("RoomTimer", StringBuilderCache.release(sb));
                    this.a.LIZ();
                }

                @Override // io.reactivex.Observer
                public final void onNext(Long l) {
                    long jLongValue = l.longValue();
                    RoomTimer roomTimer = this.a;
                    Iterator it2 = ((ArrayList) roomTimer.LIZLLL).iterator();
                    while (it2.hasNext()) {
                        C1743106lO c1743106lO2 = (C1743106lO) it2.next();
                        RoomTimer.Listener listener2 = c1743106lO2.LIZJ;
                        if (listener2 != null && listener2.onTick(jLongValue, roomTimer.LIZIZ, c1743106lO2.LIZIZ)) {
                            c1743106lO2.LIZIZ++;
                        }
                    }
                }
            });
        }
    }

    public RoomTimer(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
