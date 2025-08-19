package X;

import android.app.Activity;
import android.content.res.Resources;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759100TjN implements TextWatcher {
    public final /* synthetic */ TitleEditorScene a;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C759100TjN(TitleEditorScene titleEditorScene) {
        this.a = titleEditorScene;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int length;
        Activity activity = this.a.getActivity();
        if (activity == null) {
            return;
        }
        Resources resources = activity.getResources();
        String string = null;
        if (resources != null) {
            Object[] objArr = new Object[2];
            if (charSequence != null) {
                string = Integer.valueOf(charSequence.length()).toString();
            }
            objArr[0] = string;
            objArr[1] = "30";
            string = resources.getString(R.string.__res_0x7f1126e3, objArr);
        }
        SpannableString spannableString = new SpannableString(string);
        if (charSequence != null && charSequence.length() >= 30) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060156));
            if (string != null) {
                length = string.length();
            } else {
                length = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, length, 18);
        }
        DuxTextView duxTextView = this.a.f;
        if (duxTextView != null) {
            duxTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitleCount");
        }
    }
}
