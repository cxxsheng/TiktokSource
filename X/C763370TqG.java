package X;

import Y.ARunnableS354S0100000_18;
import android.text.Editable;
import android.text.TextWatcher;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import t.TimonTransmit;

/* renamed from: X.0TqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C763370TqG implements TextWatcher {
    public final /* synthetic */ HashTagMentionEditText a;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C763370TqG(HashTagMentionEditText hashTagMentionEditText) {
        this.a = hashTagMentionEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TimonTransmit.android_view_View_post(this.a, new ARunnableS354S0100000_18(this, 10));
    }
}
