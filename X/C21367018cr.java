package X;

import Y.AObjectS135S0000000_44;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21367018cr {
    public static ImageView LIZJ(Context context, C21342218Xh c21342218Xh, ViewGroup.LayoutParams layoutParams, C2312151FVq c2312151FVq) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        return LIZIZ(context, scaleType, c21342218Xh, layoutParams, c2312151FVq, C21342318Xi.LJIILLIIL(c21342218Xh));
    }

    public static ImageView LIZ(Context context, ViewGroup.LayoutParams layoutParams, C21342218Xh c21342218Xh, AObjectS135S0000000_44 aObjectS135S0000000_44, InterfaceC21372118dg interfaceC21372118dg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        String strLJIILLIIL = C21342318Xi.LJIILLIIL(c21342218Xh);
        if (strLJIILLIIL == null || !new File(strLJIILLIIL).exists()) {
            return null;
        }
        C21348218Zp c21348218Zp = new C21348218Zp(context);
        ImageView imageViewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams);
        AdImageParams adImageParams = new AdImageParams();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(strLJIILLIIL);
        adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
        if (aObjectS135S0000000_44 != null) {
            aObjectS135S0000000_44.invoke(adImageParams);
        }
        c21348218Zp.LIZIZ(interfaceC21372118dg, adImageParams);
        return imageViewLIZ;
    }

    public static ImageView LIZIZ(Context context, ImageView.ScaleType scaleType, C21342218Xh c21342218Xh, ViewGroup.LayoutParams layoutParams, C2312151FVq c2312151FVq, String str) {
        IAdImageView iAdImageView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (c21342218Xh == null || str == null || str.length() == 0 || !new File(str).exists()) {
            return null;
        }
        C21348218Zp c21348218Zp = new C21348218Zp(context);
        ImageView imageViewLIZ = c21348218Zp.LIZ(scaleType);
        if (c2312151FVq != null && (iAdImageView = c21348218Zp.LIZIZ) != null) {
            iAdImageView.LIZIZ(c2312151FVq);
        }
        AdImageParams adImageParams = new AdImageParams();
        if (layoutParams != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
        IAdImageView iAdImageView2 = c21348218Zp.LIZIZ;
        if (iAdImageView2 != null) {
            iAdImageView2.display(adImageParams, null);
        }
        return imageViewLIZ;
    }
}
