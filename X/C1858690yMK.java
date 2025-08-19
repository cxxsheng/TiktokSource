package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yMK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858690yMK extends IMBaseSession {
    public static final /* synthetic */ int A = 0;
    public transient Conversation w;

    @SerializedName("sp_uid")
    public String x;

    @SerializedName("sp_secUid")
    public String y;
    public String z;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession, X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return "cusser_custom_box";
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return 44;
    }

    @Override // X.AbstractC1859050yMu
    public final boolean LJJIIZI() {
        return true;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: X.0KHI
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                if (i != 1 && i != 2) {
                    return;
                }
                C1858020yLF.LIZ(context, C1858710yMM.LIZ, null, null);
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
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d82);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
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
        String spName;
        String string;
        WebcastSpInfo webcastSpInfo;
        Conversation conversation = this.w;
        if (conversation != null && (lastMessage = conversation.getLastMessage()) != null) {
            if (lastMessage.isSelf()) {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d83);
            } else {
                C0FF8 c0ff8 = new C0FF8();
                String str = this.x;
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = str;
                userRequestParam.LIZIZ = this.y;
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                UserRequestParam userRequestParam2 = c0ff8.LIZ;
                userRequestParam2.LJ = "staff-box-content";
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam2);
                Context contextLIZJ = C1740710vI2.LIZJ();
                Object[] objArr = new Object[1];
                if (iMUserLJJ == null || (webcastSpInfo = iMUserLJJ.getWebcastSpInfo()) == null || (spName = webcastSpInfo.getSpName()) == null) {
                    spName = "";
                }
                objArr[0] = spName;
                string = contextLIZJ.getString(R.string.__res_0x7f113d7f, objArr);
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
        if (!(obj instanceof C1858690yMK)) {
            return false;
        }
        C1858690yMK c1858690yMK = (C1858690yMK) obj;
        if (TextUtils.equals(this.z, c1858690yMK.z) && TextUtils.equals(LJIIIZ(), c1858690yMK.LJIIIZ()) && TextUtils.equals(LJFF(), c1858690yMK.LJFF()) && LJIL() == c1858690yMK.LJIL() && LJJII() == c1858690yMK.LJJII()) {
            return true;
        }
        return false;
    }
}
