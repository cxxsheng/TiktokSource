package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.ActionMultiThreadMode;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import java.util.List;

/* renamed from: X.0udR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1715540udR<RESULT> {
    boolean LIZ(Conversation conversation, List<Message> list, RESULT result, PreloadScene preloadScene);

    ActionMultiThreadMode LIZIZ(PreloadScene preloadScene);

    RESULT LIZJ(Conversation conversation, List<Message> list, RESULT result, PreloadScene preloadScene);

    boolean LIZLLL(Conversation conversation, RESULT result);

    String name();
}
