package X;

import android.graphics.Bitmap;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketGroupV2Content;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703900uKf extends C577040MdP<RedPacketGroupV2Content> {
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
    public final RedPacketGroupV2Content LJ() {
        int i = C1703880uKd.LJII;
        BaseRedPacketContent baseRedPacketContentLIZ = C1703860uKb.LIZ(this.LIZ);
        if (baseRedPacketContentLIZ instanceof RedPacketGroupV2Content) {
            return (RedPacketGroupV2Content) baseRedPacketContentLIZ;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703900uKf(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100014)) {
            return new C1703720uKN(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 140) {
            return false;
        }
        try {
            RedPacketGroupV2Content redPacketGroupV2Content = (RedPacketGroupV2Content) GsonUtil.LJ(RedPacketGroupV2Content.class, eachMsg.getContent());
            if (redPacketGroupV2Content == null || !StringUtilKt.isNotNullOrEmpty(redPacketGroupV2Content.getCoverId()) || redPacketGroupV2Content.getType() != 14000) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.red30", "res5", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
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
}
