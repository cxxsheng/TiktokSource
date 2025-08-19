package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent;
import com.ss.android.ugc.aweme.rvtrack.TrackNodeContainer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08F8, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08F8 {
    public static final AbstractC20793016Ib LIZ(BaseRelatedVideoEvent baseRelatedVideoEvent, View view) {
        Intrinsics.checkNotNullParameter(baseRelatedVideoEvent, "<this>");
        if (view == null) {
            return baseRelatedVideoEvent;
        }
        baseRelatedVideoEvent.appendExtraParams(C08F6.LIZ(view.getContext()).Yk1(view));
        return baseRelatedVideoEvent;
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, View view) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (view == null) {
            return;
        }
        for (Map.Entry<String, String> entry : C08F6.LIZ(view.getContext()).Yk1(view).entrySet()) {
            eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
        }
    }

    public static final void LIZJ(View view, AbstractC2202408dH abstractC2202408dH) {
        Context context;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        TrackNodeContainer trackNodeContainerLIZ = C08F6.LIZ(context);
        trackNodeContainerLIZ.getClass();
        if (view != null) {
            trackNodeContainerLIZ.a.put(Integer.valueOf(view.hashCode()), abstractC2202408dH);
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.08F7
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    C08F6.LIZ(v.getContext()).a.remove(Integer.valueOf(v.hashCode()));
                }
            });
        }
    }
}
