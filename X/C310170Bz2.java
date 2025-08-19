package X;

import Y.AConsumerS272S0200000_6;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Bz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310170Bz2 extends C849740XEz {
    public final List<?> c = new ArrayList();

    @Override // X.C849740XEz
    public final void setItems(final List list) {
        if (list == null) {
            return;
        }
        final List<?> list2 = this.c;
        Observable observableJust = Observable.just(DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list) { // from class: X.0Bz3
            public final List<?> a;
            public final List<?> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                List<?> list3 = this.b;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                List<?> list3 = this.a;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            {
                this.a = list2;
                this.b = list;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                if ((this.a.get(i) instanceof InterfaceC310190Bz4) && (this.b.get(i2) instanceof InterfaceC310190Bz4)) {
                    return ((InterfaceC310190Bz4) this.a.get(i)).LIZ(this.b.get(i2));
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                if ((this.a.get(i) instanceof InterfaceC310190Bz4) && (this.b.get(i2) instanceof InterfaceC310190Bz4)) {
                    return ((InterfaceC310190Bz4) this.a.get(i)).LIZIZ(this.b.get(i2));
                }
                if (this.a.get(i) == this.b.get(i2)) {
                    return true;
                }
                return false;
            }
        }));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableJust.compose(new C945080aal()).subscribe(new AConsumerS272S0200000_6(this, list, 0), new C694602gf());
    }
}
