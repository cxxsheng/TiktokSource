package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.ixigua.xgmediachooser.chooser.view.medias.ByteNumberTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wCd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775800wCd extends RecyclerView.ViewHolder {
    public final SmartImageView a;
    public final ByteNumberTextView b;
    public final /* synthetic */ C1775790wCc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1775800wCd(View itemView, C1775790wCc c1775790wCc) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c1775790wCc;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.image);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ezo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ByteNumberTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(c1775790wCc.f);
        smartImageView.setCircleOptions(builderNewBuilder.build());
    }
}
