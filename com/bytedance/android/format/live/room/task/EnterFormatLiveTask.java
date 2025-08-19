package com.bytedance.android.format.live.room.task;

import X.AbstractC2237801CbX;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C2271241DoN;
import X.C2277361DyF;
import X.C2277901Dz7;
import X.C2277911Dz8;
import X.C2277931DzA;
import X.C2278361Dzr;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702306eo;
import X.InterfaceC2277881Dz5;
import X.InterfaceC918970Zue;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS70S0100100_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class EnterFormatLiveTask extends AbstractC2237801CbX {
    public final InterfaceC2277881Dz5 LIZIZ;
    public final FormatLiveServiceLogic LIZJ;
    public final FormatLiveLogServiceLogic LIZLLL;
    public final Context LJ;
    public boolean LJFF;

    @Override // X.AbstractC2237801CbX
    public final void LIZ(Map<String, ? extends Object> map) {
        boolean z;
        C2277931DzA c2277931DzA;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoPl1;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl1;
        final String value2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        String value3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFl1;
        C2277931DzA c2277931DzA2;
        InterfaceC1702306eo<C2277911Dz8> interfaceC1702306eoLl1;
        C2277911Dz8 value4;
        C2277931DzA c2277931DzA3 = this.LIZJ.c;
        if (c2277931DzA3 != null && (interfaceC1702306eoLl1 = c2277931DzA3.Ll1()) != null && (value4 = interfaceC1702306eoLl1.getValue()) != null && value4.LIZLLL > 0) {
            value4.LJ = System.currentTimeMillis() - value4.LIZLLL;
        }
        C2277931DzA c2277931DzA4 = this.LIZJ.c;
        if (c2277931DzA4 != null && C2277361DyF.LIZJ(c2277931DzA4)) {
            z = true;
        } else {
            z = false;
        }
        FragmentActivity fragmentActivity = null;
        if ((z || ((c2277931DzA2 = this.LIZJ.c) != null && C2277361DyF.LIZLLL(c2277931DzA2))) && (c2277931DzA = this.LIZJ.c) != null && (interfaceC1702306eoPl1 = c2277931DzA.Pl1()) != null && interfaceC1702306eoPl1.getValue().booleanValue()) {
            C2277931DzA c2277931DzA5 = this.LIZJ.c;
            if (c2277931DzA5 != null && (interfaceC1162204ZtEl1 = c2277931DzA5.el1()) != null) {
                value = interfaceC1162204ZtEl1.getValue();
            } else {
                value = null;
            }
            FormatLiveRoom formatLiveRoomLJI = C2278361Dzr.LJI(value);
            if (formatLiveRoomLJI != null) {
                LIZIZ(formatLiveRoomLJI);
                this.LIZIZ.LIZJ(formatLiveRoomLJI);
                FormatUtil.LJIIZILJ("使用外流带过来的roomInfo");
                return;
            }
        }
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        this.LIZIZ.LIZIZ();
        C2277931DzA c2277931DzA6 = this.LIZJ.c;
        final String str = "";
        if (c2277931DzA6 == null || (interfaceC1162204ZtFl1 = c2277931DzA6.Fl1()) == null || (value2 = interfaceC1162204ZtFl1.getValue()) == null) {
            value2 = "";
        }
        C2277931DzA c2277931DzA7 = this.LIZJ.c;
        if (c2277931DzA7 != null && (interfaceC1702306eoZl1 = c2277931DzA7.zl1()) != null && (value3 = interfaceC1702306eoZl1.getValue()) != null) {
            str = value3;
        }
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        C2271241DoN c2271241DoNLIZLLL = FormatUtil.LIZLLL(this.LIZJ.c);
        C2277931DzA c2277931DzA8 = this.LIZJ.c;
        if (c2277931DzA8 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzA8.p1.LIZ(c2277931DzA8, C2277931DzA.L1[57])) != null) {
            interfaceC1162304Zu.setValue("enter");
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FormatLiveLogServiceLogic formatLiveLogServiceLogic = this.LIZLLL;
        if (formatLiveLogServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/enter");
            formatLiveLogServiceLogic.LJIJI("format_live_tech_request_common", linkedHashMap);
        }
        Observable observableLIZ = C2277901Dz7.LIZ(c2271241DoNLIZLLL);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable observableCompose = observableLIZ.compose(new C945080aal());
        Context context = this.LJ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        }
        ((InterfaceC918970Zue) observableCompose.as(C1634230sWI.LJ(fragmentActivity))).LIZJ(new AConsumerS136S0100000_49((Function1) new ALambdaS70S0100100_49(this, jCurrentTimeMillis, 1), 28), new AConsumerS136S0100000_49((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.format.live.room.task.EnterFormatLiveTask$process$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Throwable r8) {
                /*
                    Method dump skipped, instructions count: 265
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.room.task.EnterFormatLiveTask$process$3.invoke(java.lang.Object):java.lang.Object");
            }
        }, 28));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(FormatLiveRoom formatLiveRoom) {
        boolean z;
        String roomId;
        C2277931DzA c2277931DzA;
        String roomId2;
        ImageModel avatarMedium;
        List<String> list;
        Object orNull;
        String nickName;
        C2277931DzA c2277931DzA2 = this.LIZJ.c;
        if (c2277931DzA2 != null) {
            c2277931DzA2.pl1().setValue(formatLiveRoom);
            c2277931DzA2.Al1().setValue(Integer.valueOf(formatLiveRoom.getPlayType()));
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1 = c2277931DzA2.Jl1();
            int i = 1;
            if (c2277931DzA2.Al1().getValue().intValue() == FormatLiveRoom.PlayType.V1.getType()) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1162204ZtJl1.setValue(Boolean.valueOf(z));
            InterfaceC1162204Zt<String> interfaceC1162204ZtFl1 = c2277931DzA2.Fl1();
            String roomId3 = formatLiveRoom.getRoomId();
            String str = "";
            if (roomId3 == null) {
                roomId3 = "";
            }
            interfaceC1162204ZtFl1.setValue(roomId3);
            InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzA2.i.LIZ(c2277931DzA2, C2277931DzA.L1[7]);
            FormatLiveRoom.RtcInfo rtcInfo = formatLiveRoom.getRtcInfo();
            if (rtcInfo == null || (roomId = rtcInfo.getRoomId()) == null) {
                roomId = "";
            }
            interfaceC1162304Zu.setValue(roomId);
            C2277931DzA c2277931DzA3 = this.LIZJ.c;
            if ((c2277931DzA3 == null || !C2277361DyF.LIZJ(c2277931DzA3)) && ((c2277931DzA = this.LIZJ.c) == null || !C2277361DyF.LIZLLL(c2277931DzA))) {
                InterfaceC1162204Zt<String> interfaceC1162204ZtEl1 = c2277931DzA2.el1();
                FormatLiveRoom.RtcInfo rtcInfo2 = formatLiveRoom.getRtcInfo();
                if (rtcInfo2 == null || (roomId2 = rtcInfo2.getRoomId()) == null) {
                    roomId2 = "";
                }
                interfaceC1162204ZtEl1.setValue(roomId2);
            }
            if (c2277931DzA2.vl1().getValue().length() == 0) {
                InterfaceC1162204Zt<String> interfaceC1162204ZtVl1 = c2277931DzA2.vl1();
                FormatLiveRoom.AvatarInfo avatarInfo = formatLiveRoom.getAvatarInfo();
                if (avatarInfo == null || (nickName = avatarInfo.getNickName()) == null) {
                    nickName = "";
                }
                interfaceC1162204ZtVl1.setValue(nickName);
            }
            if (c2277931DzA2.cl1().getValue().length() == 0) {
                InterfaceC1162204Zt<String> interfaceC1162204ZtCl1 = c2277931DzA2.cl1();
                FormatLiveRoom.AvatarInfo avatarInfo2 = formatLiveRoom.getAvatarInfo();
                if (avatarInfo2 != null && (avatarMedium = avatarInfo2.getAvatarMedium()) != null && (list = avatarMedium.mUrls) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0)) != 0) {
                    str = orNull;
                }
                interfaceC1162204ZtCl1.setValue(str);
            }
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtOl1 = c2277931DzA2.Ol1();
            FormatLiveRoom.CustomConfig customConfig = formatLiveRoom.getCustomConfig();
            if (customConfig == null || !customConfig.getEnableBgm()) {
                i = 2;
            }
            interfaceC1162204ZtOl1.setValue(Integer.valueOf(i));
        }
    }

    public EnterFormatLiveTask(InterfaceC2277881Dz5 formatLifecycleDispatcher, FormatLiveServiceLogic formatLiveServiceLogic, FormatLiveLogServiceLogic formatLiveLogServiceLogic, Context context) {
        Intrinsics.checkNotNullParameter(formatLifecycleDispatcher, "formatLifecycleDispatcher");
        Intrinsics.checkNotNullParameter(formatLiveServiceLogic, "formatLiveServiceLogic");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = formatLifecycleDispatcher;
        this.LIZJ = formatLiveServiceLogic;
        this.LIZLLL = formatLiveLogServiceLogic;
        this.LJ = context;
    }
}
