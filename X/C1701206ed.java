package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1701206ed extends AbstractC1711206gF {
    public final boolean LJIILL() {
        InterfaceC1701806ej interfaceC1701806ejLIZ;
        if (LJII() || !LJIIL() || (interfaceC1701806ejLIZ = C1702806et.LIZ()) == null || !interfaceC1701806ejLIZ.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final int LJIIZILJ() {
        if (LJII() && ((LJI() && LIZJ()) || LJIIL())) {
            return R.layout.__res_0x7f0d419a;
        }
        if (LJII() && LIZLLL()) {
            return R.layout.__res_0x7f0d419b;
        }
        if (LIZJ()) {
            return R.layout.__res_0x7f0d40fe;
        }
        return R.layout.__res_0x7f0d40fd;
    }

    public static float LJIILLIIL(Context context) {
        Configuration configuration;
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            configuration = resources.getConfiguration();
        } else {
            configuration = null;
        }
        if (C06JG.LIZIZ(configuration)) {
            return 22.0f;
        }
        return 0.0f;
    }
}
