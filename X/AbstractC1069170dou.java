package X;

import android.text.style.ClickableSpan;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1069170dou extends ClickableSpan {
    public final WeakReference<View> a;
    public final Function0<Unit> b;
    public boolean c;
    public final RunnableC1069180dov d;

    public AbstractC1069170dou() {
        this(null, null);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LIZ(int i) {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        if (i != 0) {
            if (i != 1 && i != 3) {
                return;
            }
            this.c = false;
            WeakReference<View> weakReference = this.a;
            if (weakReference != null && (view5 = weakReference.get()) != null) {
                TimonTransmit.android_view_View_removeCallbacks(view5, this.d);
            }
            WeakReference<View> weakReference2 = this.a;
            if (weakReference2 == null || (view4 = weakReference2.get()) == null) {
                return;
            }
            view4.invalidate();
            return;
        }
        this.c = true;
        WeakReference<View> weakReference3 = this.a;
        if (weakReference3 != null && (view3 = weakReference3.get()) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view3, this.d);
        }
        WeakReference<View> weakReference4 = this.a;
        if (weakReference4 != null && (view2 = weakReference4.get()) != null) {
            TimonTransmit.android_view_View_postDelayed(view2, this.d, 500L);
        }
        WeakReference<View> weakReference5 = this.a;
        if (weakReference5 == null || (view = weakReference5.get()) == null) {
            return;
        }
        view.invalidate();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0dov] */
    public AbstractC1069170dou(WeakReference<View> weakReference, Function0<Unit> function0) {
        this.a = weakReference;
        this.b = function0;
        this.d = new Runnable() { // from class: X.0dov
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                AbstractC1069170dou abstractC1069170dou = this.a;
                abstractC1069170dou.c = false;
                WeakReference<View> weakReference2 = abstractC1069170dou.a;
                if (weakReference2 != null && (view = weakReference2.get()) != null) {
                    view.invalidate();
                }
            }
        };
    }
}
