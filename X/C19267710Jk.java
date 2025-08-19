package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19267710Jk extends AbstractC1331410kds<Aweme> {
    public final FixedRatioFrameLayout f;
    public final DmtTextView g;
    public final ImageView h;
    public final ImageView i;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        j2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j2() {
        UrlModel urlModelLIZ;
        Video video = ((Aweme) this.a).getVideo();
        if (video != null && (urlModelLIZ = C407670Fru.LIZ(video)) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZ));
            int[] iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
            if (iArrLIZ != null) {
                lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
            }
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.callerId("FlsAwemeViewHolder");
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19267710Jk(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = (FixedRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kok);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._49c_res_0x7f0aca3f);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tie);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i9q);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fca);
    }
}
