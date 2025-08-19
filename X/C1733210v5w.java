package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0v5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733210v5w extends AbstractC1712030uXm {
    /* JADX WARN: Multi-variable type inference failed */
    public final Integer LJIILL() {
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent != null) {
            return iMGameShareInviteContent.getGameId();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIIZILJ() {
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent != null && (extra = iMGameShareInviteContent.getExtra()) != null) {
            return extra.get("link_id");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIJ() {
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent != null && (extra = iMGameShareInviteContent.getExtra()) != null) {
            return extra.get("room_type");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIJJ() {
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent != null && (extra = iMGameShareInviteContent.getExtra()) != null) {
            return extra.get("user_name");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIJJLI() {
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent != null && (extra = iMGameShareInviteContent.getExtra()) != null) {
            return extra.get("user_rank");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIL() {
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent != null && (extra = iMGameShareInviteContent.getExtra()) != null) {
            return extra.get("user_tag");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIILJJIL() {
        String str;
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent != null && (extra = iMGameShareInviteContent.getExtra()) != null) {
            str = extra.get("download_title_hint");
        } else {
            str = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            return str;
        }
        return LJIJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIJI() {
        String str;
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent != null && (extra = iMGameShareInviteContent.getExtra()) != null) {
            str = extra.get("title_hint");
        } else {
            str = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            return str;
        }
        IMGameShareInviteContent iMGameShareInviteContent2 = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent2 == null) {
            return null;
        }
        return iMGameShareInviteContent2.getTitle(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIILLIIL() {
        Integer numValueOf;
        Map<String, String> extra;
        IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) this.LIZIZ;
        String str = null;
        if (iMGameShareInviteContent != null && (extra = iMGameShareInviteContent.getExtra()) != null) {
            str = extra.get("invite_type");
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            return str;
        }
        IMGameShareInviteContent iMGameShareInviteContent2 = (IMGameShareInviteContent) this.LIZIZ;
        if (iMGameShareInviteContent2 != null && (numValueOf = Integer.valueOf(iMGameShareInviteContent2.getShareFrom())) != null) {
            if (numValueOf.intValue() == 1) {
                return "from_camp";
            }
            if (numValueOf.intValue() == 0) {
                return "from_game";
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1733210v5w(final Message msg) {
        new C577040MdP<IMGameShareInviteContent>(msg) { // from class: X.0uXm
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(msg);
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0MXR, X.InterfaceC573180MTh
            public final boolean LIZ(Message eachMsg) {
                Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
                try {
                    JSONObject jSONObject = new JSONObject(eachMsg.getContent());
                    int iOptInt = jSONObject.optInt("share_from", -1);
                    int iOptInt2 = jSONObject.optInt("version_code", -1);
                    if ((iOptInt == 0 || iOptInt == 1) && iOptInt2 >= 1) {
                        return true;
                    }
                    return false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.gam34.bas202", "res5", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LIZLLL(new Exception(FormatExtensionKtKt.toJSONString(eachMsg), e), true);
                    return false;
                }
            }
        };
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100040)) {
            return new C1703500uK1(injectionAware, this);
        }
        return LJFF(injectionAware);
    }
}
