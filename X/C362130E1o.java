package X;

import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedScrollView;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362130E1o implements InterfaceC362150E1q {
    public final /* synthetic */ BaseLinkedScrollView LIZ;

    @Override // X.InterfaceC362150E1q
    public final void LIZ() {
        Iterator<Map.Entry<String, InterfaceC362150E1q>> it = this.LIZ.j.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ();
        }
    }

    public C362130E1o(BaseLinkedScrollView baseLinkedScrollView) {
        this.LIZ = baseLinkedScrollView;
    }

    @Override // X.InterfaceC362150E1q
    public final void LIZIZ(float f) {
        Iterator<Map.Entry<String, InterfaceC362150E1q>> it = this.LIZ.j.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZIZ(f);
        }
    }

    @Override // X.InterfaceC362150E1q
    public final void onScrollStateChanged(int i) {
        BaseLinkedScrollView baseLinkedScrollView = this.LIZ;
        if (baseLinkedScrollView.i == i) {
            return;
        }
        baseLinkedScrollView.i = i;
        Iterator<Map.Entry<String, InterfaceC362150E1q>> it = baseLinkedScrollView.j.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onScrollStateChanged(i);
        }
    }

    @Override // X.InterfaceC362150E1q
    public final void LIZJ(int i, C0E0M verticalOffsetInfo) {
        Intrinsics.checkNotNullParameter(verticalOffsetInfo, "verticalOffsetInfo");
        Iterator<Map.Entry<String, InterfaceC362150E1q>> it = this.LIZ.j.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZJ(i, verticalOffsetInfo);
        }
    }
}
