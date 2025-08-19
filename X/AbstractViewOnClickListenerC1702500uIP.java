package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uIP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractViewOnClickListenerC1702500uIP<T> extends AbstractC1007270cD4 implements View.OnClickListener, View.OnLongClickListener {
    public long a;

    public abstract void bind(T t2, int i, List<Object> list);

    public void onAttachedToWindow() {
    }

    public void onClick(View v) {
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public void onDetachedFromWindow() {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return false;
    }

    public void unbind() {
    }

    public final Activity h2() {
        Context context;
        View view = this.itemView;
        do {
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            if (context instanceof Activity) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                return (Activity) context2;
            }
            if (view == null) {
                break;
            }
            if (view.getParent() != null) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            }
        } while (view != null);
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractViewOnClickListenerC1702500uIP(final View v) {
        new RecyclerView.ViewHolder(v) { // from class: X.0cD4
            @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
            public final void resetInternal() {
                super.resetInternal();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
            public final boolean isAttachedToTransitionOverlay() {
                return super.isAttachedToTransitionOverlay();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(v);
                Intrinsics.checkNotNullParameter(v, "itemView");
            }
        };
        Intrinsics.checkNotNullParameter(v, "v");
    }
}
