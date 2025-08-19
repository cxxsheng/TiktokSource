package X;

import com.bytedance.android.live.base.model.message.IRoomNoticeMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.MediaRoomNoticeMessage")
/* renamed from: X.09gU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2477109gU extends BaseLiveMessage implements IRoomNoticeMessage {

    @SerializedName("duration")
    public long a;

    @SerializedName("review_pass")
    public boolean b;

    @SerializedName("intro")
    public String c;

    @SerializedName("notice_title")
    public String d;

    @SerializedName("review_fail_text")
    public String e;
    public boolean f;

    @SerializedName("public_area_common")
    public PublicAreaCommon g;

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final String getIntro() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final String getNoticeTitle() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final String getReviewFailText() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final boolean isPassed() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final boolean isUpdate() {
        return this.f;
    }

    public C2477109gU() {
        this.type = MessageType.ROOM_NOTICE_MESSAGE;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final long getMillsDuration() {
        return this.a * 1000;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.g == null) {
            this.g = new PublicAreaCommon();
        }
        return this.g;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (StringUtils.isEmpty(this.c) && StringUtils.isEmpty(this.e)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final void setIntro(String str) {
        this.c = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final void setNoticeTitle(String str) {
        this.d = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomNoticeMessage
    public final void setUpdate(boolean z) {
        this.f = z;
    }
}
