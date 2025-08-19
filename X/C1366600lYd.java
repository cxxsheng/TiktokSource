package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyListViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautyResourceImageTextView;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1366600lYd extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int i = 0;
    public final View a;
    public final BeautyListViewConfig b;
    public final BeautyResourceImageTextView c;
    public final ImageView d;
    public final View e;
    public final Context f;
    public final Lazy g;
    public Function2<? super ComposerBeauty, ? super Integer, Unit> h;

    public final void i2() {
        int iIntValue;
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ValueAnimator valueAnimator = (ValueAnimator) value;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        this.d.setRotation(0.0f);
        this.b.getClass();
        Integer num = 0;
        if (num.intValue() != 0) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f080652;
        }
        this.d.setImageResource(iIntValue);
    }

    public void j2(boolean z) {
        float f;
        View view = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.34f;
        }
        view.setAlpha(f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366600lYd(BeautyListViewConfig config, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = view;
        this.b = config;
        this.c = (BeautyResourceImageTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mgb);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mm__res_0x7f0a5542);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mgd);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = context;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, CameraPositionConfigMaxFrameSize.DEFAULT));
    }

    public final void h2(boolean z, boolean z2) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Context context = this.f;
        Intrinsics.checkNotNullParameter(context, "context");
        marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(context, 12.0f);
        if (z) {
            marginLayoutParams.leftMargin = (int) C1366610lYe.LIZJ(this.f);
        } else {
            marginLayoutParams.leftMargin = 0;
        }
        Context context2 = this.f;
        Intrinsics.checkNotNullParameter(context2, "context");
        marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(context2, 12.0f));
        if (z) {
            marginLayoutParams.setMarginStart((int) C1366610lYe.LIZJ(this.f));
        } else {
            marginLayoutParams.setMarginStart(0);
        }
        if (z2) {
            marginLayoutParams.rightMargin = (int) C1366610lYe.LIZJ(this.f);
            marginLayoutParams.setMarginEnd((int) C1366610lYe.LIZJ(this.f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, marginLayoutParams);
    }
}
