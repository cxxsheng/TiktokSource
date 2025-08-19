package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ASListenerS3S0000000_8 extends RecyclerView.OnScrollListener {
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
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS3S0000000_8(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS3S0000000_8 aSListenerS3S0000000_8, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            KeyboardUtils.dismissKeyboard(recyclerView);
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS3S0000000_8 aSListenerS3S0000000_8, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            KeyboardUtils.dismissKeyboard(recyclerView);
        }
    }
}
