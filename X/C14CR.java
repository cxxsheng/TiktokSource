package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14CR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14CR extends C14CQ {
    public final DuxTextView h;
    public final DuxImageView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14CR(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zx);
        this.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zz);
    }
}
