package X;

import android.widget.LinearLayout;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E11, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E11 {
    public final OrderListLinkedScrollView LIZ;
    public final LinearLayout LIZIZ;
    public final int[] LIZJ;

    public C0E11(OrderListLinkedScrollView linkedScrollView, LinearLayout stickyContainer) {
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        Intrinsics.checkNotNullParameter(stickyContainer, "stickyContainer");
        this.LIZ = linkedScrollView;
        this.LIZIZ = stickyContainer;
        this.LIZJ = new int[2];
        new WeakReference(null);
    }
}
