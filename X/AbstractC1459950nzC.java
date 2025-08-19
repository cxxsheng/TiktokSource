package X;

import com.bytedance.android.live.broadcast.context.InteractToolsBaseContext;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1459950nzC<T extends IMessage> {
    public final C1459960nzD LIZ;

    public abstract MessageType LIZ();

    public abstract void LIZIZ(T t2);

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0nzD] */
    public AbstractC1459950nzC(InteractToolsBaseContext InteractToolsContext) {
        Intrinsics.checkNotNullParameter(InteractToolsContext, "InteractToolsContext");
        this.LIZ = new OnMessageListener(this) { // from class: X.0nzD
            public final /* synthetic */ AbstractC1459950nzC<T> a;

            {
                this.a = this;
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                AbstractC1459950nzC<T> abstractC1459950nzC = this.a;
                Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type T of com.bytedance.android.live.broadcast.message.InteractToolsMessageListener");
                abstractC1459950nzC.LIZIZ(iMessage);
            }
        };
    }
}
