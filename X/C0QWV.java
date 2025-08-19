package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.template.TouchCallbackImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWV, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QWV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LifecycleOwner lifeCycleOwner, RecyclerView recyclerView, C0QWI handler) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(handler, "handler");
        new ItemTouchHelper(new TouchCallbackImpl(lifeCycleOwner, recyclerView, handler)).attachToRecyclerView(recyclerView);
    }
}
