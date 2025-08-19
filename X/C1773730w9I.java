package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w9I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773730w9I implements InterfaceC1404450mXg {
    public final Aweme LIZ;

    @Override // X.InterfaceC1404450mXg
    public final String getAid() {
        return this.LIZ.getAid();
    }

    @Override // X.InterfaceC1404450mXg
    public final Integer getPrivateStatus() {
        AwemeStatus status = this.LIZ.getStatus();
        if (status != null) {
            return Integer.valueOf(status.getPrivateStatus());
        }
        return null;
    }

    public C1773730w9I(Aweme origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }
}
