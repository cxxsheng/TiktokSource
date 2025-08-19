package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10SY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10SY implements C10SZ {
    public static final C10SY LIZ = new C10SY();
    public static C10SZ LIZIZ;

    @Override // X.C10SZ
    public final View LIZ(Context context, int i, C2235411CUm c2235411CUm) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, c2235411CUm, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
