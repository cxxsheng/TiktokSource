package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841630xuo extends AbstractC559790Lqg {
    public static final C1841630xuo LIZIZ = new C1841630xuo();

    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof IMUser) || !(item instanceof IMConversation)) {
            return false;
        }
        return ((IMConversation) item).isGroupChat();
    }
}
