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
import com.ss.android.ugc.aweme.property.ImagePublishOptimizeUIExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759090TjM implements TextWatcher {
    public final /* synthetic */ TitleEditorScene a;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C759090TjM(TitleEditorScene titleEditorScene) {
        this.a = titleEditorScene;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        int length;
        int length2;
        int length3;
        int length4;
        int length5;
        Activity activity = this.a.getActivity();
        if (activity == null) {
            return;
        }
        int i4 = this.a.getUiStates().getState().LJIIJJI;
        Resources resources = activity.getResources();
        String string2 = null;
        if (resources != null) {
            Object[] objArr = new Object[2];
            if (charSequence != null) {
                length5 = charSequence.length();
            } else {
                length5 = 0;
            }
            objArr[0] = String.valueOf(Math.min(length5, i4));
            objArr[1] = String.valueOf(i4);
            string = resources.getString(R.string.__res_0x7f1126e3, objArr);
        } else {
            string = null;
        }
        SpannableString spannableString = new SpannableString(string);
        if (charSequence != null) {
            length = charSequence.length();
        } else {
            length = 0;
        }
        if (length >= i4) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060156));
            if (string != null) {
                length4 = string.length();
            } else {
                length4 = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, length4, 18);
        }
        DuxTextView duxTextView = this.a.g;
        if (duxTextView != null) {
            duxTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("tvContentCount");
        }
        if (this.a.getUiStates().getState().LJJIJIIJI) {
            if (ImagePublishOptimizeUIExperiment.LIZ()) {
                Editable text = this.a.LLJJL().getText();
                if (text != null) {
                    length2 = text.length();
                } else {
                    length2 = 0;
                }
                int i5 = i4 - length2;
                if (charSequence != null) {
                    length3 = charSequence.length();
                } else {
                    length3 = 0;
                }
                int i6 = i5 - length3;
                if (i6 <= 0) {
                    this.a.LLLIIL().setText(R.string.__res_0x7f118cb0);
                    this.a.LLLIIL().setVisibility(0);
                    return;
                } else if (i6 <= 20) {
                    this.a.LLLIIL().setText(String.valueOf(i6));
                    this.a.LLLIIL().setVisibility(0);
                    return;
                } else {
                    this.a.LLLIIL().setVisibility(8);
                    return;
                }
            }
            if (charSequence != null && charSequence.length() > 0) {
                DuxTextView duxTextViewLLLIIL = this.a.LLLIIL();
                if (duxTextViewLLLIIL != null) {
                    TitleEditorScene titleEditorScene = this.a;
                    Object[] objArr2 = new Object[1];
                    if (charSequence != null) {
                        string2 = Integer.valueOf(charSequence.length()).toString();
                    }
                    objArr2[0] = string2;
                    duxTextViewLLLIIL.setText(titleEditorScene.getString(R.string.__res_0x7f118caf, objArr2));
                }
                DuxTextView duxTextViewLLLIIL2 = this.a.LLLIIL();
                if (duxTextViewLLLIIL2 == null) {
                    return;
                }
                duxTextViewLLLIIL2.setVisibility(0);
                return;
            }
            DuxTextView duxTextViewLLLIIL3 = this.a.LLLIIL();
            if (duxTextViewLLLIIL3 == null) {
                return;
            }
            duxTextViewLLLIIL3.setVisibility(8);
        }
    }
}
