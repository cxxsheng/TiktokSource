package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1381005Lx extends AbstractC1380805Lv<C16NN> {
    public TextView b;
    public Function0<Unit> c;

    @Override // X.AbstractC1380805Lv
    public final void i2() {
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            this.itemView.setVisibility(8);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new ViewGroup.LayoutParams(-1, -2));
        this.itemView.setVisibility(0);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3n2_res_0x7f0ac091);
        SpannableString spannableString = new SpannableString("去开启地理位置权限，发现附近学校");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.05Ly
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Function0<Unit> function0;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (!NoDoubleClickUtils.LIZ(widget, 1000L) && (function0 = this.a.c) != null) {
                    function0.invoke();
                }
            }
        }, 0, StringsKt__StringsKt.indexOf$default((CharSequence) "去开启地理位置权限，发现附近学校", "，", 0, false, 6, (Object) null), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0601f4)), 0, StringsKt__StringsKt.indexOf$default((CharSequence) "去开启地理位置权限，发现附近学校", "，", 0, false, 6, (Object) null), 33);
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    @Override // X.AbstractC1380805Lv
    public final /* bridge */ /* synthetic */ void h2(InterfaceC1381205Lz interfaceC1381205Lz) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1381005Lx(Context ctx, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d4588, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
