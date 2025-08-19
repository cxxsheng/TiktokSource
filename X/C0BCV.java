package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BCV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BCV extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final ViewGroup a;
    public final C0BCT b;
    public final DmtTextView c;
    public final ImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BCV(View itemView, ViewGroup parent, C0BCT c0bct) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        this.b = c0bct;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_text);
        this.c = dmtTextView;
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j8__res_0x7f0a4559);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(itemView.getResources(), R.color.__res_0x7f060096));
    }
}
