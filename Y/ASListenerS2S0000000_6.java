package Y;

import X.C293600BVz;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ASListenerS2S0000000_6 extends RecyclerView.OnScrollListener {
    public final int $t;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (2 - this.$t != 0) {
            super.onScrolled(recyclerView, i, i2);
        } else {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        }
    }

    public ASListenerS2S0000000_6(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS2S0000000_6 aSListenerS2S0000000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C293600BVz.LIZ(recyclerView);
    }

    public static final void onScrollStateChanged$3(ASListenerS2S0000000_6 aSListenerS2S0000000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        KeyboardUtils.dismissKeyboard(recyclerView);
    }

    public static final void onScrollStateChanged$1(ASListenerS2S0000000_6 aSListenerS2S0000000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(false);
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS2S0000000_6 aSListenerS2S0000000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(false);
        }
    }
}
