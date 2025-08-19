package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.VSShowChatMessageCommentRoleConfig;
import java.util.List;

/* renamed from: X.07SE, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07SE extends IBaseLiveMessage, IChatMessage {
    boolean LIZIZ();

    List<String> LIZJ();

    void LJFF(AnonymousClass0757 anonymousClass0757);

    void LJIIIIZZ(long j);

    void LJIIIZ(List<String> list);

    void LJIIJJI(ILandscapeAreaCommonApi iLandscapeAreaCommonApi);

    void LJIILL(long j);

    VSShowChatMessageCommentRoleConfig LJIJJLI();

    void LJIL(long j);

    long getAgreeMsgId();

    ILandscapeAreaCommon getLandscapeAreaCommon();

    C07SQ getMedal();

    C0A6Y getOfficialCommentConfig();

    IBaseUser getUserInfo();

    boolean isSelfSendFake();

    void setBackground(IImageModel iImageModel);

    void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setContent(String str);

    void setMsgId(String str);

    void setSelfSendFake(boolean z);

    void setUserInfo(IBaseUser iBaseUser);
}
