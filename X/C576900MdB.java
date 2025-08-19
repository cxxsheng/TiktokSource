package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0MdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C576900MdB extends C577040MdP<DirectInviteContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C576900MdB(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public boolean LJIILJJIL(int i) {
        boolean z;
        if (i == 7805) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C576920MdD(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 78) {
            try {
                int iOptInt = new JSONObject(eachMsg.getContent()).optInt("aweType");
                if (PlatformAbility.LIZIZ.getRelation().LJJJJ(Integer.valueOf(iOptInt))) {
                    if (LJIILJJIL(iOptInt)) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.inv10.dir8", "res5", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
