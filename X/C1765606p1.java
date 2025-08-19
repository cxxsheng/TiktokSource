package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarVideoQualityBehavior;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1765606p1 extends AbstractC1941107cE {
    public final Context LJFF;
    public final DataCenter LJI;

    @Override // X.AbstractC1941107cE
    public final NewToolbarButtonConstants LJIIJ() {
        return C1765706p2.LJ;
    }

    @Override // X.AbstractC1941107cE
    public final C1940907cC LJIIIZ() {
        ToolbarButton toolbarButton = ToolbarButton.SWITCH_VIDEO_QUALITY;
        return new C1940907cC(toolbarButton, toolbarButton, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1765606p1(Context context, DataCenter dataCenter) {
        super(null, null, 7);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJFF = context;
        this.LJI = dataCenter;
    }

    @Override // X.AbstractC1941107cE
    public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(button, "button");
        Room room = DataCenterExtensionsKt.room(this.LJI);
        if (room.isMergeVSRoom() || VSMediaUIConfigHelper.LIZJ(this.LJI) || (C1646530sq8.LIZ.getValue().LIZ() && !room.isMediaRoom())) {
            Boolean bool = (Boolean) this.LJI.get("data_is_portrait", (String) Boolean.TRUE);
            Context context = this.LJFF;
            Room room2 = DataCenterExtensionsKt.room(this.LJI);
            Intrinsics.checkNotNull(bool);
            return new ToolbarVideoQualityBehavior(context, room2, bool.booleanValue(), new ACListenerS40S0100000_2(this, 640));
        }
        return null;
    }
}
