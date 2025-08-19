package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581240r8p extends AbstractC919320ZvD {
    public static final int e = C1621630sBy.LIZJ(36.0f);
    public static final int f = C1621630sBy.LIZJ(18.0f);
    public final HSImageView a;
    public final TextView b;
    public final TextView c;
    public InterfaceC1218320hhT d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581240r8p(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osw);
        this.b = textView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xe__res_0x7f0a9941);
        this.c = textView2;
        if (textView2 != null) {
            textView2.setMovementMethod(C1214250hau.LIZ());
        }
        Boolean bool = C1580900r8H.LIZ;
        if (C1580900r8H.LIZ.booleanValue() && textView != null) {
            textView.setShadowLayer(C1580900r8H.LIZJ, 0.0f, 0.0f, C1580900r8H.LIZIZ);
        }
    }

    public final void h2(ImageModel imageModel, String str) {
        ImageLoader.LJFF(this.a, imageModel);
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            hSImageView.setImportantForAccessibility(1);
            hSImageView.setFocusable(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("头像");
            LiveAccessibilityHelper.LIZIZ(hSImageView, StringBuilderCache.release(sb), true);
        }
    }
}
