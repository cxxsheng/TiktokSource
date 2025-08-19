package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.IRoomIntroMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorLocationPoiInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.service.com.bytedance.android.livesdkapi.message.AppointmentInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.im.RoomIntroMessage")
/* renamed from: X.0AKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265080AKh extends BaseLiveMessage implements IRoomIntroMessage {

    @SerializedName("user")
    public User a;

    @SerializedName("style")
    public int b;

    @SerializedName("intro")
    public String c;

    @SerializedName("label")
    public List<String> d;

    @SerializedName("intro_labels")
    public List<RoomIntroLabel> e;

    @IgnoreProtoFieldCheck
    public List<IRoomIntroLabel> f;

    @SerializedName("intro_video_item_id")
    public Long g;

    @SerializedName("intro_video_title")
    public String h;
    public User i;

    @SerializedName("public_area_common")
    public PublicAreaCommon j;

    @SerializedName("poi_enabled")
    public boolean k;

    @SerializedName("appointment_info")
    public AppointmentInfo l;

    /* renamed from: m, reason: collision with root package name */
    @IgnoreProtoFieldCheck
    public Boolean f1345m;

    @IgnoreProtoFieldCheck
    public C0AQP n;

    @IgnoreProtoFieldCheck
    public boolean o;

    @SerializedName("anchor_location_poi_info")
    public AnchorLocationPoiInfo p;

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final IBaseUser getCurrentUser() {
        return this.i;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final String getIntro() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final int getStyle() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final IBaseUser getUser() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final Long getVideoId() {
        return this.g;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final String getVideoTitle() {
        return this.h;
    }

    public C265080AKh() {
        this.type = MessageType.ROOM_INTRO_MESSAGE;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (this.o) {
            return true;
        }
        return !StringUtils.isEmpty(this.c);
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.j == null) {
            this.j = new PublicAreaCommon();
        }
        return this.j;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final List<IRoomIntroLabel> getLabelV2() {
        if (this.f == null) {
            if (this.e == null) {
                this.f = new ArrayList();
            } else {
                this.f = new ArrayList(this.e);
            }
        }
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final IImageModel getAvatar() {
        User user = this.i;
        if (user != null && user.getAvatarThumb() != null) {
            return this.i.getAvatarThumb();
        }
        User user2 = this.a;
        if (user2 != null && user2.getAvatarThumb() != null) {
            return this.a.getAvatarThumb();
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final void setIntro(String str) {
        this.c = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomIntroMessage
    public final void setCurrentUser(IBaseUser iBaseUser) {
        this.i = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
    }
}
