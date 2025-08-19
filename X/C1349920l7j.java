package X;

import android.util.SparseBooleanArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349920l7j implements InterfaceC1349900l7h {
    public final InterfaceC1349930l7k LIZ;
    public InterfaceC1349940l7l LIZIZ;
    public final SparseBooleanArray LIZJ;
    public final SparseBooleanArray LIZLLL;

    public C1349920l7j(InterfaceC1349930l7k callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZJ = new SparseBooleanArray();
        this.LIZLLL = new SparseBooleanArray();
    }

    @Override // X.InterfaceC1349900l7h
    public final void LIZ(RecyclerView parent) {
        int childAdapterPosition;
        boolean z;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int childCount = parent.getChildCount();
        if (childCount >= 0) {
            int i = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childAdapterPosition = parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) >= 0) {
                    InterfaceC1349940l7l interfaceC1349940l7l = this.LIZIZ;
                    if (interfaceC1349940l7l != null && interfaceC1349940l7l.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, parent, childAdapterPosition)) {
                        z = true;
                        if (!this.LIZJ.get(childAdapterPosition)) {
                            this.LIZJ.put(childAdapterPosition, true);
                            this.LIZ.LIZ(childAdapterPosition);
                        }
                    } else {
                        z = false;
                    }
                    if (this.LIZLLL.get(childAdapterPosition) != z) {
                        this.LIZLLL.put(childAdapterPosition, z);
                        this.LIZ.LIZIZ();
                    }
                }
                if (i != childCount) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }
}
