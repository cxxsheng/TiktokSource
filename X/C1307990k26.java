package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k26, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307990k26 {
    public static final int LJI;
    public static final int LJII;
    public static final int LJIIIIZZ;
    public static final int LJIIIZ;
    public static final int LJIIJ;
    public static final int LJIIJJI;
    public final LinearLayout LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Context LIZLLL;
    public View.OnClickListener LJ;
    public View.OnClickListener LJFF;

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LJI = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 20.0f);
        LJII = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 4.0f);
        LJIIIIZZ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 4.0f);
        LJIIIZ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 4.0f);
        LJIIJ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 2.0f);
        LJIIJJI = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 2.0f);
    }

    public final DmtTextView LIZ() {
        int i;
        DmtTextView dmtTextView = new DmtTextView(this.LIZ.getContext());
        dmtTextView.setPadding(LJIIIIZZ, 0, LJIIIZ, 0);
        dmtTextView.setTextSize(1, 12.0f);
        Resources resources = this.LIZLLL.getResources();
        if (this.LIZJ) {
            i = R.color.__res_0x7f060095;
        } else {
            i = R.color.TextPrimary;
        }
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
        dmtTextView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(LJIIJJI);
        dmtTextView.setBackground(gradientDrawable);
        return dmtTextView;
    }

    public C1307990k26(LinearLayout profileTagContainer) {
        Intrinsics.checkNotNullParameter(profileTagContainer, "profileTagContainer");
        this.LIZ = profileTagContainer;
        this.LIZIZ = false;
        this.LIZJ = false;
        Context context = profileTagContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZLLL = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
