package X;

import android.content.res.Resources;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.forms.DuxBoxInputView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841020WsD implements TextWatcher {
    public final /* synthetic */ DuxBoxInputView.Config a;
    public final /* synthetic */ DuxBoxInputView b;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C841020WsD(DuxBoxInputView.Config config, DuxBoxInputView duxBoxInputView) {
        this.a = config;
        this.b = duxBoxInputView;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
        String string;
        int length;
        int length2;
        String string2;
        if (this.a.LIZLLL != null) {
            Resources resources = this.b.getResources();
            Object[] objArr = new Object[2];
            if (charSequence != null) {
                string = Integer.valueOf(charSequence.length()).toString();
            } else {
                string = null;
            }
            objArr[0] = string;
            objArr[1] = String.valueOf(this.a.LIZLLL);
            String string3 = resources.getString(R.string.__res_0x7f1126e3, objArr);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            SpannableString spannableString = new SpannableString(string3);
            if (charSequence != null) {
                length = charSequence.length();
            } else {
                length = 0;
            }
            Integer num = this.a.LIZLLL;
            Intrinsics.checkNotNull(num);
            if (length > num.intValue()) {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b.getContext(), R.color.__res_0x7f060156));
                if (charSequence != null && (string2 = Integer.valueOf(charSequence.length()).toString()) != null) {
                    length2 = string2.length();
                } else {
                    length2 = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, length2, 18);
            }
            this.b.getTvCounter().setText(spannableString, TextView.BufferType.SPANNABLE);
        }
    }
}
