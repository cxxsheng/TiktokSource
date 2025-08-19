package X;

import android.app.Activity;
import android.os.Build;
import android.view.WindowManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.13o9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class RunnableC20163013o9 implements Runnable {
    public CallbackRunnable _d_p;
    public WeakReference<Activity> a;
    public WeakReference<Activity> b;
    public int c;
    public int d = -1;

    @Override // java.lang.Runnable
    public final void run() {
        if (Build.VERSION.SDK_INT <= 23) {
            C1282260jMb.LIZ("BaseProcessor", "not setDisplayModeFrameRate version less than M");
            return;
        }
        WeakReference<Activity> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            try {
                WeakReference<Activity> weakReference2 = this.b;
                if (weakReference2 != null && weakReference2.get() != null && this.a.get() == this.b.get() && this.c == this.d) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("already do SetWindowRunnable,activity:");
                    sb.append(this.a.get().getClass().getSimpleName());
                    sb.append(",modeId:");
                    sb.append(this.c);
                    C1282260jMb.LIZ("BaseProcessor", StringBuilderCache.release(sb));
                    return;
                }
                WindowManager.LayoutParams attributes = this.a.get().getWindow().getAttributes();
                attributes.preferredDisplayModeId = 0;
                this.a.get().getWindow().setAttributes(attributes);
                this.b = this.a;
                this.d = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("do SetWindowRunnable,activity:");
                sb2.append(this.a.get().getClass().getSimpleName());
                sb2.append(",modeId:");
                sb2.append(this.c);
                C1282260jMb.LIZ("BaseProcessor", StringBuilderCache.release(sb2));
                return;
            } catch (Exception e) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("do SetWindowRunnable exception:");
                sb3.append(e.getMessage());
                C1282260jMb.LIZIZ("BaseProcessor", StringBuilderCache.release(sb3));
                return;
            }
        }
        C1282260jMb.LIZIZ("BaseProcessor", "do SetWindowRunnable activity null");
    }

    public RunnableC20163013o9(WeakReference weakReference, int i) {
        this.a = weakReference;
        this.c = i;
    }
}
