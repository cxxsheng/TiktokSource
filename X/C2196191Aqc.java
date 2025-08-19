package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Aqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196191Aqc extends RecyclerView.ViewHolder {
    public final SmartImageView a;
    public final TextView b;
    public WeakReference<ViewTreeObserver.OnPreDrawListener> c;
    public final ImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2196191Aqc(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.a = smartImageView;
        if (smartImageView != null) {
            Lazy lazy = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(smartImageView, null);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.b = textView;
        if (textView != null) {
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
            textView.setTypeface(fontSync == null ? Typeface.DEFAULT : fontSync);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m65);
        this.d = imageView;
        if (imageView != null) {
            Lazy lazy2 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(imageView, Float.valueOf(RangesKt___RangesKt.coerceAtMost(com.ss.android.ugc.aweme.dsp.DspLargeFontUtils.LIZIZ, FontMode.LargeFont115.getFontScale())));
        }
    }
}
