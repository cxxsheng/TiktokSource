package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.149q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202615149q extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final View a;
    public final ArrayList<String> b;
    public final Map<String, Integer> c;
    public C202614149p d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C202615149q(C1363850lUC view, ArrayList watchedVideoList, Map awemeSourceTypeData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(watchedVideoList, "watchedVideoList");
        Intrinsics.checkNotNullParameter(awemeSourceTypeData, "awemeSourceTypeData");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new C1363850lUC(context));
        this.a = view;
        this.b = watchedVideoList;
        this.c = awemeSourceTypeData;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.setTag("need_decoration");
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.149o
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                String str;
                String str2;
                Integer numValueOf;
                String str3;
                Integer num;
                String str4;
                Intrinsics.checkNotNullParameter(v, "v");
                C202615149q c202615149q = this.a;
                ArrayList<String> arrayList = c202615149q.b;
                C202614149p c202614149p = c202615149q.d;
                Integer num2 = null;
                if (c202614149p != null) {
                    str = c202614149p.LIZ;
                } else {
                    str = null;
                }
                if (!CollectionsKt___CollectionsKt.contains(arrayList, str)) {
                    C202614149p c202614149p2 = c202615149q.d;
                    if (c202614149p2 != null && (str4 = c202614149p2.LIZ) != null) {
                        c202615149q.b.add(str4);
                    }
                    Context context2 = c202615149q.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C202614149p c202614149p3 = c202615149q.d;
                    int adapterPosition = c202615149q.getAdapterPosition() + 1;
                    C202610149l c202610149l = new C202610149l("kol_video_show");
                    if (c202614149p3 != null) {
                        str2 = c202614149p3.LIZ;
                    } else {
                        str2 = null;
                    }
                    c202610149l.LJ = str2;
                    if (c202614149p3 != null) {
                        numValueOf = Integer.valueOf(c202614149p3.LIZIZ);
                    } else {
                        numValueOf = null;
                    }
                    c202610149l.LJFF = numValueOf;
                    if (c202614149p3 != null) {
                        str3 = c202614149p3.LJIIIZ;
                    } else {
                        str3 = null;
                    }
                    c202610149l.LJII = str3;
                    c202610149l.LJI = Integer.valueOf(adapterPosition);
                    if (c202614149p3 != null) {
                        num = c202614149p3.LJIIJ;
                    } else {
                        num = null;
                    }
                    c202610149l.LJIIIIZZ = num;
                    c202610149l.LJIIIZ = "kol_video_page";
                    if (c202614149p3 != null) {
                        num2 = c202614149p3.LJIIJ;
                    }
                    C1067640dmR.LIZIZ(c202610149l, context2, num2);
                }
            }
        });
    }
}
