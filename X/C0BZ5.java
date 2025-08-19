package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.view.LiveCircleView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZ5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BZ5 extends RecyclerView.ViewHolder {
    public final Function2<String, String, Unit> a;
    public final ImageView b;
    public final TextView c;
    public final ImageView d;
    public final C1ELP e;
    public FeedItem f;
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0BZ5(View itemView, Function2<? super String, ? super String, Unit> onClick) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.a = onClick;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yin);
        this.b = imageView;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r_3_res_0x7f0a7877);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1su_res_0x7f0ab4b7);
        this.e = new C1ELP(imageView, (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mnv), Boolean.FALSE);
        this.g = "asset://com.ss.android.ies.live.sdk/ttlive_inner_card_cover_icon.webp";
    }
}
