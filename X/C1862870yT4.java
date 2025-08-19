package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1862870yT4 extends AbstractC1862600ySd {
    @Override // X.AbstractC1862600ySd
    public final CharSequence LJFF(InterfaceC1862950yTC hintContext, BaseContent baseContent, Message lastMessage) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(baseContent, "baseContent");
        Intrinsics.checkNotNullParameter(lastMessage, "lastMessage");
        return C1747030vSE.LJ(lastMessage, baseContent, false, false, C239800pV.LIZ());
    }
}
