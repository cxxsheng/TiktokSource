package X;

import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;

/* renamed from: X.14h0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20373514h0 implements IMessageFilter {
    @Override // com.bytedance.im.core.model.IMessageFilter
    public final boolean filter(Message message) {
        if (message != null && !message.isDeleted() && message.getSvrStatus() == 0) {
            return true;
        }
        return false;
    }
}
