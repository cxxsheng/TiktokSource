package X;

import Y.ASListenerS7S0100000_14;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600270NZm implements InterfaceC607970NmC {
    public static final C605410Ni4<Set<String>> e = new C605410Ni4<>("shopwindow_tab_request_id_saver", new Set[0]);
    public static final C605410Ni4<String> f = new C605410Ni4<>("window_tab_newest_request_id", new String[0]);
    public final RecyclerView a;
    public final String b;
    public final BaseWindowTabViewModel c;
    public final ASListenerS7S0100000_14 d;

    @Override // X.InterfaceC607970NmC
    public final void LIZ() {
        this.a.removeOnScrollListener(this.d);
    }

    @Override // X.InterfaceC607970NmC
    public final void LIZJ() {
        this.a.addOnScrollListener(this.d);
    }

    public C600270NZm(ECHybridRecyclerView recyclerView, String secAuthorId, WindowHybridTabViewModel viewModel) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = recyclerView;
        this.b = secAuthorId;
        this.c = viewModel;
        this.d = new ASListenerS7S0100000_14(this, 21);
    }
}
