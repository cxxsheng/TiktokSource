package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290490BKa extends C286360B4d {
    public final TextView c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C290490BKa(ViewGroup viewGroup) {
        Context context;
        int i;
        super(R.layout.__res_0x7f0d2453, viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            context = this.itemView.getContext();
            i = R.string.__res_0x7f115759;
        } else {
            context = this.itemView.getContext();
            i = R.string.__res_0x7f11570f;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNull(string);
        this.d = string;
    }
}
