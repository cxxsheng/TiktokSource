package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709470uTe implements InterfaceC1709500uTh {
    public final SessionInfo LIZ;
    public final Message LIZIZ;
    public final InterfaceC1709500uTh LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final Conversation LJFF;

    @Override // X.InterfaceC1709500uTh
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJFF() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJII() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIIJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIILL() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIILLIIL() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIJI() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIJJ() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIJJLI() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIL() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJJI() {
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIILJJIL() {
        return this.LIZJ.LJIILJJIL();
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean x0() {
        return C574420MYb.LIZ(this);
    }

    public final boolean LJJII() {
        if (!this.LIZLLL && !CommonExtKt.LJJJLL(this.LIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIIJJI() {
        if (!LJJII() && this.LIZJ.LJIIJJI()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIIL() {
        if (!LJJII() && this.LIZJ.LJIIL() && !LJJIII()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJJIFFI() {
        if (!LJJII() && this.LIZJ.LJJIFFI() && !LJJIII()) {
            return true;
        }
        return false;
    }

    public final boolean LJJIII() {
        SessionInfo sessionInfo;
        if (!ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ() || (sessionInfo = this.LIZ) == null || sessionInfo.isConsultChat()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJJ() {
        SessionInfo sessionInfo;
        if ((!LJIIL() && !LJIILJJIL()) || !this.LIZJ.LJJ()) {
            return false;
        }
        String[] strArr = C0MWX.LIZ;
        if (ArraysKt___ArraysKt.contains(C0MWX.LIZ, String.valueOf(this.LIZIZ.getMsgType())) || (sessionInfo = this.LIZ) == null || sessionInfo.isConsultChat() || LJJIII()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1709500uTh
    public final boolean LJIILIIL() {
        Boolean boolValueOf;
        if (!LJJII() && ((this.LIZIZ.getMsgStatus() == 2 || this.LIZIZ.getMsgStatus() == 5) && !this.LJ && this.LIZJ.LJIILIIL() && !C1719030uj4.LIZ(this.LJFF) && !LJJIII())) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgId: ");
        sb.append(this.LIZIZ.getMsgId());
        sb.append(", textInvalid: ");
        sb.append(this.LIZLLL);
        sb.append(", needCracking: ");
        sb.append(CommonExtKt.LJJJLL(this.LIZIZ));
        sb.append(", refDisable, ");
        sb.append(this.LJ);
        sb.append(", msgStatus: ");
        sb.append(this.LIZIZ.getMsgStatus());
        sb.append(", isEnterpriseChat(): ");
        SessionInfo sessionInfo = this.LIZ;
        if (sessionInfo != null) {
            boolValueOf = Boolean.valueOf(sessionInfo.isEnterpriseChat());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", delegate.showReply(): ");
        sb.append(this.LIZJ.LJIILIIL());
        sb.append(' ');
        IMLog.i("PopWindow_No_Reply_Button", StringBuilderCache.release(sb));
        return false;
    }

    public C1709470uTe(SessionInfo sessionInfo, Message currentMsg, BaseContent baseContent, InterfaceC1709500uTh delegate) {
        boolean z;
        String conversationId;
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = sessionInfo;
        this.LIZIZ = currentMsg;
        this.LIZJ = delegate;
        if (C1709480uTf.LIZ(baseContent) && !currentMsg.isSelf()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZLLL = z;
        if (sessionInfo == null || !sessionInfo.isGroupChat()) {
            PrivateConfigManager.LJIIIIZZ(sessionInfo);
        }
        this.LJ = Intrinsics.areEqual(ProfileManager.VERSION, currentMsg.getExt().get("a:disable_ref_msg"));
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        this.LJFF = c20433414qfLIZ.LJII(conversationId);
    }
}
