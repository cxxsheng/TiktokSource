package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.recuser.config.RelationPostAwemeConfig;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19325610cN {
    public final View LIZ;
    public final SmartImageView LIZIZ;
    public final C1901400zTD LIZJ;
    public final Function0<C1901410zTE> LIZLLL;
    public final View LJ;
    public final ImageView LJFF;
    public final TextView LJI;
    public C19324410cB LJII;

    public final void LIZ(boolean z) {
        ViewExtentionKt.LIZIZ(this.LIZ, z);
    }

    public C19325610cN(View view, RelationPostAwemeConfig config, SmartImageView smartImageView, C1901400zTD imageDisplay, Function0<C1901410zTE> dataGetter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(imageDisplay, "imageDisplay");
        Intrinsics.checkNotNullParameter(dataGetter, "dataGetter");
        this.LIZ = view;
        this.LIZIZ = smartImageView;
        this.LIZJ = imageDisplay;
        this.LIZLLL = dataGetter;
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mtm);
        this.LJFF = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mtl);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zf_res_0x7f0abc0e);
    }
}
