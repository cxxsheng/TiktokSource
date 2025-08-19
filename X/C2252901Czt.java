package X;

import android.util.SparseBooleanArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Czt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252901Czt implements InterfaceC2252941Czx {
    public final InterfaceC2252951Czy LIZ;
    public InterfaceC550460Lbd LIZIZ;
    public final SparseBooleanArray LIZJ;
    public final SparseBooleanArray LIZLLL;

    public C2252901Czt(C2252821Czl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZJ = new SparseBooleanArray();
        this.LIZLLL = new SparseBooleanArray();
    }

    @Override // X.InterfaceC2252941Czx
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
                    InterfaceC550460Lbd interfaceC550460Lbd = this.LIZIZ;
                    if (interfaceC550460Lbd != null && interfaceC550460Lbd.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, parent)) {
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
                        this.LIZ.LIZIZ(childAdapterPosition, z);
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
