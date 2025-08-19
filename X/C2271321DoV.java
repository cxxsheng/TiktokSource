package X;

import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECExternalViewGroupAction;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271321DoV extends AbstractC2271081Do7<IExternalViewGroup, IECExternalViewGroup> {
    public static final C2271321DoV LIZIZ = new C2271321DoV();

    @Override // X.AbstractC2271081Do7
    public final IECExternalViewGroup LIZJ(IExternalViewGroup iExternalViewGroup) {
        final IExternalViewGroup source = iExternalViewGroup;
        Intrinsics.checkNotNullParameter(source, "source");
        return new IECExternalViewGroup(source) { // from class: X.1DoU
            public final IExternalViewGroup LIZ;

            @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup
            public final int childCount() {
                return this.LIZ.childCount();
            }

            {
                Intrinsics.checkNotNullParameter(source, "liveViewGroup");
                this.LIZ = source;
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup
            public final void add(IECExternalView view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.add(C2271201DoJ.LIZIZ.LIZ(view));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup
            public final void addListener(Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.addListener((Function3) C2271291DoS.LIZIZ.LIZ(listener));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup
            public final IECExternalView childAt(int i) {
                InterfaceC1447650nfM interfaceC1447650nfMChildAt = this.LIZ.childAt(i);
                Intrinsics.checkNotNullParameter(interfaceC1447650nfMChildAt, "<this>");
                return C2271201DoJ.LIZIZ.LIZLLL(interfaceC1447650nfMChildAt);
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup
            public final void remove(IECExternalView view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.remove(C2271201DoJ.LIZIZ.LIZIZ(view));
            }

            @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup
            public final void removeListener(Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.removeListener((Function3) C2271291DoS.LIZIZ.LIZIZ(listener));
            }
        };
    }
}
