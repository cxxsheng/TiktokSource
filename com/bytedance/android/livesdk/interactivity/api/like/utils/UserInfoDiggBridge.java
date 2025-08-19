package com.bytedance.android.livesdk.interactivity.api.like.utils;

import X.C04YG;
import X.C1597420rYv;
import X.C1709506fy;
import X.C1709906g2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1608350rqY;
import X.InterfaceC1608390rqc;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.like.controller.DoubleLikeManager;
import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail;
import com.bytedance.android.livesdk.model.UserInfoSubTitleAnimEvent;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Arrays;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UserInfoDiggBridge implements InterfaceC1608390rqc, WeakHandler.IHandler {
    public static final int e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
    public static final int f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b3ffffff");
    public final DataCenter a;
    public final WeakHandler b;
    public long c;
    public long d;

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class HandlerMessage {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ HandlerMessage[] $VALUES;
            public static final HandlerMessage MSG_CHECK_RENEWAL;

            public static EnumEntries<HandlerMessage> getEntries() {
                return $ENTRIES;
            }

            public static HandlerMessage[] values() {
                return (HandlerMessage[]) $VALUES.clone();
            }

            static {
                HandlerMessage handlerMessage = new HandlerMessage();
                MSG_CHECK_RENEWAL = handlerMessage;
                HandlerMessage[] handlerMessageArr = {handlerMessage};
                $VALUES = handlerMessageArr;
                $ENTRIES = EnumEntriesKt.enumEntries(handlerMessageArr);
            }

            public static HandlerMessage valueOf(String str) {
                return (HandlerMessage) Enum.valueOf(HandlerMessage.class, str);
            }
        }
    }

    public final void LIZJ() {
        this.d = -1L;
        this.c = -1L;
        QmiHandler.removeMessages2(this.b, Companion.HandlerMessage.MSG_CHECK_RENEWAL.ordinal());
    }

    public final InterfaceC1608350rqY LIZIZ() {
        C1709906g2 c1709906g2LIZ;
        InterfaceC1702406ep<InterfaceC1608350rqY> interfaceC1702406epBl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null && (c1709906g2LIZ = C1709506fy.LIZ(roomContextLIZLLL)) != null && (interfaceC1702406epBl1 = c1709906g2LIZ.bl1()) != null) {
            return interfaceC1702406epBl1.getValue();
        }
        return null;
    }

    public UserInfoDiggBridge(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "UserInfoDiggBridge_<init>");
        this.b = weakHandler;
        this.c = -1L;
        this.d = -1L;
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null) {
            numValueOf = Integer.valueOf(message.what);
        } else {
            numValueOf = null;
        }
        Companion.HandlerMessage handlerMessage = Companion.HandlerMessage.MSG_CHECK_RENEWAL;
        int iOrdinal = handlerMessage.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
            if (this.d != this.c) {
                this.a.lambda$put$1("cmd_user_info_sub_title_anim", new UserInfoSubTitleAnimEvent("双倍点赞中", e, PageSessionHandleDelay.DEFAULT));
                this.d = this.c;
                this.b.sendEmptyMessageDelayed(handlerMessage.ordinal(), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                return;
            }
            this.b.sendEmptyMessageDelayed(handlerMessage.ordinal(), 2000L);
        }
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIIIZZ(DoubleLikeManager vm, C1597420rYv detail) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.c = detail.LIZJ;
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIIZ(InterfaceC1608350rqY vm, List<? extends DoubleLikeUserDetail> userRank) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(userRank, "userRank");
    }

    @Override // X.InterfaceC1608390rqc
    public final void LIZ(InterfaceC1608350rqY vm, int i) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(vm, "vm");
        LIZJ();
        C1709906g2 c1709906g2LIZ = C1709506fy.LIZ(C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2));
        if (c1709906g2LIZ != null && (interfaceC1162204ZtCl1 = c1709906g2LIZ.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIJJI(InterfaceC1608350rqY vm, C1597420rYv detail) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(detail, "detail");
        LIZJ();
        this.c = detail.LIZJ;
        C1709906g2 c1709906g2LIZ = C1709506fy.LIZ(C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2));
        if (c1709906g2LIZ != null && (interfaceC1162204ZtCl1 = c1709906g2LIZ.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(Boolean.TRUE);
        }
        this.b.sendEmptyMessage(Companion.HandlerMessage.MSG_CHECK_RENEWAL.ordinal());
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJII(DoubleLikeManager vm, int i, int i2, Text normalText, Text joinText) {
        RoomContext roomContextLIZLLL;
        String str;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(normalText, "normalText");
        Intrinsics.checkNotNullParameter(joinText, "joinText");
        if (i > 0) {
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.a, 0L, 2);
            if ((roomContextLIZLLL2 != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) || ((roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.a, 0L, 2)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null && owner.isFollowing())) {
                str = "%s赞";
            } else {
                str = "%s赞值得关注";
            }
            DataCenter dataCenter = this.a;
            String str2 = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(i * 2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            dataCenter.lambda$put$1("cmd_user_info_sub_title_anim", new UserInfoSubTitleAnimEvent(str2, e, PageSessionHandleDelay.DEFAULT));
        }
    }
}
