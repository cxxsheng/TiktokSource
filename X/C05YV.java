package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05YV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05YV {
    public static final C05YV LIZ = new C05YV();

    public static ImageView LIZ(Context context, Drawable drawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ImageView imageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams((int) C085A.LIZIZ(12), (int) C085A.LIZIZ(12)));
        imageView.setImageDrawable(drawable);
        return imageView;
    }

    public static DmtTextView LIZIZ(int i, Context context, String content) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        DmtTextView dmtTextView = new DmtTextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) C085A.LIZIZ(6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
        dmtTextView.setIncludeFontPadding(false);
        dmtTextView.setGravity(16);
        dmtTextView.setMaxLines(1);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setTextSize(2, 12.0f);
        dmtTextView.setTextColor(i);
        dmtTextView.setText(content);
        return dmtTextView;
    }
}
