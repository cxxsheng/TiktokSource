package X;

import android.view.View;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612070rwY extends CommonTabHolder implements Observer<KVData>, OnMessageListener {
    public static final /* synthetic */ int j = 0;
    public long h;
    public C1613010ry4 i;

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        this.h = 0L;
        this.i = null;
        this.b.removeObserver(this);
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIJ() {
        IRoomStats stats;
        String ownerUserIdString;
        String idStr;
        DataCenter dataCenter;
        Long lValueOf;
        this.b.observe("data_current_room_ticket_count", this);
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.UPDATE_FAN_TICKET_MESSAGE.getIntType(), this);
        }
        IRoom iRoom = this.a;
        if (iRoom != null) {
            stats = iRoom.getStats();
        } else {
            stats = null;
        }
        String str = "";
        if (stats != null && (dataCenter = this.b) != null) {
            long jLongValue = 0;
            try {
                if (dataCenter.get("data_current_room_ticket_count") != null) {
                    lValueOf = (Long) this.b.get("data_current_room_ticket_count", (String) 0L);
                } else {
                    IRoomStats stats2 = iRoom.getStats();
                    Intrinsics.checkNotNull(stats2);
                    lValueOf = Long.valueOf(stats2.getTicket());
                }
                Intrinsics.checkNotNull(lValueOf);
                jLongValue = lValueOf.longValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.fli.bu.hol.tic1", "rentic", "java/lang/Exception", ProfileManager.VERSION);
                Spm.Companion.getClass();
                Spm spmLIZ = C1614140rzt.LIZ("a100.c100.d100");
                String ownerUserIdString2 = iRoom.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
                spmLIZ.anchorId(ownerUserIdString2);
                String idStr2 = iRoom.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr2, "<get-idStr>(...)");
                spmLIZ.roomId(idStr2);
                spmLIZ.aliasAppend("render_ticket_failed");
                String message = e.getMessage();
                if (message != null) {
                    str = message;
                }
                spmLIZ.reason(str);
                spmLIZ.i();
                C1614210s00.LIZIZ(spmLIZ, "TicketHolder");
            }
            LJIIZILJ(jLongValue);
        } else {
            Spm.Companion.getClass();
            Spm spmLIZ2 = C1614140rzt.LIZ("a100.c100.d100");
            if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            spmLIZ2.anchorId(ownerUserIdString);
            if (iRoom != null && (idStr = iRoom.getIdStr()) != null) {
                str = idStr;
            }
            spmLIZ2.roomId(str);
            spmLIZ2.aliasAppend("render_ticket_failed");
            spmLIZ2.reason("room or datacenter is null");
            spmLIZ2.i();
            C1614210s00.LIZIZ(spmLIZ2, "TicketHolder");
        }
        LJIILL("live_wave");
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
        if (c1613010ry4 == null) {
            return;
        }
        this.i = c1613010ry4;
        LJIIZILJ(this.h);
    }

    public final void LJIIZILJ(long j2) {
        if (this.h > j2) {
            return;
        }
        this.h = j2;
        LJIILLIIL(j2);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        long jLongValue;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1247726949 && key.equals("data_current_room_ticket_count")) {
                Long l = (Long) kVData.getData();
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                LJIIZILJ(jLongValue);
            }
        }
    }

    public final void LJIILLIIL(long j2) {
        boolean z;
        String strLJJIIJ;
        C1612190rwk c1612190rwkZG0;
        C1612190rwk c1612190rwkZG02;
        C1612190rwk c1612190rwkZG03;
        IRoomStats stats;
        if (this.i == null) {
            return;
        }
        IRoom iRoom = this.a;
        if (iRoom != null && (stats = iRoom.getStats()) != null) {
            stats.setTicket(j2);
        }
        C1613010ry4 c1613010ry4 = this.i;
        if (c1613010ry4 != null && c1613010ry4.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (c1613010ry4 != null && c1613010ry4.LIZLLL == 1) {
                strLJJIIJ = CountDisplayUtil.getChineseDisplayCountDownRounding(j2);
                InterfaceC1612480rxD interfaceC1612480rxDLIZ = C1612450rxA.LIZ();
                if (interfaceC1612480rxDLIZ != null && (c1612190rwkZG03 = interfaceC1612480rxDLIZ.zG0()) != null) {
                    C1612190rwk.Zk1(c1612190rwkZG03, strLJJIIJ, null, 2);
                }
            } else {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11534c, "");
                InterfaceC1612480rxD interfaceC1612480rxDLIZ2 = C1612450rxA.LIZ();
                if (interfaceC1612480rxDLIZ2 != null && (c1612190rwkZG02 = interfaceC1612480rxDLIZ2.zG0()) != null) {
                    C1612190rwk.Zk1(c1612190rwkZG02, null, strLJJIIJ, 1);
                }
            }
        } else {
            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11534c, CountDisplayUtil.getChineseDisplayCountDownRounding(j2));
            InterfaceC1612480rxD interfaceC1612480rxDLIZ3 = C1612450rxA.LIZ();
            if (interfaceC1612480rxDLIZ3 != null && (c1612190rwkZG0 = interfaceC1612480rxDLIZ3.zG0()) != null) {
                C1612190rwk.Zk1(c1612190rwkZG0, null, strLJJIIJ, 1);
            }
        }
        C1613840rzP.LJ(this, strLJJIIJ);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        BaseLiveMessage baseLiveMessage;
        long jLongValue;
        if ((iMessage instanceof BaseLiveMessage) && (baseLiveMessage = (BaseLiveMessage) iMessage) != null && baseLiveMessage.getMessageType() == MessageType.UPDATE_FAN_TICKET_MESSAGE) {
            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.UpdateFanTicketMessage");
            C2487209i7 c2487209i7 = (C2487209i7) iMessage;
            long jLongValue2 = 0;
            if (c2487209i7.c) {
                Long l = c2487209i7.b;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                this.h = jLongValue;
                Long l2 = c2487209i7.b;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
                LJIILLIIL(jLongValue2);
                return;
            }
            Long l3 = c2487209i7.b;
            if (l3 != null) {
                jLongValue2 = l3.longValue();
            }
            LJIIZILJ(jLongValue2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612070rwY(DataCenter dataCenter, View itemView, IRoom iRoom) {
        super(dataCenter, itemView, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
