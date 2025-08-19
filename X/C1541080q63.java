package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.initializer.depend.global.IRifleViewPreloadDepend;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q63, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541080q63 {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(Context context, int i, ViewGroup viewGroup, boolean z) {
        View view;
        IRifleViewPreloadDepend iRifleViewPreloadDepend = C1256270igg.LIZJ.LIZIZ().LJIIJ;
        if (iRifleViewPreloadDepend != null && (view = iRifleViewPreloadDepend.getView(context, i, viewGroup, z)) != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, z);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "LayoutInflater.from(cont…Id, parent, attachToRoot)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
