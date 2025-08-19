package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301250Bke {
    public InterfaceC301270Bkg LIZ;
    public RecyclerView LIZIZ;
    public final HashSet<String> LIZJ = new HashSet<>();

    public C301250Bke() {
        new ConcurrentHashMap();
    }

    public final void LIZ(RecyclerView recyclerView, InterfaceC301270Bkg interfaceC301270Bkg) {
        RecyclerView recyclerView2;
        this.LIZ = interfaceC301270Bkg;
        this.LIZIZ = recyclerView;
        if (recyclerView != null && recyclerView.getVisibility() == 0 && (recyclerView2 = this.LIZIZ) != null) {
            recyclerView2.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0Bkf
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewAttachedToWindow(View view) {
                    int childLayoutPosition;
                    String strLIZ;
                    InterfaceC301270Bkg interfaceC301270Bkg2;
                    Intrinsics.checkNotNullParameter(view, "view");
                    RecyclerView recyclerView3 = this.a.LIZIZ;
                    if (recyclerView3 != null) {
                        childLayoutPosition = recyclerView3.getChildLayoutPosition(view);
                    } else {
                        childLayoutPosition = -1;
                    }
                    InterfaceC301270Bkg interfaceC301270Bkg3 = this.a.LIZ;
                    if (interfaceC301270Bkg3 != null && (strLIZ = interfaceC301270Bkg3.LIZ(childLayoutPosition)) != null && strLIZ.length() != 0 && this.a.LIZJ.add(strLIZ) && (interfaceC301270Bkg2 = this.a.LIZ) != null) {
                        interfaceC301270Bkg2.LIZIZ();
                    }
                }
            });
        }
    }
}
