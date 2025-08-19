package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q86, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542350q86 {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(Context context, int i, ViewGroup viewGroup, boolean z) {
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC996903oK interfaceC996903oK = C1542390q8A.LIZ.LIZ().LJI;
        if (interfaceC996903oK == null || (view = interfaceC996903oK.getView(context, i, viewGroup, z)) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(context).inflate(resId, parent, attachToRoot)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return view;
    }
}
