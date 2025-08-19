package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.AdminPrivilegeMessage")
/* renamed from: X.07Eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1870807Eh extends BaseLiveMessage {

    @SerializedName("data")
    public C07J1 a;

    public C1870807Eh() {
        this.type = MessageType.ADMIN_PRIVILEGE_CHANGE;
    }

    public final String toString() {
        String str;
        C07J1 c07j1 = this.a;
        if (c07j1 == null) {
            return "AdminPrivilegeMessage(info=null)";
        }
        int i = c07j1.LIZIZ;
        String string = "";
        if (i == 1) {
            str = "1(ADD)";
        } else if (i == 2) {
            str = "2(REMOVE)";
        } else if (i != 3) {
            str = "";
        } else {
            str = "3(UPDATE)";
        }
        List<Integer> list = c07j1.LIZJ;
        if (list != null) {
            string = list.toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdminPrivilegeMessage(info=AdminPrivilegeStruct(privilege=");
        sb.append(this.a.LIZ);
        sb.append(", op=");
        sb.append(str);
        sb.append(", curPrivileges=");
        sb.append(string);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }
}
