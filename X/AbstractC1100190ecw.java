package X;

import com.ss.android.ecom.pigeon.conv.model.AbsConversation;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ecw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1100190ecw extends AbsConversation implements IConversationBCModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1100190ecw(IMProxyClient proxyClient, IMProxyConversation conversation) {
        super(proxyClient, conversation);
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }
}
