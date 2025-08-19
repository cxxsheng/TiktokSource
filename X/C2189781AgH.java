package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189781AgH extends C286360B4d {
    public InterfaceC2161408Sb c;
    public final SmartImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2189781AgH(ViewGroup viewGroup) {
        super(R.layout.__res_0x7f0d23d9, viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.aq2);
    }
}
