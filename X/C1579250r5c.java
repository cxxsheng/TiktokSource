package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579250r5c implements IInterceptor {
    public final OnMessageDuplicateListener a;
    public final LimitedSizeHashMap b;
    public final LimitedSizeHashMap c;

    public C1579250r5c(OnMessageDuplicateListener onMessageDuplicateListener) {
        Intrinsics.checkNotNullParameter(onMessageDuplicateListener, "onMessageDuplicateListener");
        this.a = onMessageDuplicateListener;
        this.b = new LimitedSizeHashMap(512);
        this.c = new LimitedSizeHashMap(512);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        if (iMessage == null) {
            return false;
        }
        int generalMessageType = iMessage.getGeneralMessageType();
        long messageId = iMessage.getMessageId();
        if (generalMessageType != 2) {
            if (generalMessageType == 3) {
                if (this.c.containsKey(Long.valueOf(messageId))) {
                    C1579290r5g c1579290r5g = (C1579290r5g) this.c.get(Long.valueOf(messageId));
                    if (c1579290r5g != null) {
                        this.a.onMessageDuplicated(messageId, c1579290r5g.LIZ, iMessage.getMessageFrom(), System.currentTimeMillis() - c1579290r5g.LIZIZ);
                    }
                    return true;
                }
                this.c.put(Long.valueOf(iMessage.getMessageId()), new C1579290r5g(iMessage.getMessageFrom(), System.currentTimeMillis()));
                return false;
            }
        } else {
            if (this.b.containsKey(Long.valueOf(messageId))) {
                return true;
            }
            this.b.put(Long.valueOf(messageId), null);
        }
        return false;
    }
}
