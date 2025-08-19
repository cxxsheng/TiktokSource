package X;

import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.AbsMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ecr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1100140ecr extends AbsMessage implements IMessageBCModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1100140ecr(IMProxyClient proxyClient, IMProxyMessage message) {
        super(proxyClient, message);
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
