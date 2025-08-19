package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857480Xdf extends RecyclerView.ViewHolder {
    public final DuxTextView a;
    public final DuxImageView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C857480Xdf(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_content);
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_icon);
    }
}
