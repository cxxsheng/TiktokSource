package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactDescItemLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1082970eBA extends RecyclerView.ViewHolder {
    public final IMContactDescItemLayout a;
    public C1083310eBi b;
    public Aweme c;
    public final boolean d;

    public abstract void h2();

    public abstract void j2(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1082970eBA(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fwl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (IMContactDescItemLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = ABManager.getInstance().getBooleanValue(true, "send_msg_after_share", 31744, false);
    }

    public void i2(C1083310eBi contactItem, boolean z) {
        Intrinsics.checkNotNullParameter(contactItem, "contactItem");
        j2(z);
    }
}
