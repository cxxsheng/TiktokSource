package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uN5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1705400uN5 {
    public final int LIZ;
    public final Message LIZIZ;
    public final BaseContent LIZJ;
    public final SessionInfo LIZLLL;
    public final Map<String, String> LJ;

    public /* synthetic */ C1705400uN5(int i, Message message, BaseContent baseContent, SessionInfo sessionInfo) {
        this(i, message, baseContent, sessionInfo, null);
    }

    public C1705400uN5(int i, Message message, BaseContent baseContent, SessionInfo sessionInfo, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = i;
        this.LIZIZ = message;
        this.LIZJ = baseContent;
        this.LIZLLL = sessionInfo;
        this.LJ = map;
    }
}
