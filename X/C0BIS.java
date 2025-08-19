package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BIS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BIS extends C286360B4d {
    public final MDErrorView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BIS(ViewGroup viewGroup) {
        super(R.layout.__res_0x7f0d23da, viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.c = (MDErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f83);
    }
}
