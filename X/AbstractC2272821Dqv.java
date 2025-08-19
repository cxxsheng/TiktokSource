package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2272821Dqv<R> extends AbstractRunnableC2272891Dr2<R> implements InterfaceRunnableC2272951Dr8 {
    public CallbackRunnable _d_p;
    public volatile int h;
    public volatile boolean i;
    public volatile boolean j;

    public abstract int LJII();

    public int getPriority() {
        return 0;
    }

    public int getTaskType() {
        return 1;
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final int LIZJ() {
        return LJII();
    }

    @Override // X.InterfaceRunnableC2272951Dr8
    public final void Gg() {
        if (this.h == 1) {
            this.j = true;
        } else {
            this.h = 4;
            onRelease();
        }
    }

    public final boolean LJIIIIZZ() {
        if (!this.i && !this.j) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceRunnableC2272951Dr8
    public final void cancelTask() {
        if (this.h == 0) {
            this.h = 3;
        } else {
            if (this.h != 1) {
                return;
            }
            this.i = true;
        }
    }

    public AbstractC2272821Dqv() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("summer:");
        sb.append(LJII());
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        this.g = strRelease;
    }

    @Override // X.InterfaceRunnableC2272951Dr8
    public final void IS() {
        if (this.h == 0) {
            this.h = 1;
            run();
            this.h = 2;
            if (this.i) {
                this.i = false;
                this.h = 3;
            }
            if (this.j) {
                this.j = false;
                this.h = 4;
                onRelease();
            }
        }
    }
}
