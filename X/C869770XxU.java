package X;

import android.app.Application;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.feedback.FeedBackCommonStyle;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869770XxU {
    public static final int LIZ;
    public static final int LIZIZ;

    static {
        float dimension;
        Lazy lazy = SearchTools.LIZ;
        Application context = SearchTools.LIZIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        float dimension2 = 0.0f;
        if (resources != null) {
            dimension = resources.getDimension(R.dimen.__res_0x7f0709f8);
        } else {
            dimension = 0.0f;
        }
        LIZ = (int) (dimension + 0.5d);
        Application context2 = SearchTools.LIZIZ();
        Intrinsics.checkNotNullParameter(context2, "context");
        Resources resources2 = context2.getResources();
        if (resources2 != null) {
            dimension2 = resources2.getDimension(R.dimen.__res_0x7f0709f9);
        }
        LIZIZ = (int) (dimension2 + 0.5d);
    }

    public static ImageView LIZ(ViewGroup.MarginLayoutParams params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (FeedBackCommonStyle.LIZ()) {
            Lazy lazy = SearchTools.LIZ;
            ImageView imageView = new ImageView(SearchTools.LIZIZ());
            int i = LIZIZ;
            params.height = i;
            params.width = i;
            params.leftMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, params);
            if (z) {
                if (C0Z8X.LIZ(SearchTools.LIZIZ())) {
                    imageView.setImageResource(R.drawable.__res_0x7f085598);
                    return imageView;
                }
                imageView.setImageResource(R.drawable.__res_0x7f085597);
                return imageView;
            }
            imageView.setImageResource(R.drawable.__res_0x7f085596);
            return imageView;
        }
        Lazy lazy2 = SearchTools.LIZ;
        ImageView imageView2 = new ImageView(SearchTools.LIZIZ());
        int i2 = LIZ;
        params.height = i2;
        params.width = i2;
        params.leftMargin = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, params);
        imageView2.setImageResource(R.drawable.__res_0x7f085591);
        return imageView2;
    }
}
