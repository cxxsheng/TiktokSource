package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yMJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858680yMJ extends IMBaseSession {
    public static final /* synthetic */ int A = 0;
    public transient Conversation w;

    @SerializedName("sp_uid")
    public String x;

    @SerializedName("sp_secUid")
    public String y;
    public String z;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession, X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return "consult_staff_box";
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return 45;
    }

    @Override // X.AbstractC1859050yMu
    public final boolean LJJIIZI() {
        return true;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: X.0yML
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                String strLJJLIL;
                String strLJJLIIJ;
                if (i != 1 && i != 2) {
                    return;
                }
                if (abstractC1859050yMu instanceof C1858680yMJ) {
                    C1858680yMJ c1858680yMJ = (C1858680yMJ) abstractC1859050yMu;
                    strLJJLIL = c1858680yMJ.LJJLIL();
                    strLJJLIIJ = c1858680yMJ.LJJLIIJ();
                } else {
                    strLJJLIL = null;
                    strLJJLIIJ = null;
                }
                C1858020yLF.LIZ(context, C1858710yMM.LIZIZ, strLJJLIL, strLJJLIIJ);
            }
        };
    }

    public final String LJJLIIJ() {
        return this.y;
    }

    public final String LJJLIL() {
        return this.x;
    }

    @Override // X.AbstractC1859050yMu
    public final String LJIIIZ() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114982);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean LJJLL() {
        if (C1748690vUu.LIZ(this.x) && C1748690vUu.LIZ(this.y)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1859050yMu
    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = super.hashCode() * 31;
        String str = this.z;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    @Override // X.AbstractC1859050yMu
    public final String LJFF() {
        Message lastMessage;
        String nickName;
        String string;
        Conversation conversation = this.w;
        if (conversation != null && (lastMessage = conversation.getLastMessage()) != null) {
            if (lastMessage.isSelf()) {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d83);
            } else {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(lastMessage.getSender());
                c0ff8.LIZ.LIZIZ = lastMessage.getSecSender();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "staff-box-content";
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                Context contextLIZJ = C1740710vI2.LIZJ();
                Object[] objArr = new Object[1];
                if (iMUserLJJ == null || (nickName = iMUserLJJ.getNickName()) == null) {
                    nickName = "";
                }
                objArr[0] = nickName;
                string = contextLIZJ.getString(R.string.__res_0x7f113d84, objArr);
            }
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    public final void LJJLJ(String str) {
        this.y = str;
    }

    public final void LJJLJLI(String str) {
        this.x = str;
    }

    @Override // X.AbstractC1859050yMu
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1858680yMJ)) {
            return false;
        }
        C1858680yMJ c1858680yMJ = (C1858680yMJ) obj;
        if (TextUtils.equals(this.z, c1858680yMJ.z) && TextUtils.equals(LJIIIZ(), c1858680yMJ.LJIIIZ()) && TextUtils.equals(LJFF(), c1858680yMJ.LJFF()) && LJIL() == c1858680yMJ.LJIL() && LJJII() == c1858680yMJ.LJJII()) {
            return true;
        }
        return false;
    }
}
