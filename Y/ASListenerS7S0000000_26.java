package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ASListenerS7S0000000_26 extends RecyclerView.OnScrollListener {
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
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS7S0000000_26(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS7S0000000_26 aSListenerS7S0000000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        KeyboardUtils.dismissKeyboard(recyclerView);
    }

    public static final void onScrollStateChanged$1(ASListenerS7S0000000_26 aSListenerS7S0000000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        KeyboardUtils.dismissKeyboard(recyclerView);
    }

    public static final void onScrollStateChanged$2(ASListenerS7S0000000_26 aSListenerS7S0000000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            recyclerView.invalidateItemDecorations();
        }
    }
}
