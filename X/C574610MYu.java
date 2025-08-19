package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDoShineMsgSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNewDoShineDefaultTextChangeSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanCardContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574610MYu extends C577040MdP<XPlanCardContent> {
    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final XPlanCardContent LJ() {
        XPlanCardContent xPlanCardContent = (XPlanCardContent) super.LJ();
        if (xPlanCardContent != null) {
            Message message = this.LIZ;
            Intrinsics.checkNotNullParameter(message, "message");
            try {
                XPlanCardContent xPlanCardContent2 = (XPlanCardContent) GsonUtil.LJ(XPlanCardContent.class, message.getExt().get("a:1128_default_card"));
                if (xPlanCardContent2 != null) {
                    xPlanCardContent.setTitle(xPlanCardContent2.getTitle());
                    xPlanCardContent.setIcon(xPlanCardContent2.getIcon());
                    xPlanCardContent.setInstalledDesc(xPlanCardContent2.getInstalledDesc());
                    xPlanCardContent.setUnInstallDesc(xPlanCardContent2.getUnInstallDesc());
                    xPlanCardContent.setSourceTitle(xPlanCardContent2.getSourceTitle());
                    xPlanCardContent.setHint(xPlanCardContent2.getHint());
                    xPlanCardContent.setEvent(xPlanCardContent2.getEvent());
                    return xPlanCardContent;
                }
                C559630LqQ.LJI(new NullPointerException("defaultCardContent null"), false, false, 14);
                return xPlanCardContent;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.xpl1.xpl2", "pacon2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return xPlanCardContent;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574610MYu(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100043)) {
            return new C574560MYp(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        boolean z;
        boolean z2;
        C0MZ4 c0mz4LIZ;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        boolean zLJIIJJI = C1736770vBg.LJIIJJI(eachMsg);
        if (eachMsg.getMsgType() == 503) {
            z = true;
        } else {
            z = false;
        }
        if (!C1731290v2q.LJIIJJI(eachMsg) || ((c0mz4LIZ = ImDoShineMsgSettings.LIZ(eachMsg.getMsgType())) != null && c0mz4LIZ.LJ())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (zLJIIJJI && !z && !z2 && C574620MYv.LIZ(eachMsg) && !ImNewDoShineDefaultTextChangeSwitchSetting.LIZ()) {
            return true;
        }
        return false;
    }
}
