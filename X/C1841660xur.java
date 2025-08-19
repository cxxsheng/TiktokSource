package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841660xur extends AbstractC559790Lqg {
    public static final C1841660xur LIZIZ = new C1841660xur();

    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof IMUser) || ((IMUser) item).getFollowStatus() == 2) {
            return true;
        }
        return false;
    }
}
