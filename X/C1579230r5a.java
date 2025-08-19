package X;

import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579230r5a implements OnFirstRequestMessageListener {
    public final long a;
    public final OnFirstRequestMessageListener b;

    public C1579230r5a(long j, ChatChannel listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = j;
        this.b = listener;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener
    public final void onFirstMessage(List<IMessage> list, boolean z) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C1579100r5N.LIZIZ((IMessage) obj) == this.a) {
                    arrayList.add(obj);
                }
            }
            this.b.onFirstMessage(arrayList, z);
        }
    }
}
