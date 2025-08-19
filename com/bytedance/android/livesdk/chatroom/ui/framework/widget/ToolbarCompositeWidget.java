package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C06P1;
import X.C078V;
import X.C078W;
import X.C07GC;
import X.C07GD;
import X.C07GL;
import X.C1633706Lc;
import X.C1673506aA;
import X.C1768406pT;
import X.C1769206pb;
import X.C1773706qK;
import X.InterfaceC1540405tn;
import X.InterfaceC1572705z0;
import X.InterfaceC1572905z2;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarCompositeWidget extends MiddlewareRoomWidget implements Observer<KVData>, InterfaceC1572705z0 {
    public InterfaceC1540405tn a;
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1572705z0.class);
        }
        this.b.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = null;
    }

    @Override // X.InterfaceC1572705z0
    public final View qS0() {
        Room room;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && room.isMediaRoom() && !DataCenterExtensionsKt.isAnchor(this.dataCenter, false)) {
            C078V c078vLJFF = C1673506aA.LJFF();
            Intrinsics.checkNotNull(c078vLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
            C078W c078wLJIILIIL = c078vLJFF.LJIILIIL(ToolbarButton.CLOSE_ROOM);
            if (c078wLJIILIIL instanceof C06P1) {
                return ((C06P1) c078wLJIILIIL).a;
            }
            return null;
        }
        return null;
    }

    public final void Ig() {
        Room room;
        DataCenter dataCenter = this.dataCenter;
        Room room2 = null;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && VrUtils.LJIIL(room)) {
            RoomAuthStatus.Style style = new RoomAuthStatus.Style();
            style.unableStyle = 0;
            C07GL c07gl = C07GC.B2;
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            c07gl.getClass();
            C07GC c07gcLIZ = C07GL.LIZ(dataCenter2);
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            c07gcLIZ.fI0("room_auth_cast_screen", new C07GD(VrUtils.LJIIIIZZ(room, dataCenter3), style));
        }
        if (C1773706qK.LIZJ()) {
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                room2 = DataCenterExtensionsKt.room(dataCenter4);
            }
            if (!C1769206pb.LIZLLL(room2)) {
                C1673506aA.LIZJ().LIZJ(new C1768406pT(), ToolbarButton.ANCHOR_BACKTRACK);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a4  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.widget.ToolbarCompositeWidget.onCreate():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fc  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.widget.ToolbarCompositeWidget.onChanged(java.lang.Object):void");
    }
}
