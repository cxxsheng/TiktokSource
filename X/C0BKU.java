package X;

import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKU, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BKU extends C0BKT<Object> {
    public final /* synthetic */ MDPlayQueueDialog b;

    public C0BKU(MDPlayQueueDialog mDPlayQueueDialog) {
        this.b = mDPlayQueueDialog;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object item = getItem(i);
        if (item == null) {
            return -1;
        }
        if (item instanceof C2194581Ao1) {
            return 0;
        }
        int i2 = 1;
        if (!Intrinsics.areEqual(item, (Object) 1)) {
            i2 = 2;
            if (!Intrinsics.areEqual(item, (Object) 2)) {
                return -1;
            }
        }
        return i2;
    }
}
