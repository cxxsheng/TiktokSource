package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841670xus extends AbstractC559790Lqg {
    public static final C1841670xus LIZIZ = new C1841670xus();

    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof IMUser)) {
            return true;
        }
        return !((IMUser) item).isBlock();
    }
}
