package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.control.progressbar.ui.gallery.GalleryThumbImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554820Lif extends RecyclerView.ViewHolder {
    public final GalleryThumbImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C554820Lif(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jp_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (GalleryThumbImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
