package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IDiggMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;

@ProtoMessage("webcast.im.DiggMessage")
/* renamed from: X.09q6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2536709q6 extends BaseLiveMessage implements IDiggMessage {

    @SerializedName("color")
    public int a;

    @SerializedName("user")
    public User b;

    @SerializedName("icon")
    public String c;

    @Override // com.bytedance.android.live.base.model.message.IDiggMessage
    public final IBaseUser getUser() {
        return this.b;
    }

    public C2536709q6() {
        this.type = MessageType.DIGG;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IDiggMessage
    public final String getActionContentForAnchor() {
        return C1621630sBy.LJJIII(R.string.__res_0x7f119531);
    }

    @Override // com.bytedance.android.live.base.model.message.IDiggMessage
    public final String getActionContentForAudience() {
        return C1621630sBy.LJJIII(R.string.__res_0x7f119533);
    }

    @Override // com.bytedance.android.live.base.model.message.IDiggMessage
    public final User getUser() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IDiggMessage
    public final boolean isCurUser(IBaseUser iBaseUser) {
        if (iBaseUser == null || this.b == null || !iBaseUser.getUserIdCompat().LIZ() || !this.b.getUserIdCompat().LIZ() || "0".equals(iBaseUser.getIdString()) || "0".equals(this.b.getIdString())) {
            return false;
        }
        return TextUtils.equals(iBaseUser.getIdString(), this.b.getIdString());
    }
}
