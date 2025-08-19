package X;

import android.widget.FrameLayout;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.revenue.service.datacenter.UserProfileClickPos;
import com.bytedance.android.livesdk.revenue.service.datacenter.UserProfileReportType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21041317Fo implements C07VH, InterfaceC20888916hw {
    public final C21041217Fn a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20888916hw
    public final void He1() {
        getDataCenter().lambda$put$1("cmd_pk_ui_layout_state_change", Unit.INSTANCE);
    }

    @Override // X.InterfaceC20888916hw
    public final void Lf1() {
        getDataCenter().lambda$put$1("live_audience_type_dialog_dismiss", Boolean.TRUE);
    }

    @Override // X.InterfaceC20888916hw
    public final void S60() {
        getDataCenter().lambda$put$1("data_observe_pk_id_start", "");
    }

    @Override // X.InterfaceC20888916hw
    public final void S90() {
        getDataCenter().lambda$put$1("cmd_what_receive_apply", Boolean.TRUE);
    }

    @Override // X.InterfaceC20888916hw
    public final void U6() {
        RxBus.LIZJ().LIZ(new C1139804Rd(1));
    }

    @Override // X.InterfaceC20888916hw
    public final void WA0() {
        getDataCenter().lambda$put$1("data_first_frame_sei", "");
    }

    @Override // X.InterfaceC20888916hw
    public final void d00() {
        getDataCenter().lambda$put$1("cmd_link_cross_room_before_multi_link", "");
    }

    public final DataCenter getDataCenter() {
        C21041117Fm c21041117Fm = this.a.LIZ;
        if (c21041117Fm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            c21041117Fm = null;
        }
        return c21041117Fm.LIZ;
    }

    @Override // X.InterfaceC20888916hw
    public final void jG0() {
        getDataCenter().lambda$put$1("data_join_channel_finished", Unit.INSTANCE);
    }

    @Override // X.InterfaceC20888916hw
    public final void jP0() {
        getDataCenter().lambda$put$1("cmd_what_adjust_guest_window_by_sei", "");
    }

    @Override // X.InterfaceC20888916hw
    public final void l00() {
        getDataCenter().lambda$put$1("cmd_link_cross_room_before_start_pk", "");
    }

    @Override // X.InterfaceC20888916hw
    public final void mH0() {
        getDataCenter().lambda$put$1("data_interact_audience_video_translation", Boolean.FALSE);
    }

    public C21041317Fo(C21041217Fn linkDataScopeInstance) {
        Intrinsics.checkNotNullParameter(linkDataScopeInstance, "linkDataScopeInstance");
        this.a = linkDataScopeInstance;
    }

    @Override // X.InterfaceC20888916hw
    public final void Ai0(boolean z) {
        getDataCenter().lambda$put$1("cmd_audience_add_pk_background", Boolean.valueOf(z));
    }

    @Override // X.InterfaceC20888916hw
    public final void E51(boolean z) {
        getDataCenter().lambda$put$1("data_rev_enter_room_status_view_mock", Boolean.valueOf(z));
    }

    @Override // X.InterfaceC20888916hw
    public final void Ts(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        getDataCenter().lambda$put$1("cmd_specific_widget_loaded", name);
    }

    @Override // X.InterfaceC20888916hw
    public final void Wr(boolean z) {
        getDataCenter().lambda$put$1("data_adjust_widget_to_pk_mode", Boolean.valueOf(z));
    }

    @Override // X.InterfaceC20888916hw
    public final void dl0(boolean z) {
        getDataCenter().lambda$put$1("cmd_update_sticker_visible", Boolean.valueOf(z));
    }

    @Override // X.InterfaceC20888916hw
    public final void r60(int i) {
        getDataCenter().lambda$put$1("data_pk_ui_change", Integer.valueOf(i));
    }

    @Override // X.InterfaceC20888916hw
    public final void RJ(C20899816jh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getDataCenter().lambda$put$1("cmd_interact_state_change", new C304610Bq4(event.LIZ));
    }

    @Override // X.InterfaceC20888916hw
    public final void xk(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHn1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtHn1 = roomContextLIZLLL.Hn1()) != null) {
            interfaceC1162204ZtHn1.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC20888916hw
    public final void tE(boolean z) {
        C17G4 roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFa;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (interfaceC1162204ZtFa = roomContext.Fa()) != null) {
            interfaceC1162204ZtFa.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC20888916hw
    public final void Kh1(C20888416hr event) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(event, "event");
        C21041117Fm c21041117Fm = this.a.LIZ;
        FrameLayout.LayoutParams layoutParams2 = null;
        if (c21041117Fm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            c21041117Fm = null;
        }
        DataCenter dataCenter = c21041117Fm.LIZ;
        C672110QHu c672110QHu = new C672110QHu();
        c672110QHu.LIZ = event.LIZ;
        c672110QHu.LIZIZ = event.LIZIZ;
        c672110QHu.LIZJ = event.LIZJ;
        c672110QHu.LIZLLL = event.LIZLLL;
        c672110QHu.LJ = event.LJ;
        c672110QHu.LJFF = event.LJI;
        c672110QHu.LJI = event.LJFF;
        c672110QHu.LJII = event.LJIIIIZZ;
        C20888716hu c20888716hu = event.LJIIIZ;
        if (c20888716hu != null) {
            layoutParams = new FrameLayout.LayoutParams(c20888716hu.LIZ, c20888716hu.LIZIZ);
            layoutParams.leftMargin = c20888716hu.LIZJ;
            layoutParams.topMargin = c20888716hu.LIZLLL;
        } else {
            layoutParams = null;
        }
        c672110QHu.LJIIIIZZ = layoutParams;
        C20888716hu c20888716hu2 = event.LJIIJ;
        if (c20888716hu2 != null) {
            layoutParams2 = new FrameLayout.LayoutParams(c20888716hu2.LIZ, c20888716hu2.LIZIZ);
            layoutParams2.leftMargin = c20888716hu2.LIZJ;
            layoutParams2.topMargin = c20888716hu2.LIZLLL;
        }
        c672110QHu.LJIIIZ = layoutParams2;
        c672110QHu.LJIIJ = event.LJIIJJI;
        c672110QHu.LJIIL = event.LJIIL;
        c672110QHu.LJIILIIL = event.LJIILIIL;
        c672110QHu.LJIILJJIL = event.LJIILJJIL;
        dataCenter.lambda$put$1("cmd_multi_state_change", c672110QHu);
    }

    @Override // X.InterfaceC20888916hw
    public final void Lo(C21041517Fq event) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(event, "event");
        LinkCrossRoomEvent linkCrossRoomEvent = new LinkCrossRoomEvent(event.LIZ);
        linkCrossRoomEvent.LIZJ = event.LIZLLL;
        linkCrossRoomEvent.LIZIZ = event.LIZIZ;
        linkCrossRoomEvent.LJ = event.LJ;
        C20888716hu c20888716hu = event.LIZJ;
        if (c20888716hu != null) {
            layoutParams = new FrameLayout.LayoutParams(c20888716hu.LIZ, c20888716hu.LIZIZ);
            layoutParams.leftMargin = c20888716hu.LIZJ;
            layoutParams.topMargin = c20888716hu.LIZLLL;
        } else {
            layoutParams = null;
        }
        linkCrossRoomEvent.LIZLLL = layoutParams;
        linkCrossRoomEvent.isSingleViewOpt = event.LJFF;
        linkCrossRoomEvent.LJFF = event.LJI;
        linkCrossRoomEvent.isSwitchToMultiAnchor = event.LJII;
        linkCrossRoomEvent.streamBottom = event.LJIIIIZZ;
        linkCrossRoomEvent.referMultiAnchor = event.LJIIIZ;
        linkCrossRoomEvent.LJI = event.LJIIJ;
        getDataCenter().lambda$put$1("cmd_pk_state_change", linkCrossRoomEvent);
    }

    @Override // X.InterfaceC20888916hw
    public final void Vg0(String str, UserProfileClickPos pos, String reportSource, UserProfileReportType reportType, int i) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(reportSource, "reportSource");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        UserProfileEvent userProfileEvent = new UserProfileEvent(str);
        int i2 = C774640UKd.LIZ[pos.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        str2 = "pk_linked_anchor";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str2 = "pk_history";
                }
            } else {
                str2 = "linked_anchor";
            }
        } else {
            str2 = "connection_manage_setting";
        }
        userProfileEvent.setClickUserPosition(str2);
        userProfileEvent.interactLogLabel = "right_anchor";
        userProfileEvent.setReportSource(reportSource);
        int i3 = C774640UKd.LIZIZ[reportType.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                str3 = "data_card_pk_anchor";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str3 = "data_card_linked_anchor";
        }
        userProfileEvent.setReportType(str3);
        userProfileEvent.mysteryMan = i;
        getDataCenter().lambda$put$1("cmd_show_user_profile", userProfileEvent);
    }
}
