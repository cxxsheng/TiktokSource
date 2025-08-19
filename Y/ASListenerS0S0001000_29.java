package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.drawee.backends.pipeline.Fresco;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ASListenerS0S0001000_29 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i0 = -1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS0S0001000_29(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0001000_29 aSListenerS0S0001000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Fresco.getImagePipeline().pause();
                }
            } else if (aSListenerS0S0001000_29.i0 == 2) {
                Fresco.getImagePipeline().pause();
            } else if (Fresco.getImagePipeline().isPaused()) {
                Fresco.getImagePipeline().resume();
            }
        } else if (Fresco.getImagePipeline().isPaused()) {
            Fresco.getImagePipeline().resume();
        }
        aSListenerS0S0001000_29.i0 = i;
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0001000_29 aSListenerS0S0001000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Fresco.getImagePipeline().pause();
                }
            } else if (aSListenerS0S0001000_29.i0 == 2) {
                Fresco.getImagePipeline().pause();
            } else if (Fresco.getImagePipeline().isPaused()) {
                Fresco.getImagePipeline().resume();
            }
        } else if (Fresco.getImagePipeline().isPaused()) {
            Fresco.getImagePipeline().resume();
        }
        aSListenerS0S0001000_29.i0 = i;
    }
}
