package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.Nita;
import com.bytedance.nita.view.NitaViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BW3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BW3 extends C1BGJ {
    public C1BW8 a;

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{0};
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "HomeTopTabContainerNitaView";
    }

    @Override // X.C1BGJ, com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return new NitaViewFactory() { // from class: X.1BVo
            @Override // com.bytedance.nita.view.NitaViewFactory
            public final String name() {
                return NitaViewFactory.DefaultImpls.name(this);
            }

            @Override // com.bytedance.nita.view.NitaViewFactory
            public final View inflate(Context context, ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1BW3 c1bw3 = (C1BW3) Nita.INSTANCE.getNitaView("HomeTopTabContainerNitaView");
                c1bw3.getClass();
                c1bw3.a = new C1BW8(context);
                return new View(context);
            }
        };
    }
}
