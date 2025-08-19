package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627200sKx implements OnMessageListener {
    public final /* synthetic */ Function1 a;

    public C1627200sKx(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final /* synthetic */ void onMessage(IMessage iMessage) {
        this.a.invoke(iMessage);
    }
}
