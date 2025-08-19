package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678790tgA {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public C1678790tgA(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri.getBooleanQueryParameter("async_load_template", false);
        this.LIZIZ = uri.getBooleanQueryParameter("auto_clean_cache", true);
        this.LIZJ = uri.getBooleanQueryParameter("load_lynx_in_child_thread", false);
        this.LIZLLL = uri.getBooleanQueryParameter("load_lynx_in_multi_thread", false);
        this.LJ = uri.getBooleanQueryParameter("monitor_fps", true);
    }
}
