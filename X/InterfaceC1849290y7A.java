package X;

import android.content.Context;
import com.bd.im.model.IIMContact;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBConversationUnreadResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.List;
import java.util.Map;

/* renamed from: X.0y7A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1849290y7A {
    void LIZLLL();

    boolean LJ();

    boolean LJFF();

    void LJI(int i, String str, String str2, String str3, String str4);

    String LJII(Aweme aweme);

    void LJIIIIZZ(String str, String str2, String str3, String str4, String str5, List<? extends IIMContact> list);

    String LJIIIZ(int i, Long l, String str, String str2, String str3);

    boolean LJIIJ();

    String LJIIJJI(Aweme aweme);

    CSBConversationUnreadResult LJIIL(CSBConversationModel cSBConversationModel);

    String LJIILIIL(Schema schema, String str, String str2, String str3);

    void LJIILJJIL();

    void LJIILL(Context context, String str, Map<String, String> map, C16BF c16bf);

    void LJIILLIIL();

    void LJIIZILJ();

    void LJIJ();

    void LJIJI();

    void LJIJJ();

    void LJIJJLI(String str, Message message, ShareAwemeContent shareAwemeContent);

    void LJIL();

    void LJJ();

    void LJJI();

    void LJJIFFI();

    void LJJII();

    void LJJIII(IIMContact iIMContact, String str, String str2, String str3);

    String LJJIIJ(int i, String str, String str2, String str3, Long l);

    void LJJIIJZLJL();

    void LJJIIZ(int i, String str, String str2, String str3);

    void LJJIIZI();

    void LJJIJ();

    boolean isLiveRoomCartShow();

    Object onReceiveMessage(String str);
}
