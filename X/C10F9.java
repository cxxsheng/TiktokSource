package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10F9, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10F9<Item> extends RecyclerView.ViewHolder {
    public final C2180481AFf<Item, ?, ?> a;
    public final C784050UiW b;

    public void h2(C10FP c10fp) {
        if (c10fp instanceof C10FM) {
            C784050UiW c784050UiW = this.b;
            c784050UiW.getClass();
            c784050UiW.LIZ(0);
            return;
        }
        if (c10fp instanceof C10FN) {
            C784050UiW c784050UiW2 = this.b;
            c784050UiW2.getClass();
            c784050UiW2.LIZ(3);
        } else if (c10fp instanceof C10FO) {
            C784050UiW c784050UiW3 = this.b;
            c784050UiW3.getClass();
            c784050UiW3.LIZ(2);
        } else {
            if (c10fp instanceof C10FL) {
                C784050UiW c784050UiW4 = this.b;
                c784050UiW4.getClass();
                c784050UiW4.LIZ(1);
                return;
            }
            this.b.LIZ.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10F9(View view, C2180481AFf<Item, ?, ?> manager) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = manager;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.b = new C784050UiW(itemView);
    }
}
