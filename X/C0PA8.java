package X;

import com.bytedance.android.livelinksdk.Client;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PA8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PA8 {
    public final WeakReference<C0C8C> LIZ;
    public final C0PAK LIZIZ;
    public String LIZJ;
    public C0CCD LIZLLL;

    public final Client LIZ() {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        C0C8C c0c8c = this.LIZ.get();
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            return c0cbiLJLJLJ.getClient();
        }
        return null;
    }

    public C0PA8(WeakReference<C0C8C> scopeProviderRef) {
        Intrinsics.checkNotNullParameter(scopeProviderRef, "scopeProviderRef");
        this.LIZ = scopeProviderRef;
        this.LIZIZ = new C0PAK();
        this.LIZJ = "0";
    }
}
