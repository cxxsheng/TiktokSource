package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14CT, reason: invalid class name */
/* loaded from: classes36.dex */
public class C14CT extends C14CQ {
    public final DuxImageView h;
    public final DuxImageView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14CT(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3p7_res_0x7f0ac0e9);
        this.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o6v);
    }
}
