package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19281310Oq {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static View LIZ(int i, Activity activity) {
        C0QLV c0qlv;
        InterfaceC1017790cU2 inflater;
        if (!(activity instanceof C0QLV) || (c0qlv = (C0QLV) activity) == null || (inflater = c0qlv.getInflater()) == null) {
            return null;
        }
        return inflater.LIZ(i);
    }

    public static View LIZIZ(Activity activity, int i, Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = LIZ(i, activity);
        if (viewLIZ == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return viewLIZ;
    }

    public static View LIZJ(FragmentActivity fragmentActivity, int i, LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZ = LIZ(i, fragmentActivity);
        if (viewLIZ == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return viewLIZ;
    }
}
