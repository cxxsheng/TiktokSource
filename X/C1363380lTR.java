package X;

import android.content.Context;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.drawee.backends.pipeline.Fresco;

/* renamed from: X.0lTR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1363380lTR extends RecyclerView.OnScrollListener {
    public final int a;

    public C1363380lTR(Context context) {
        if (context != null) {
            this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            Fresco.getImagePipeline().resume();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        int iAbs = Math.abs(i2);
        if (recyclerView.getScrollState() == 1 && iAbs < this.a) {
            Fresco.getImagePipeline().resume();
            return;
        }
        if (recyclerView.getScrollState() == 1 && iAbs >= this.a) {
            Fresco.getImagePipeline().pause();
        } else {
            if (recyclerView.getScrollState() != 2) {
                return;
            }
            Fresco.getImagePipeline().pause();
        }
    }
}
