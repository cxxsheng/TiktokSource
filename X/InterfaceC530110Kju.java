package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import io.reactivex.Observable;

/* renamed from: X.0Kju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC530110Kju {
    boolean LIZ(Message message);

    Observable<UrlModel> LIZIZ(String str, String str2, String str3);

    boolean LIZJ();

    boolean LIZLLL(Conversation conversation);

    void LJ(String str);

    boolean LJFF(Long l);

    void LJI();

    byte[] getAiChatContext(Conversation conversation, Message message);
}
