package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eMQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089950eMQ extends RecyclerView.ViewHolder {
    public final View a;
    public final C1089860eMH b;
    public final InterfaceC1090170eMm c;
    public final RemoteImageView d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1089950eMQ(View itemView, C1089860eMH c1089860eMH, InterfaceC1090170eMm listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = itemView;
        this.b = c1089860eMH;
        this.c = listener;
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x05);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x3a);
    }
}
