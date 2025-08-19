package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1703606f1 extends C070B {
    public final boolean g;
    public View h;
    public ViewGroup i;

    @Override // X.C070B, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        this.h = view;
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        Drawable drawable = view.getContext().getResources().getDrawable(R.drawable.__res_0x7f087324);
        if (this.g) {
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f062226));
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setBackground(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703606f1(Context mContext, String str, boolean z) {
        super(mContext, str);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.g = z;
    }
}
