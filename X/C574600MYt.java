package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNewDoShineDefaultTextChangeSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanOeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574600MYt extends C577040MdP<XPlanOeVideoContent> {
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
    public final XPlanOeVideoContent LJ() {
        XPlanOeVideoContent xPlanOeVideoContent = (XPlanOeVideoContent) super.LJ();
        if (xPlanOeVideoContent != null) {
            Message message = this.LIZ;
            Intrinsics.checkNotNullParameter(message, "message");
            try {
                XPlanOeVideoContent xPlanOeVideoContent2 = (XPlanOeVideoContent) GsonUtil.LJ(XPlanOeVideoContent.class, message.getExt().get("a:1128_default_card"));
                if (xPlanOeVideoContent2 != null) {
                    xPlanOeVideoContent.setTitle(xPlanOeVideoContent2.getTitle());
                    xPlanOeVideoContent.setIcon(xPlanOeVideoContent2.getIcon());
                    xPlanOeVideoContent.setInstalledDesc(xPlanOeVideoContent2.getInstalledDesc());
                    xPlanOeVideoContent.setUnInstallDesc(xPlanOeVideoContent2.getUnInstallDesc());
                    xPlanOeVideoContent.setSourceTitle(xPlanOeVideoContent2.getSourceTitle());
                    xPlanOeVideoContent.setHint(xPlanOeVideoContent2.getHint());
                    xPlanOeVideoContent.setEvent(xPlanOeVideoContent2.getEvent());
                } else {
                    C559630LqQ.LJI(new NullPointerException("defaultCardContent null"), false, false, 14);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.xpl1.xpl2", "paoevicon2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            Map<String, String> ext = message.getExt();
            if (ext != null && ext.containsKey("a:oe_state")) {
                xPlanOeVideoContent.setOeState(ext.get("a:oe_state"));
            }
            xPlanOeVideoContent.setStoryVideoContent(C574620MYv.LJ(message));
            return xPlanOeVideoContent;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574600MYt(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C570620MJl(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (C1736770vBg.LJIIJJI(eachMsg) && C1731240v2l.LIZJ(eachMsg) && !C1729600v07.LJJIJIL(eachMsg) && !ImNewDoShineDefaultTextChangeSwitchSetting.LIZ()) {
            return true;
        }
        return false;
    }
}
