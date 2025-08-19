package X;

import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10K2, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10K2 extends AbstractC1331410kds<Aweme> {
    public final RelativeLayout f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final DmtTextView i;
    public final DuxImageView j;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        UrlModel cover;
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        SmartImageView smartImageView = this.b;
        Video video = ((Aweme) this.a).getVideo();
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        imFrescoUtils.getClass();
        ImFrescoUtils.LIZ(smartImageView, cover, "FlsMediaDetailListViewHolder");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10K2(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kok);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ree);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ref);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rel);
        this.j = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rek);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rec);
    }
}
