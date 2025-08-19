package X;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bytedance.live.photoviewer.transition.TransitionLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Wc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC831000Wc3<T extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<T> {
    public boolean a;
    public Rect b;
    public InterfaceC832290We8 c;
    public final ArrayList<InterfaceC832290We8> d = new ArrayList<>();

    public void LLLLIL(Configuration configuration) {
    }

    public void onDestroy() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(T t2) {
        super.onViewDetachedFromWindow(t2);
        Iterator<InterfaceC832290We8> it = this.d.iterator();
        while (it.hasNext()) {
            InterfaceC832290We8 next = it.next();
            View view = t2.itemView;
            if (view != null) {
                ((TransitionLayout) view).LIZJ(next);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.transition.TransitionLayout");
            }
        }
        InterfaceC832290We8 interfaceC832290We8 = this.c;
        if (interfaceC832290We8 != null) {
            View view2 = t2.itemView;
            if (view2 != null) {
                ((TransitionLayout) view2).LIZJ(interfaceC832290We8);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.transition.TransitionLayout");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(T t2) {
        super.onViewAttachedToWindow(t2);
        if (this.a) {
            this.a = false;
            View view = t2.itemView;
            if (view != null) {
                final TransitionLayout transitionLayout = (TransitionLayout) view;
                final Rect rect = this.b;
                if (rect == null) {
                    Intrinsics.throwNpe();
                }
                if (!transitionLayout.i.isRunning()) {
                    TimonTransmit.android_view_View_post(transitionLayout, new Runnable() { // from class: X.0Wc4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TransitionLayout transitionLayout2 = transitionLayout;
                            transitionLayout2.k = 0;
                            transitionLayout2.a = rect;
                            transitionLayout2.i.start();
                        }
                    });
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.transition.TransitionLayout");
            }
        }
        Iterator<InterfaceC832290We8> it = this.d.iterator();
        while (it.hasNext()) {
            InterfaceC832290We8 next = it.next();
            View view2 = t2.itemView;
            if (view2 != null) {
                ((TransitionLayout) view2).LIZ(next);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.transition.TransitionLayout");
            }
        }
        InterfaceC832290We8 interfaceC832290We8 = this.c;
        if (interfaceC832290We8 != null) {
            View view3 = t2.itemView;
            if (view3 != null) {
                ((TransitionLayout) view3).LIZ(interfaceC832290We8);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.transition.TransitionLayout");
        }
    }
}
