package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.android.live.base.model.message.ILiveMessageDelegate;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008880cFf extends AnonymousClass0638 {
    public final String d;
    public final C970920bGR e;

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof ILiveMessage) {
            C970920bGR c970920bGR = this.e;
            String method = this.d;
            byte[] rawPayload = ((ILiveMessageDelegate) iMessage).getRawPayload();
            if (rawPayload == null) {
                rawPayload = new byte[0];
            }
            c970920bGR.getClass();
            Intrinsics.checkNotNullParameter(method, "method");
            c970920bGR.LIZ.invoke(method, rawPayload);
            return;
        }
        if (!(iMessage instanceof IBaseLiveMessage)) {
            return;
        }
        C970920bGR c970920bGR2 = this.e;
        String method2 = this.d;
        byte[] rawPayload2 = ((IBaseLiveMessage) iMessage).getRawPayload();
        if (rawPayload2 == null) {
            rawPayload2 = new byte[0];
        }
        c970920bGR2.getClass();
        Intrinsics.checkNotNullParameter(method2, "method");
        c970920bGR2.LIZ.invoke(method2, rawPayload2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1008880cFf(String method, C970920bGR listener) {
        super(SetsKt__SetsKt.emptySet(), SetsKt__SetsJVMKt.setOf(method), 4);
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = method;
        this.e = listener;
    }
}
