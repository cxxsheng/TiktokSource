package X;

import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560040Lr5 extends AbstractC560050Lr6<IMContact> {
    public C560040Lr5() {
        super(null);
    }

    public final boolean LIZ(IMContact user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if ((user instanceof IMUser) && ConversationExtKt.LLJJJIL((IMUser) user) && IMAbAIChatFoundationSetting.LIZ()) {
            return false;
        }
        return true;
    }
}
