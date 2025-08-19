package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250961Cwl extends AbstractC2250891Cwe {
    public static final /* synthetic */ int h = 0;
    public final SmartCircleImageView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2250961Cwl(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rxi);
    }

    @Override // X.AbstractC2250891Cwe
    public final void h2(C2250971Cwm c2250971Cwm) {
        UrlModel urlModelLIZJ;
        C2251091Cwy c2251091Cwy;
        SmartCircleImageView smartCircleImageView = this.g;
        if (c2250971Cwm != null && (c2251091Cwy = c2250971Cwm.LIZ) != null) {
            urlModelLIZJ = c2251091Cwy.LIZJ();
        } else {
            urlModelLIZJ = null;
        }
        FrescoHelper.LIZJ(smartCircleImageView, urlModelLIZJ);
    }
}
