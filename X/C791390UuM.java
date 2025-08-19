package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791390UuM {
    public static View LIZ(Context context) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C791400UuN.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C14L0.LIZ(context, R.layout.__res_0x7f0d08fe);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d08fe, new FrameLayout(context), false);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.desc) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C462270Hxm.LIZ(C791390UuM.class.getName(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, context, R.layout.__res_0x7f0d08fe);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
