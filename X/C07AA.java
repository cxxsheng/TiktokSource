package X;

import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07AA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07AA extends C07AB {
    public final Throwable LIZLLL;

    public final String toString() {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserUpdateFailedEvent(reason=");
        sb.append(this.LIZ);
        sb.append(", isUpdateSuccess=");
        sb.append(this.LIZIZ);
        sb.append("), error=");
        Throwable th = this.LIZLLL;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07AA(UpdateUserReason updateReason, Throwable th) {
        super(updateReason, false);
        Intrinsics.checkNotNullParameter(updateReason, "updateReason");
        this.LIZLLL = th;
    }
}
