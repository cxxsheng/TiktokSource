package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541850L6u extends RecyclerView.ViewHolder {
    public final SingleSessionInfo a;
    public final RemoteImageView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C541850L6u(View view, SingleSessionInfo singleSessionInfo) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = singleSessionInfo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
