package X;

import android.content.res.Resources;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759310Tji implements TextWatcher {
    public final /* synthetic */ C759290Tjg a;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C759310Tji(C759290Tjg c759290Tjg) {
        this.a = c759290Tjg;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        Resources resources = this.a.LIZ.getContext().getResources();
        Object[] objArr = new Object[2];
        if (charSequence != null) {
            string = Integer.valueOf(charSequence.length()).toString();
        } else {
            string = null;
        }
        objArr[0] = string;
        objArr[1] = "30";
        String string2 = resources.getString(R.string.__res_0x7f1126e3, objArr);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        if (charSequence != null && charSequence.length() >= 30) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LIZ.getContext(), R.color.__res_0x7f060156)), 0, string2.length(), 18);
        }
        DuxTextView duxTextView = this.a.LIZLLL;
        if (duxTextView != null) {
            duxTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
        }
    }
}
