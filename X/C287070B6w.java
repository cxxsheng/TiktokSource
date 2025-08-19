package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287070B6w {
    public final View LIZ;
    public ECPromotionListHintBannerView LIZIZ;
    public boolean LIZJ;

    public C287070B6w(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZ = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3471, parent, false);
    }
}
