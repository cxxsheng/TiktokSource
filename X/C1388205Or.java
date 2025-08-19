package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1388205Or {
    public static C1388105Oq LIZ(ViewGroup parent, MediaChooseViewModel2 viewModel) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1932, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1388105Oq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewModel);
    }
}
