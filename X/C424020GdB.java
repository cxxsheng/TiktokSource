package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424020GdB extends RecyclerView.ViewHolder {
    public final InspireCategory a;
    public final C424250GdY b;
    public final SmartImageView c;
    public final SmartImageView d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C424020GdB(View itemView, InspireCategory category, C424250GdY adapterConfig) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(adapterConfig, "adapterConfig");
        this.a = category;
        this.b = adapterConfig;
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l0r);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l0s);
        RoundingParams roundingParams = smartImageView.getHierarchy().getRoundingParams();
        if (roundingParams != null) {
            roundingParams.setBorder(-1, 5);
        }
        this.d = smartImageView;
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l0o);
    }
}
