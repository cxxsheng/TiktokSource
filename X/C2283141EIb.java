package X;

import android.content.res.Resources;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.forms.DuxLineInputView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283141EIb implements TextWatcher {
    public final /* synthetic */ DuxLineInputView a;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C2283141EIb(DuxLineInputView duxLineInputView) {
        this.a = duxLineInputView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        InterfaceC2283201EIh interfaceC2283201EIh;
        if (this.a.y.LJI != null) {
            int iIntValue = 0;
            if (editable != null) {
                length = editable.length();
            } else {
                length = 0;
            }
            Integer num = this.a.y.LJI;
            if (num != null) {
                iIntValue = num.intValue();
            }
            if (length > iIntValue && (interfaceC2283201EIh = this.a.y.LJJI) != null) {
                interfaceC2283201EIh.LIZ(String.valueOf(editable));
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
        String string;
        int length;
        int iIntValue;
        int length2;
        String string2;
        DuxLineInputView duxLineInputView = this.a;
        if (duxLineInputView.y.LJI != null) {
            Resources resources = duxLineInputView.getResources();
            Object[] objArr = new Object[2];
            if (charSequence != null) {
                string = Integer.valueOf(charSequence.length()).toString();
            } else {
                string = null;
            }
            objArr[0] = string;
            objArr[1] = String.valueOf(this.a.y.LJI);
            String string3 = resources.getString(R.string.__res_0x7f1126e3, objArr);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            SpannableString spannableString = new SpannableString(string3);
            if (charSequence != null) {
                length = charSequence.length();
            } else {
                length = 0;
            }
            Integer num = this.a.y.LJI;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (length > iIntValue) {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060156));
                if (charSequence != null && (string2 = Integer.valueOf(charSequence.length()).toString()) != null) {
                    length2 = string2.length();
                } else {
                    length2 = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, length2, 18);
                this.a.getDivider().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060156));
            } else {
                this.a.getDivider().setStyle(0);
            }
            this.a.getTvCounter().setText(spannableString, TextView.BufferType.SPANNABLE);
        }
    }
}
