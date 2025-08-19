package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1932107am implements InterfaceC1644580smz, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1644580smz
    public final boolean Nq() {
        return C1888807Lf.LIZIZ();
    }

    @Override // X.InterfaceC1644580smz
    public final void Q60(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        dataCenter.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1644580smz
    public final int Qo(String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pk_bubble_show_count");
        sb.append(activityName);
        T tLIZ = new PluginProperty(StringBuilderCache.release(sb), 0).LIZ();
        Intrinsics.checkNotNullExpressionValue(tLIZ, "getValue(...)");
        return ((Number) tLIZ).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1644580smz
    public final void bM(DataCenter dataCenter) {
        InterfaceC1702406ep<List<C1888507Lc>> interfaceC1702406epUl1;
        List<C1888507Lc> value;
        int iLJIIIIZZ;
        C07GT c07gtLIZLLL = C07GT.LIZLLL();
        ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.FAST_GIFT.extended();
        c07gtLIZLLL.getClass();
        if (extendedToolbarButtonExtended != null) {
            C078V c078vLJFF = C1673506aA.LJFF();
            if (!c078vLJFF.LJIIJJI) {
                InterfaceC18534077p interfaceC18534077p = c078vLJFF.LJIIIZ;
                if (interfaceC18534077p != null) {
                    iLJIIIIZZ = interfaceC18534077p.LJIIIIZZ(extendedToolbarButtonExtended);
                } else {
                    iLJIIIIZZ = -1;
                }
                C07GT.LJI("livesdk_toolbar_icon_click", extendedToolbarButtonExtended, iLJIIIIZZ);
            }
        }
        C07GT c07gtLIZLLL2 = C07GT.LIZLLL();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        C1888507Lc c1888507Lc = null;
        if (roomContextLIZLLL != null && (interfaceC1702406epUl1 = roomContextLIZLLL.ul1()) != null && (value = interfaceC1702406epUl1.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C1888507Lc) next).LIZ == 29) {
                    c1888507Lc = next;
                    break;
                }
            }
            c1888507Lc = c1888507Lc;
        }
        c07gtLIZLLL2.getClass();
        C07GT.LJFF(dataCenter, "livesdk_toolbar_icon_click", 29, c1888507Lc);
    }

    @Override // X.InterfaceC1644580smz
    public final void Kb(View view, boolean z) {
        if (C1808706vy.LIZIZ(Boolean.valueOf(z))) {
            C1808706vy.LIZ(view);
        }
    }

    @Override // X.InterfaceC1644580smz
    public final void M50(int i, String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pk_bubble_show_count");
        sb.append(activityName);
        C289910BHu.LJ(new PluginProperty(StringBuilderCache.release(sb), 0), Integer.valueOf(i));
    }

    @Override // X.InterfaceC1644580smz
    public final boolean VU(RevToolbarConstants constants, IRoom room, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(room, "room");
        if (!(room instanceof Room)) {
            room = null;
        }
        int i2 = C1932607ar.LIZIZ[constants.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                i = 0;
            } else {
                i = 12;
            }
        } else {
            i = 3;
        }
        return SkinHelper.shouldChangeSkinNew(room, i, z);
    }

    @Override // X.InterfaceC1644580smz
    public final C1932207an ZT0(RevToolbarConstants constants, IRoom room, boolean z) {
        Room room2;
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(room, "room");
        int id = C1932307ao.LIZIZ(constants).getId();
        if (room instanceof Room) {
            room2 = (Room) room;
        } else {
            room2 = null;
        }
        return new C1932207an(C1888807Lf.LIZJ(id, room2, z), this);
    }
}
