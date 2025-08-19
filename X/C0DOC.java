package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.searchsimilar.model.ProductFrame;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DOC extends RecyclerView.ViewHolder {
    public final Set<String> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DOC(C0DOA view, Set<String> watchList) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(watchList, "watchList");
        this.a = watchList;
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0DOB
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                C0DOA c0doa;
                String id;
                String id2;
                String id3;
                String strValueOf;
                Intrinsics.checkNotNullParameter(v, "v");
                C0DOC c0doc = this.a;
                View view2 = c0doc.itemView;
                String str = null;
                if ((view2 instanceof C0DOA) && (c0doa = (C0DOA) view2) != null) {
                    Set<String> watchList2 = c0doc.a;
                    Intrinsics.checkNotNullParameter(watchList2, "watchList");
                    ProductFrame productFrame = c0doa.f;
                    if (productFrame != null) {
                        id = productFrame.getId();
                    } else {
                        id = null;
                    }
                    if (!watchList2.contains(id)) {
                        ProductFrame productFrame2 = c0doa.f;
                        if (productFrame2 != null) {
                            id2 = productFrame2.getId();
                        } else {
                            id2 = null;
                        }
                        watchList2.add(id2);
                        Context context = c0doa.getContext();
                        ProductFrame productFrame3 = c0doa.f;
                        if (productFrame3 != null) {
                            id3 = productFrame3.getId();
                        } else {
                            id3 = null;
                        }
                        Integer num = c0doa.g;
                        if (num != null) {
                            strValueOf = String.valueOf(num.intValue() + 1);
                        } else {
                            strValueOf = null;
                        }
                        SimilarProductVM similarProductVM = c0doa.h;
                        C0DOD c0dod = new C0DOD("similar_product_show");
                        c0dod.a = id3;
                        c0dod.b = strValueOf;
                        if (similarProductVM != null) {
                            str = similarProductVM.l;
                        }
                        c0dod.c = str;
                        C0DKI.LIZ(c0dod, context);
                    }
                }
            }
        });
    }
}
