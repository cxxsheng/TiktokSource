package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketExchangeContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703830uKY extends C577040MdP<RedPacketExchangeContent> {
    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final RedPacketExchangeContent LJ() {
        try {
            return (RedPacketExchangeContent) GsonUtil.LJ(RedPacketExchangeContent.class, this.LIZ.getContent());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.red11", "pacon2", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703830uKY(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100005)) {
            return new C1703550uK6(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        try {
            RedPacketExchangeContent redPacketExchangeContent = (RedPacketExchangeContent) GsonUtil.LJ(RedPacketExchangeContent.class, eachMsg.getContent());
            if (redPacketExchangeContent == null || eachMsg.getMsgType() != 140 || redPacketExchangeContent.getType() != 14001) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.red11", "res5", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return false;
        }
    }
}
