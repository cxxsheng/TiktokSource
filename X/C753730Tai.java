package X;

import com.bytedance.wave.core.WaveNode;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753730Tai {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile int LIZJ;
    public AbstractC753760Tal LJ;
    public final LinkedList<AbstractC753760Tal> LIZLLL = new LinkedList<>();
    public final Object LJFF = new Object();

    public final C753750Tak LIZJ() {
        int size;
        int i = this.LIZJ;
        synchronized (this.LJFF) {
            size = i - this.LIZLLL.size();
            if (this.LJ != null) {
                size--;
            }
        }
        return new C753750Tak(this.LIZJ, size);
    }

    public final void LIZ(AbstractC753760Tal task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!this.LIZ) {
            synchronized (this.LIZLLL) {
                this.LIZLLL.add(task);
            }
            return;
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public final void LIZLLL(InterfaceC753770Tam callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LIZ) {
            this.LIZ = true;
            this.LIZJ = this.LIZLLL.size();
            LJ(callback);
            return;
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public final void LJ(InterfaceC753770Tam interfaceC753770Tam) {
        AbstractC753760Tal abstractC753760TalPoll;
        if (this.LIZIZ) {
            return;
        }
        synchronized (this.LJFF) {
            abstractC753760TalPoll = this.LIZLLL.poll();
            this.LJ = abstractC753760TalPoll;
        }
        if (abstractC753760TalPoll == null) {
            interfaceC753770Tam.onSuccess();
        } else {
            abstractC753760TalPoll.LIZIZ(new C753740Taj(interfaceC753770Tam, abstractC753760TalPoll, System.currentTimeMillis(), this));
        }
    }

    public final void LIZIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = true;
        synchronized (this.LJFF) {
            try {
                AbstractC753760Tal abstractC753760Tal = this.LJ;
                if (abstractC753760Tal != null) {
                    abstractC753760Tal.LIZ(cause, callback);
                }
            } finally {
                this.LJ = null;
            }
        }
    }
}
