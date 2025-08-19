package com.bytedance.android.live.liveinteract.utils;

import X.C0BYR;
import X.C0BZ6;
import X.C0C07;
import X.C0C58;
import X.C1637570sbg;
import X.C289910BHu;
import X.C297730Bey;
import X.C307650Buy;
import X.C309360Bxj;
import X.C312800C7v;
import X.C313820CBt;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC294910BaQ;
import X.InterfaceC307050Bu0;
import X.InterfaceC309940Byf;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS17S0010000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes52.dex */
public final class PaidQueueUtilKt {
    public static final boolean LIZ() {
        Integer numLIZ = C0C07.LLILZ.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL() {
        IRoom value;
        String anchorAbValue;
        Integer intOrNull;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || (anchorAbValue = value.getAnchorAbValue("support_multiple_add_price")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(anchorAbValue)) == null || intOrNull.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ() {
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ == null || !interfaceC309940ByfLIZ.isCurrentLinkPaid()) {
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ == null || !iVoiceChatGuestServiceLIZ.isCurrentLinkPaid()) {
                InterfaceC307050Bu0.T3.getClass();
                InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                if (interfaceC307050Bu0LIZ == null || !interfaceC307050Bu0LIZ.isCurrentLinkPaid()) {
                    return false;
                }
            }
        }
        IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
        if (iWaitingListUser != null && iWaitingListUser.getPaidAmount() > 0) {
            C297730Bey.h.getClass();
            InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
            if (interfaceC294910BaQLIZIZ != null && !interfaceC294910BaQLIZIZ.Cf()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZJ(ILinkPlayerInfoBridge linkPlayerInfo) {
        boolean z;
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ;
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        C297730Bey.h.getClass();
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ2 = C0BZ6.LIZIZ();
        if (interfaceC294910BaQLIZIZ2 != null && interfaceC294910BaQLIZIZ2.Cf()) {
            z = true;
        } else {
            z = false;
        }
        if ((z && LIZLLL() && linkPlayerInfo.getPaidAmount() > 0) || ((interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ()) != null && !interfaceC294910BaQLIZIZ.Cf() && linkPlayerInfo.getPaidAmount() > 0)) {
            return true;
        }
        return false;
    }

    public static final void LJ(IRoom room, boolean z, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Single<C941030aUE<C0BYR>> singleUpdatePaidQueueSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).updatePaidQueueSettings(room.getId(), z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(singleUpdatePaidQueueSettings.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS17S0010000_6(z, 5), 173), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(116), 173)));
        PluginProperty<Boolean> pluginProperty = C0C07.LLIZLLLIL;
        if (pluginProperty.LIZ().booleanValue()) {
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
    }
}
