package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703880uKd extends C577040MdP<RedPacketContent> {
    public static final /* synthetic */ int LJII = 0;

    @Override // X.C577040MdP, X.C0MXR
    public final Object LIZLLL() {
        return LJ();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIIL */
    public final BaseContent LIZLLL() {
        return LJ();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final RedPacketContent LJ() {
        BaseRedPacketContent baseRedPacketContentLIZ = C1703860uKb.LIZ(this.LIZ);
        if (baseRedPacketContentLIZ instanceof RedPacketContent) {
            return (RedPacketContent) baseRedPacketContentLIZ;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703880uKd(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C1703640uKF(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        String coverUrl;
        BaseRedPacketContent baseRedPacketContent = (BaseRedPacketContent) baseContent;
        if (baseRedPacketContent != null && (coverUrl = baseRedPacketContent.getCoverUrl()) != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(coverUrl));
            return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(urlModel, null, null, null, Bitmap.Config.RGB_565, false, false, null, null, false, null, null, 8174));
        }
        return null;
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 74 || eachMsg.getMsgType() == 140) {
            try {
                BaseRedPacketContent baseRedPacketContent = (BaseRedPacketContent) GsonUtil.LJ(BaseRedPacketContent.class, eachMsg.getContent());
                if (baseRedPacketContent == null) {
                    return false;
                }
                C1AYX c1ayx = RedPacketType.Companion;
                Integer numValueOf = Integer.valueOf(baseRedPacketContent.getRedPacketType());
                c1ayx.getClass();
                if (C1AYX.LJ(numValueOf)) {
                    if (ABManager.getInstance().getIntValue(true, "awepay_ug_red_packet_card", 31744, 0) != 1) {
                        return true;
                    }
                } else if (baseRedPacketContent.getType() != 14001) {
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.red38", "res5", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
