package X;

import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092G, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092G {
    public static final void LIZ(RecommendVideoVH recommendVideoVH, Function0<Unit> onPlayDone) {
        boolean z;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(recommendVideoVH, "<this>");
        Intrinsics.checkNotNullParameter(onPlayDone, "onPlayDone");
        View view = recommendVideoVH.itemView;
        ViewExtensionsKt.makeGone(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wxg));
        ViewExtensionsKt.makeGone(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sru));
        ViewExtensionsKt.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rvl));
        Aweme aweme = recommendVideoVH.k;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.labelV2 == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ViewExtensionsKt.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6z));
        } else {
            ViewExtensionsKt.makeGone(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6z));
        }
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rvl)).setImageTintList(ContextCompat.getColorStateList(view.getContext(), R.color.ConstTextInverse));
        ((RecommendVideoPresenter) recommendVideoVH.f.LIZ).n0((DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(recommendVideoVH.itemView, R.id.rvl));
        ((RecommendVideoPresenter) recommendVideoVH.f.LIZ).o0(onPlayDone);
    }
}
