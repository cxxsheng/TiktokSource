package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746180vQr {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public View LIZJ;
    public CircleImageView LIZLLL;
    public AvatarImageView LJ;

    public final void LIZ(Emoji emoji) {
        C1746130vQm c1746130vQmUserFrescoImCache;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ, 92.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.LIZ, 92.0f);
        LoadParams.Builder builder = new LoadParams.Builder(this.LIZLLL);
        UrlModel animateUrl = emoji.getAnimateUrl();
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZIZ = animateUrl;
        boolean z = true;
        loadParams.LJI = true;
        loadParams.LJ = iDip2Px2;
        loadParams.LIZLLL = iDip2Px;
        IIMMainProxy imMainProxy = IMProxy.get().getImMainProxy();
        if (imMainProxy == null || (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) == null || !c1746130vQmUserFrescoImCache.LIZ) {
            z = false;
        }
        builder.LIZIZ(z);
        C1883590z0U.LIZIZ(builder.LIZ());
    }

    public C1746180vQr(Context context, ViewGroup parentContainer) throws Throwable {
        CircleImageView circleImageView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentContainer, "parentContainer");
        this.LIZ = context;
        this.LIZIZ = parentContainer;
        if (this.LIZJ == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentContainer.getContext()), R.layout.__res_0x7f0d452e, parentContainer, false);
            this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                circleImageView = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hmr);
            } else {
                circleImageView = null;
            }
            this.LIZLLL = circleImageView;
            View view = this.LIZJ;
            this.LJ = view != null ? (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.an7) : null;
        }
    }
}
