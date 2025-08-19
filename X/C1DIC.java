package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DIC, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DIC extends C1DI0 {
    public final OnHistoryMessageListener LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DIC(SdkResponse response, List<? extends IMessage> decodeMessages, OnHistoryMessageListener listener) {
        super(response, decodeMessages);
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(decodeMessages, "decodeMessages");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJI = listener;
    }
}
