package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.PetAIMessageLogStatu;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703350uJm {
    public final Message LIZ;
    public final PetAIMessageLogStatu LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public C1703350uJm(Message message, PetAIMessageLogStatu showStatus, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(showStatus, "showStatus");
        this.LIZ = message;
        this.LIZIZ = showStatus;
        this.LIZJ = z;
        this.LIZLLL = "avatar";
    }
}
