package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.vote.DispathTouchEventView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667800tOR {
    public final OptionsBean LIZ;
    public final View LIZIZ;
    public final DispathTouchEventView LIZJ;
    public final DmtTextView LIZLLL;
    public final DmtTextView LJ;

    public C1667800tOR(Context context, ViewGroup parent, OptionsBean data) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1d7e, parent, false);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LIZJ = (DispathTouchEventView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._41o_res_0x7f0ac903);
        this.LIZLLL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0c3_res_0x7f0aabde);
        this.LJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s_p_res_0x7f0a7ea0);
    }
}
