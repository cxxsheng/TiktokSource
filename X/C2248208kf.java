package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2248208kf extends RecyclerView.ViewHolder {
    public final View a;
    public final SmartImageView b;
    public final DmtTextView c;
    public final DmtTextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2248208kf(View root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.mpi);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._1vv_res_0x7f0ab532);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._1v8_res_0x7f0ab53f);
    }
}
