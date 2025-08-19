package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractRunnableC20270014Cx implements Runnable {
    public CallbackRunnable _d_p;
    public final int a;
    public C20269314Cq b;

    public abstract void LIZIZ();

    public final C20269314Cq LIZ() {
        C20269314Cq c20269314Cq = this.b;
        if (c20269314Cq != null) {
            return c20269314Cq;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playerTaskExecutor");
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LIZIZ();
        LIZ().LIZLLL(this);
    }

    public final String LIZJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTask");
        sb.append(hashCode());
        sb.append(" type = ");
        int i = this.a;
        if (i != 10) {
            switch (i) {
                case -1:
                    str = "init_task";
                    break;
                case 0:
                    str = "play_task";
                    break;
                case 1:
                    str = "pause_task";
                    break;
                case 2:
                    str = "stop_task";
                    break;
                case 3:
                    str = "release_task";
                    break;
                case 4:
                    str = "set_url_task";
                    break;
                case 5:
                    str = "complete_task";
                    break;
                case 6:
                    str = "error_task";
                    break;
                case 7:
                    str = "seek_task";
                    break;
                default:
                    str = "";
                    break;
            }
        } else {
            str = "set_surface_task";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public AbstractRunnableC20270014Cx(int i) {
        this.a = i;
    }
}
