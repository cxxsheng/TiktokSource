package X;

import android.net.Uri;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0puJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533800puJ implements InterfaceC1533750puE {
    public static final C1533800puJ LIZ = new C1533800puJ();

    public final C1531610pqm LIZJ() {
        return HostServiceUtilsKt.LJJI().LJ();
    }

    public final String LIZ(String ak) {
        Intrinsics.checkNotNullParameter(ak, "ak");
        return HostServiceUtilsKt.LJJI().LJIIIIZZ(ak);
    }

    public final long LIZIZ(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return HostServiceUtilsKt.LJJI().LIZ(channel);
    }

    public final GeckoModel LIZLLL(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return HostServiceUtilsKt.LJJI().LJII(uri);
    }
}
