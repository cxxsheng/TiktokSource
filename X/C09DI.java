package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09DI, reason: invalid class name */
/* loaded from: classes45.dex */
public class C09DI {
    public final SessionInfo LIZ;

    public C09DI(Context context, SessionInfo currentSessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentSessionInfo, "currentSessionInfo");
        this.LIZ = currentSessionInfo;
    }
}
