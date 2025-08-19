package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1469030oDq<T extends IMessage> {
    public final /* synthetic */ C639570Ow4 LIZ;
    public final OpenPlatformContext LIZIZ;
    public final C1469040oDr LIZJ;

    public abstract MessageType LIZ();

    public abstract void LIZIZ(T t2);

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0oDr] */
    public AbstractC1469030oDq(OpenPlatformContext openPlatformContext) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.LIZ = new C639570Ow4();
        this.LIZIZ = openPlatformContext;
        this.LIZJ = new OnMessageListener(this) { // from class: X.0oDr
            public final /* synthetic */ AbstractC1469030oDq<T> a;

            {
                this.a = this;
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                AbstractC1469030oDq<T> abstractC1469030oDq = this.a;
                Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type T of com.bytedance.android.live.openplatform.impl.base.message.OpenPlatformMessageListener");
                abstractC1469030oDq.LIZIZ(iMessage);
            }
        };
    }
}
