package X;

import android.content.Context;
import com.bytedance.android.live.base.model.message.ISocialMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;

@ProtoMessage("webcast.im.SocialMessage")
/* renamed from: X.09kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2500209kD extends BaseLiveMessage implements ISocialMessage {

    @SerializedName("action")
    public long a;

    @SerializedName("user")
    public User b;

    @SerializedName("share_target")
    public String c;

    @SerializedName("share_type")
    public long d;

    @SerializedName("public_area_common")
    public PublicAreaCommon e;

    @IgnoreProtoFieldCheck
    @SerializedName("share_total_count")
    public long f;

    @IgnoreProtoFieldCheck
    @SerializedName(Scene.SCENE_SERVICE)
    public String g;

    @Override // com.bytedance.android.live.base.model.message.ISocialMessage
    public final long LJIIZILJ() {
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.message.ISocialMessage
    public final long getAction() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.ISocialMessage
    public final IBaseUser getUser() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.b;
    }

    public C2500209kD() {
        this.type = MessageType.SOCIAL;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.e == null) {
            this.e = new PublicAreaCommon();
        }
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.ISocialMessage
    public final String getActionContent() {
        Context contextLJI = C1621630sBy.LJI();
        int i = (int) this.a;
        if (i != 1) {
            if (i != 3) {
                return "";
            }
            return contextLJI.getResources().getString(R.string.__res_0x7f11a52f);
        }
        return contextLJI.getResources().getString(R.string.__res_0x7f11a523);
    }

    public final void LJIILJJIL(User user) {
        this.b = user;
    }

    @Override // com.bytedance.android.live.base.model.message.ISocialMessage
    public final void setAction(long j) {
        this.a = j;
    }
}
