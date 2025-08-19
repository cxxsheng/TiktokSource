package X;

import Y.ARunnableS368S0100000_32;
import android.text.Editable;
import android.text.TextWatcher;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import t.TimonTransmit;

/* renamed from: X.0rw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1611790rw6 implements TextWatcher {
    public final /* synthetic */ HashTagMentionEditText a;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C1611790rw6(HashTagMentionEditText hashTagMentionEditText) {
        this.a = hashTagMentionEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TimonTransmit.android_view_View_post(this.a, new ARunnableS368S0100000_32(this, 8));
    }
}
