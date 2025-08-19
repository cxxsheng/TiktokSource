package X;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SXE, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SXE {
    public static final void LIZ(Boolean bool, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
        String string = null;
        if (zAreEqual) {
            C1773190w8Q c1773190w8Q = CukaieToast.LJ;
            Application applicationLIZ = CukaieManifest.LIZ();
            c1773190w8Q.getClass();
            if (applicationLIZ != null) {
                string = applicationLIZ.getString(R.string.__res_0x7f114e58);
            }
            new CukaieToast(applicationLIZ, string, 1, 1).LIZ();
        } else {
            C1773190w8Q c1773190w8Q2 = CukaieToast.LJ;
            Application applicationLIZ2 = CukaieManifest.LIZ();
            c1773190w8Q2.getClass();
            if (applicationLIZ2 != null) {
                string = applicationLIZ2.getString(R.string.__res_0x7f114e59);
            }
            new CukaieToast(applicationLIZ2, string, 1, 1).LIZ();
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showStickerCannotAddToast ");
        sb.append(from);
        interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
    }
}
