package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0Nmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC608220Nmb implements QModel, InterfaceC609260NoH {
    public static final C605410Ni4<Integer> c = new C605410Ni4<>("shop_window_inner_flow_layout_position", new Integer[0]);
    public static final C605410Ni4<String> d = new C605410Ni4<>("shop_window_inner_flow_bound_product_id", new String[0]);
    public final int a;
    public final C606080Nj9 b = new C606080Nj9();

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return this.a;
    }

    public AbstractC608220Nmb(int i) {
        this.a = i;
    }
}
