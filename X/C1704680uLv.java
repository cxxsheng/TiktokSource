package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0uLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704680uLv extends C577040MdP<EnterpriseIMCustomerServiceContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704680uLv(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100033)) {
            return new C1704540uLh(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 93) {
            try {
                int iOptInt = new JSONObject(eachMsg.getContent()).optInt("aweType");
                EnterpriseMessageCardType.Companion.getClass();
                if (C1704880uMF.LIZ(iOptInt) == EnterpriseMessageCardType.CUSTOM_INFORMATION_INPUT) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.en.cus4.ent86", "res5", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
