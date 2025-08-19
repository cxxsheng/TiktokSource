package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.guide.ui.MusicDiversionCanvasBanner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189791AgI extends C286360B4d {
    public InterfaceC2161408Sb c;
    public final MusicDiversionCanvasBanner d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2189791AgI(ViewGroup viewGroup) {
        super(R.layout.__res_0x7f0d23fa, viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.d = (MusicDiversionCanvasBanner) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f_2_res_0x7f0a2c88);
    }
}
