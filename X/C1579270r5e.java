package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579270r5e implements OnMessageListener {
    public final long a;
    public final OnMessageListener b;

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (C1579100r5N.LIZIZ(iMessage) == this.a) {
            this.b.onMessage(iMessage);
        }
    }

    public C1579270r5e(long j, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = j;
        this.b = listener;
    }
}
