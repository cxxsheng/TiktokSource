package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703870uKc extends C577040MdP<RedPacketContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703870uKc(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C1703570uK8(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 74) {
            return false;
        }
        try {
            BaseRedPacketContent baseRedPacketContent = (BaseRedPacketContent) GsonUtil.LJ(BaseRedPacketContent.class, eachMsg.getContent());
            if (baseRedPacketContent == null || ABManager.getInstance().getIntValue(true, "awepay_ug_red_packet_card", 31744, 0) != 1) {
                return false;
            }
            C1AYX c1ayx = RedPacketType.Companion;
            Integer numValueOf = Integer.valueOf(baseRedPacketContent.getRedPacketType());
            c1ayx.getClass();
            if (!C1AYX.LJ(numValueOf)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.sha152", "res5", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
