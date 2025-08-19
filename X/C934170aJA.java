package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.nita.view.NitaViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934170aJA implements NitaViewFactory {
    public static final C934170aJA LIZ = new C934170aJA();
    public static int LIZIZ = -1;

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final String name() {
        return "X2C";
    }

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final View inflate(Context context, ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (LIZIZ == -1) {
            LIZIZ = C0IE6.LIZIZ;
        }
        int i2 = LIZIZ;
        if (i2 != 1) {
            if (i2 == -1) {
                LIZIZ = C0IE6.LIZIZ;
            }
            if (LIZIZ != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        View viewLIZIZ = C2234501CQz.LIZIZ(context, i, new FrameLayout(context), false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }
}
