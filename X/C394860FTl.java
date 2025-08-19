package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.view.CommonSubscribeSubcategoryChannelView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394860FTl extends RecyclerView.ViewHolder {
    public final View a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxImageView d;
    public final View e;
    public final CommonSubscribeSubcategoryChannelView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C394860FTl(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd8);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd7);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd2);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd6);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zdz);
        this.f = (CommonSubscribeSubcategoryChannelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zdy);
    }
}
