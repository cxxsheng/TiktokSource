package X;

import androidx.recyclerview.widget.GridLayoutManager;
import com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.15T9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15T9 extends GridLayoutManager.SpanSizeLookup {
    public final /* synthetic */ CommentAdapter LIZ;
    public final /* synthetic */ boolean LIZIZ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        if (C359210Dvw.LIZ() || i == 0) {
            return 3;
        }
        if (((ArrayList) this.LIZ.x).size() > 1 && (CollectionsKt___CollectionsKt.getOrNull(this.LIZ.x, i) instanceof C20565815Sr)) {
            return 3;
        }
        if (this.LIZ.isShowFooter() && i == this.LIZ.getBasicItemCount()) {
            return 3;
        }
        if ((i >= 0 && i < ((ArrayList) this.LIZ.x).size() && (((ArrayList) this.LIZ.x).get(i) instanceof C15SS)) || !this.LIZIZ) {
            return 3;
        }
        return 1;
    }

    public C15T9(CommentAdapter commentAdapter, boolean z) {
        this.LIZ = commentAdapter;
        this.LIZIZ = z;
    }
}
