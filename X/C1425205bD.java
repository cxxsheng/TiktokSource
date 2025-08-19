package X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1425205bD extends RecyclerView.ViewHolder {
    public final DmtTextView a;
    public final DmtTextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1425205bD(Context context) {
        super(new LinearLayout(context));
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(1, UnitUtils.dp2px(10.0d));
        linearLayout.setDividerDrawable(gradientDrawable);
        linearLayout.setShowDividers(2);
        linearLayout.setPadding(0, UnitUtils.dp2px(10.0d), 0, UnitUtils.dp2px(12.0d));
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.getPaint().setFakeBoldText(true);
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(17.0f);
        dmtTextView.setTypeface(Typeface.DEFAULT_BOLD);
        dmtTextView.setMaxLines(1);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setPadding(UnitUtils.dp2px(40.0d), 0, UnitUtils.dp2px(40.0d), 0);
        Configuration configuration = new Configuration();
        configuration.uiMode = (configuration.uiMode & (-49)) | 16;
        dmtTextView.setTextColor(ResourcesCompat.getColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration).getResources(), R.color.TextPrimary, null));
        this.a = dmtTextView;
        linearLayout.addView(dmtTextView);
        DmtTextView dmtTextView2 = new DmtTextView(context);
        dmtTextView2.setGravity(17);
        dmtTextView2.setTextSize(13.0f);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3));
        this.b = dmtTextView2;
        linearLayout.addView(dmtTextView2);
    }
}
