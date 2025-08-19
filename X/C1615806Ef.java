package X;

import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController;
import com.bytedance.android.livesdk.vscore_impl.behavior.MultiCameraLinkedRoomBehavior;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1615806Ef implements C06E2, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C06E2
    public final void LIZJ() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06Eg] */
    @Override // X.C06E2
    public final C1615906Eg LIZ() {
        return new Object() { // from class: X.06Eg
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06EC] */
    @Override // X.C06E2
    public final C06EC LJII() {
        return new Object() { // from class: X.06EC
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.074u] */
    @Override // X.C06E2
    public final C18461074u LIZIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new AbstractC1941107cE(dataCenter) { // from class: X.074u
            public final DataCenter LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C18463074w.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.MULTI_CAMERA_LINKED_ROOM;
                return new C1940907cC(toolbarButton, toolbarButton, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = dataCenter;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (C1704906fE.LJI().LJJIFFI(this.LJFF)) {
                    return new MultiCameraLinkedRoomBehavior();
                }
                return null;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.074t] */
    @Override // X.C06E2
    public final C18460074t LJFF(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new AbstractC1941107cE(dataCenter) { // from class: X.074t
            public final DataCenter LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C18462074v.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.MULTI_CAMERA_LINKED_ROOM;
                return new C1940907cC(toolbarButton, toolbarButton, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = dataCenter;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (C1704906fE.LJI().LJJIFFI(this.LJFF)) {
                    return new MultiCameraLinkedRoomBehavior();
                }
                return null;
            }
        };
    }

    @Override // X.C06E2
    public final VSMultiCameraLayerController LIZLLL(C1567305y8 mLayerContext, InterfaceC1561705xE mComponentManager, C06F4 c06f4) {
        Intrinsics.checkNotNullParameter(mLayerContext, "mLayerContext");
        Intrinsics.checkNotNullParameter(mComponentManager, "mComponentManager");
        if (!(mLayerContext instanceof MiddlewareBaseLayerContext)) {
            mLayerContext = null;
        }
        return new VSMultiCameraLayerController(mLayerContext, mComponentManager, c06f4);
    }
}
