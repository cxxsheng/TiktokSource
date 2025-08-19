package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579240r5b implements IInterceptor {
    public final OnMessageDuplicateListener a;
    public final Map<Long, C1579250r5c> b;

    public C1579240r5b(OnMessageDuplicateListener onMessageDuplicateListener) {
        Intrinsics.checkNotNullParameter(onMessageDuplicateListener, "onMessageDuplicateListener");
        this.a = onMessageDuplicateListener;
        this.b = new LinkedHashMap();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        if (iMessage == null) {
            return false;
        }
        long jLIZIZ = C1579100r5N.LIZIZ(iMessage);
        if (jLIZIZ <= 0) {
            return false;
        }
        C1579250r5c c1579250r5c = (C1579250r5c) ((LinkedHashMap) this.b).get(Long.valueOf(jLIZIZ));
        if (c1579250r5c == null) {
            c1579250r5c = new C1579250r5c(this.a);
            this.b.put(Long.valueOf(jLIZIZ), c1579250r5c);
        }
        return c1579250r5c.onMessage(iMessage);
    }
}
