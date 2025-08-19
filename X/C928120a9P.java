package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a9P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928120a9P {
    public static final void LIZJ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = 0;
        if (z) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams.height = 0;
            layoutParams.width = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void LIZ(Context context, SmartImageView imageView, UrlModel urlModel, Aweme aweme, boolean z, int i, int i2) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (C1003020c6D.LIZ()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#242630");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060128);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.resize(i, i2);
        lightenImageRequestBuilderLoad.into(imageView);
        lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        lightenImageRequestBuilderLoad.display();
        if (z && aweme != null && aweme.getVideo() != null) {
            Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            video.setCachedOuterCoverUrl(urlModel);
            if (i > 0 && i2 > 0) {
                Video video2 = aweme.getVideo();
                Intrinsics.checkNotNull(video2);
                video2.setCachedOuterCoverSize(new int[]{i, i2});
            }
        }
    }
}
