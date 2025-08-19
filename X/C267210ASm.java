package X;

import com.bytedance.android.livesdk.link.model.IListUserContent;
import com.bytedance.android.livesdk.link.model.IListUserLinkmicContent;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;

/* renamed from: X.0ASm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267210ASm {
    public static final IListUserLinkmicContent LIZ(IListUserContent iListUserContent) {
        IListUserLinkmicContentBridge linkMicContent;
        if (iListUserContent != null && (linkMicContent = iListUserContent.getLinkMicContent()) != null) {
            return (IListUserLinkmicContent) linkMicContent.castTo(IListUserLinkmicContent.class);
        }
        return null;
    }
}
