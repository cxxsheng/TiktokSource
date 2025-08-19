package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2258311DKo implements C1DHO {
    public int LIZ;

    @Override // X.C1DHO
    public final int LIZ(List<? extends IMessage> messages, InterfaceC2257391DHa dispatcher) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!(!messages.isEmpty())) {
            messages = null;
        }
        int i = 0;
        if (messages != null) {
            Iterator<? extends IMessage> it = messages.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IMessage next = it.next();
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                dispatcher.onMessage(next);
                i++;
                if (SystemClock.uptimeMillis() - jUptimeMillis2 > this.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a message has timeout!!! ");
                    sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
                    sb.append("ms ,");
                    sb.append(next.getClass());
                    StringBuilderCache.release(sb);
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis > this.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("messageList dispatch has timeout!!! ");
                    sb2.append(SystemClock.uptimeMillis() - jUptimeMillis);
                    sb2.append("ms");
                    StringBuilderCache.release(sb2);
                    break;
                }
            }
        }
        return i;
    }
}
