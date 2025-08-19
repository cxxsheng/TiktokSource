package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328240kYl {
    public static final /* synthetic */ int LIZ = 0;

    public static ViewGroup LIZ(int i, int i2, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        FrameLayout frameLayout = new FrameLayout(ctx);
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i, i2}));
        return frameLayout;
    }

    public static void LIZJ(InteractStickerParams interactStickerParams, View view, float f) {
        String str;
        View viewLJII;
        if (interactStickerParams == null || (str = interactStickerParams.LJJ) == null || (viewLJII = CommonFeedService.LIZ().LJII(str)) == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        ViewExtensionsKt.LJIIIZ(viewLJII);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        if (f > 0.0f) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getLayoutParams().width, (int) (view.getLayoutParams().width * f));
            layoutParams.gravity = 17;
            viewGroup.addView(viewLJII, layoutParams);
            return;
        }
        viewGroup.addView(viewLJII, -1, -1);
    }

    public static void LIZIZ(Aweme aweme, View view, float f) {
        ViewGroup.LayoutParams layoutParams;
        UrlModel originCover;
        ViewGroup viewGroup = (ViewGroup) view;
        SmartImageView smartImageView = new SmartImageView(view.getContext());
        smartImageView.setTag("inner_cover_tag");
        smartImageView.setActualImageScaleType(ScaleType.FIT_XY);
        smartImageView.setPlaceholderImage(new ColorDrawable(0));
        smartImageView.setBackground(new ColorDrawable(0));
        if (f > 0.0f) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(view.getLayoutParams().width, (int) (view.getLayoutParams().width * f));
            layoutParams2.gravity = 17;
            layoutParams = layoutParams2;
        } else {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        viewGroup.addView(smartImageView, layoutParams);
        Aweme aweme2 = aweme.sharePostOriginItem;
        if (aweme2 == null) {
            return;
        }
        Video video = aweme2.getVideo();
        if (video != null) {
            originCover = video.getOriginCover();
        } else {
            originCover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
        lightenImageRequestBuilderLoad.callerId("ShareStoryPlayerWidgets");
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }
}
