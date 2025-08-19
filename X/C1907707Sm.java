package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.ReplayMessageTracer;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07Sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1907707Sm implements C07T4 {
    public final /* synthetic */ C07SR LIZ;

    public C1907707Sm(C07SR c07sr) {
        this.LIZ = c07sr;
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("barrage info: ");
        sb.append(str);
        ReplayMessageTracer.LIZIZ(StringBuilderCache.release(sb));
    }
}
