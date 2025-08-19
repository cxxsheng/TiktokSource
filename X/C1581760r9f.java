package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581760r9f extends RecyclerView.ViewHolder {
    public final RoundCornerImageView a;
    public final TextView b;
    public final TextView c;
    public final int d;
    public final float e;
    public final C1587540rIz f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581760r9f(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (RoundCornerImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osw);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xe__res_0x7f0a9941);
        this.d = C1621630sBy.LIZJ(18.0f);
        this.e = 14.0f;
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZLLL = -1;
        c1587540rIzLIZ.LIZ = -1;
        this.f = c1587540rIzLIZ;
    }
}
