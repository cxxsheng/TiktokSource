package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.annie.util.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1438710nQw {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public View LIZJ;

    public abstract View LIZIZ();

    public View LIZ() {
        View viewLIZIZ = LIZIZ();
        this.LIZIZ.addView(viewLIZIZ);
        this.LIZJ = viewLIZIZ;
        return viewLIZIZ;
    }

    public void LIZJ() {
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0nQv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZIZ.getVisibility() != 8) {
                    this.a.LIZIZ.setVisibility(8);
                }
            }
        });
    }

    public void LIZLLL() {
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0nQx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZIZ.getVisibility() != 0) {
                    this.a.LIZIZ.setVisibility(0);
                }
            }
        });
    }

    public AbstractC1438710nQw(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = context;
        this.LIZIZ = parent;
    }
}
