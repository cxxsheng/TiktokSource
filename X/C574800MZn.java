package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574800MZn {
    public final FragmentActivity LIZ;
    public final SessionInfo LIZIZ;
    public final Message LIZJ;
    public final RefMsgHint LIZLLL;
    public final List<Message> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C574800MZn) {
            return CheckNpe.checkEqual(((C574800MZn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareMergeRefClicker$RefParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C574800MZn(FragmentActivity activity, SessionInfo sessionInfo, Message message, RefMsgHint refMsgHint, List<Message> messages) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.LIZ = activity;
        this.LIZIZ = sessionInfo;
        this.LIZJ = message;
        this.LIZLLL = refMsgHint;
        this.LJ = messages;
    }
}
