package X;

import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.List;

/* renamed from: X.0rTR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1594020rTR {
    public static final C1577500r2n LLLII = C1577500r2n.LIZ;

    boolean LIZIZ();

    List<String> LIZJ();

    String LIZLLL();

    String LJ();

    boolean LJFF();

    int LJI();

    boolean LJII();

    boolean LJIIIIZZ();

    CharSequence getChatContent();

    ScreenChatMessageContentExt getContentExt();

    ILandscapeAreaCommon getLandscapeAreaCommon();

    C07SQ getMedal();

    IBaseLiveMessage getMessage();

    long getMessageId();

    int getScore();

    IBaseUser getUserInfo();

    boolean isHot();

    boolean isSelfSendFake();
}
