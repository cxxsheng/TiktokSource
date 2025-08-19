package X;

import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeApiRx;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeApiRxKt;

/* renamed from: X.0JjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504350JjS {
    public static final /* synthetic */ C504350JjS LIZ = new C504350JjS();

    public static RecentDeleteAwemeApiRx LIZ() {
        C0JX7 c0jx7 = (C0JX7) RecentDeleteAwemeApiRxKt.LIZ.getValue();
        if (c0jx7 != null) {
            return (RecentDeleteAwemeApiRx) c0jx7.creativeNetworkApi("https://aweme.snssdk.com", RecentDeleteAwemeApiRx.class, 1802, true, null, null);
        }
        return null;
    }
}
