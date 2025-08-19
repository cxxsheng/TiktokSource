package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.VSShowChatMessageCommentRoleConfig;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentMedal;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.LandscapeAreaCommonIm;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.ShowChatMessage")
/* renamed from: X.0A6W, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6W extends BaseLiveMessage implements C07SE {

    @SerializedName("episode_id")
    public Long a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    @SerializedName("agree_msg_id")
    public long c;

    @SerializedName("visible_to_sender")
    public boolean d;

    @SerializedName("user")
    public User e;

    @SerializedName("public_area_common")
    public PublicAreaCommon f;

    @SerializedName("landscape_area_common")
    public LandscapeAreaCommonIm g;

    @SerializedName("official_comment_config")
    public C0A6Y h;

    @SerializedName("background_image")
    public ImageModel i;

    @SerializedName("gift_image")
    public ImageModel j;

    @SerializedName("font_color_value")
    public List<String> k;

    @SerializedName("comment_role")
    public VSShowChatMessageCommentRoleConfig l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("medal")
    public CommentMedal f1340m;

    @SerializedName("effect_type")
    public long n;

    @SerializedName("priority_level")
    public int o;
    public boolean p;

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public final boolean canPin() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ Map getBuriedPoint() {
        return IChatMessage.CC.$default$getBuriedPoint(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public final /* bridge */ /* synthetic */ IPublicAreaCommon getCommonArea() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public final long getPinCommenterId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ long getPinMessageShowArea() {
        return IChatMessage.CC.$default$getPinMessageShowArea(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ IBaseUser getPinUser() {
        return getChatUserInfo();
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public final IText getRichText() {
        return null;
    }

    @Override // X.C07SE
    public final void setMsgId(String str) {
    }

    @Override // X.C07SE
    public final List<String> LIZJ() {
        return this.k;
    }

    @Override // X.C07SE
    public final VSShowChatMessageCommentRoleConfig LJIJJLI() {
        return this.l;
    }

    @Override // X.C07SE
    public final long getAgreeMsgId() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public final String getChatContent() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public final IBaseUser getChatUserInfo() {
        return this.e;
    }

    public final String getContent() {
        return this.b;
    }

    @Override // X.C07SE
    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
        return this.g;
    }

    @Override // X.C07SE
    public final C07SQ getMedal() {
        return this.f1340m;
    }

    @Override // X.C07SE
    public final C0A6Y getOfficialCommentConfig() {
        return this.h;
    }

    @Override // X.C07SE
    public final IBaseUser getUserInfo() {
        return this.e;
    }

    @Override // X.C07SE
    public final boolean isSelfSendFake() {
        return this.p;
    }

    public final boolean isVisibleToSender() {
        return this.d;
    }

    public C0A6W() {
        this.type = MessageType.VS_CHAT;
    }

    @Override // X.C07SE
    public final boolean LIZIZ() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public final long getPinBaseMessageId() {
        return getMessageId();
    }

    @Override // X.C07SE
    public final User getUserInfo() {
        return this.e;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        if (this.e != null && !StringUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSShowChatMessage{episodeId=");
        sb.append(this.a);
        sb.append(", content='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", agreeMsgId=");
        sb.append(this.c);
        sb.append(", visibleToSender=");
        sb.append(this.d);
        sb.append(", userInfo=");
        sb.append(this.e);
        sb.append(", publicAreaCommon=");
        sb.append(this.f);
        sb.append(", landscapeAreaCommon=");
        sb.append(this.g);
        sb.append(", background=");
        sb.append(this.i);
        sb.append(", giftImage=");
        sb.append(this.j);
        sb.append(", colorValueList=");
        sb.append(this.k);
        sb.append(", chatPriorityLevel=");
        sb.append(this.o);
        sb.append(", isSelfSendFake=");
        sb.append(this.p);
        sb.append(", isLocalInsertMsg=");
        sb.append(this.isLocalInsertMsg);
        sb.append(", localTimestamp=");
        sb.append(this.localTimestamp);
        sb.append(", baseMessage=");
        sb.append(getBaseMessage());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C07SE
    public final void LJIIIIZZ(long j) {
        this.n = j;
    }

    @Override // X.C07SE
    public final void LJIIIZ(List<String> list) {
        this.k = list;
    }

    @Override // X.C07SE
    public final void LJIL(long j) {
        this.c = j;
    }

    @Override // X.C07SE
    public final void setContent(String str) {
        this.b = str;
    }

    @Override // X.C07SE
    public final void setSelfSendFake(boolean z) {
        this.p = true;
    }

    @Override // X.C07SE
    public final void LJIILL(long j) {
        this.a = Long.valueOf(j);
    }

    @Override // X.C07SE
    public final void LJFF(AnonymousClass0757 anonymousClass0757) {
        if (anonymousClass0757 instanceof VSShowChatMessageCommentRoleConfig) {
            this.l = (VSShowChatMessageCommentRoleConfig) anonymousClass0757;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C07SE
    public final void LJIIJJI(ILandscapeAreaCommonApi iLandscapeAreaCommonApi) {
        if (iLandscapeAreaCommonApi instanceof LandscapeAreaCommonIm) {
            this.g = (LandscapeAreaCommonIm) iLandscapeAreaCommonApi;
        }
    }

    @Override // X.C07SE
    public final void setBackground(IImageModel iImageModel) {
        if (iImageModel instanceof ImageModel) {
            this.i = (ImageModel) iImageModel;
        }
    }

    @Override // X.AbstractC1602990rhu, X.C07SE
    public final void setBaseMessage(ICommonMessageData iCommonMessageData) {
        this.baseMessage = (CommonMessageData) ModelUtilsKt.LIZ(CommonMessageData.class, this.baseMessage);
    }

    @Override // X.C07SE
    public final void setUserInfo(IBaseUser iBaseUser) {
        if (iBaseUser instanceof User) {
            this.e = (User) iBaseUser;
        }
    }
}
