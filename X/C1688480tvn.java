package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688480tvn {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final View LIZ(Activity context, int i, String viewTag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Nita nita = Nita.INSTANCE;
        if (!nita.hasNitaView(viewTag)) {
            return null;
        }
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) nita.getNitaView(viewTag), i, context, false, 4, null);
    }

    public static void LIZIZ(Context context, String str, C1BF8 c1bf8, int i) {
        Nita nita = Nita.INSTANCE;
        if (nita.hasNitaView(str)) {
            Nita.LJ(null, str);
            Nita.LJIIZILJ(str);
        }
        nita.addNitaView(c1bf8);
        nita.preCreateView(str, i, new C12ZZ(context));
    }
}
