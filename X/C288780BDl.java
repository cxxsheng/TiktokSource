package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collect.component.DitoLabel;
import com.ss.android.ugc.aweme.collect.component.DitoLabelGroup;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288780BDl extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C288780BDl(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void h2(DitoLabelGroup labelGroup, DitoLabel ditoLabel) {
        Intrinsics.checkNotNullParameter(labelGroup, "labelGroup");
        Intrinsics.checkNotNullParameter(ditoLabel, "ditoLabel");
        boolean zAreEqual = Intrinsics.areEqual(labelGroup.getDefaultSelect(), ditoLabel.getLabelValue());
        if (zAreEqual) {
            if (TiktokSkinHelper.isNightMode()) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tz6)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.TextPrimary));
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tz6)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060156));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tz4).setBackgroundResource(R.drawable.__res_0x7f084c92);
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tz6)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060198));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tz4).setBackgroundResource(R.drawable.__res_0x7f084c93);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tz6)).getPaint().setFakeBoldText(zAreEqual);
    }
}
