package X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.drawee.backends.pipeline.Fresco;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lO3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360040lO3 extends RecyclerView.OnScrollListener {
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            if (i == 2) {
                Fresco.getImagePipeline().resume();
                return;
            }
            return;
        }
        Fresco.getImagePipeline().resume();
    }
}
