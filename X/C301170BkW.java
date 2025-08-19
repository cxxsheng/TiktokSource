package X;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301170BkW extends C286360B4d {
    public final ImageView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C301170BkW(ViewGroup viewGroup) {
        super(R.layout.__res_0x7f0d23df, viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n3t);
        if (imageView != null) {
            C2189431Afi.LIZLLL(R.color.__res_0x7f060040, imageView);
        } else {
            imageView = null;
        }
        this.c = imageView;
    }
}
