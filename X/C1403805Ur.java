package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1403805Ur extends RecyclerView.ViewHolder {
    public final SimpleDraweeView a;
    public final FrameLayout b;
    public final TextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403805Ur(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y4g);
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y4j);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f9d);
    }

    public final void h2(ArtStyleSingle data) {
        Drawable drawable;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.setText(data.getDisplayName());
        FrameLayout frameLayout = this.b;
        if (data.isSelect()) {
            drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f080720);
        } else {
            drawable = null;
        }
        frameLayout.setBackground(drawable);
        TextView textView = this.c;
        if (data.isSelect()) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }
}
