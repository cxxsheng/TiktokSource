package X;

import com.bytedance.android.livesdk.event.ISendCommentEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1951307ds {
    public static <T> T LIZ(ISendCommentEvent iSendCommentEvent, String key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t3 = (T) iSendCommentEvent.getArgs().get(key);
        if (t3 != null) {
            return t3;
        }
        return t2;
    }
}
