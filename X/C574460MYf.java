package X;

import Y.AObjectS495S0100000_13;
import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.widget.dialog.XDownloadCheckDialog;

/* renamed from: X.0MYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C574460MYf extends ClickableSpan {
    public final Context a;
    public final int b;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.b);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        XDownloadCheckDialog.tryToInstallAndOpenX(new AObjectS495S0100000_13(this, 5), this.a, 7);
    }

    public C574460MYf(Context context, int i, Message message) {
        this.a = context;
        this.b = i;
    }
}
