package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MLG, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MLG extends C562250Lue {
    @Override // X.C562250Lue, X.InterfaceC2181211AIa
    public final void setBackground(Drawable drawable) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MLG(Context context) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.setImageDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060e28), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.Transparent)}));
    }
}
