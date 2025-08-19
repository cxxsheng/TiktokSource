package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aKF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934840aKF extends AbsGlobalNitaView {
    public final int[] a;
    public final NitaViewFactory b;

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "chat_room_vh_layout";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return this.a;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        NitaViewFactory nitaViewFactory = this.b;
        if (nitaViewFactory == null) {
            return super.viewFactory();
        }
        return nitaViewFactory;
    }

    public C934840aKF(int[] layouts, NitaViewFactory nitaViewFactory) {
        Intrinsics.checkNotNullParameter(layouts, "layouts");
        this.a = layouts;
        this.b = nitaViewFactory;
    }
}
