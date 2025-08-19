package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841560xuh extends AbstractC559790Lqg {
    public static final C1841560xuh LIZIZ = new C1841560xuh();

    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof IMUser) && Intrinsics.areEqual(item.getSecUid(), C568800MCl.LIZJ())) {
            return false;
        }
        return true;
    }
}
