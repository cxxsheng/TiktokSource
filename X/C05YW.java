package X;

import android.app.Dialog;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.widget.FrameLayout;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05YW, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05YW implements InterfaceC2260331DSi {
    public CharSequence LIZ = "";
    public DuxTextView LIZIZ;

    @Override // X.InterfaceC2260331DSi
    public final void LIZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    @Override // X.InterfaceC2260331DSi
    public final void LIZIZ(Context context, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1S);
        duxTextView.setTextColor(duxTextView.getResources().getColorStateList(R.color.TextReverse2));
        duxTextView.setLinkTextColor(duxTextView.getResources().getColorStateList(R.color.__res_0x7f0601f4));
        this.LIZIZ = duxTextView;
        parent.addView(this.LIZIZ, new FrameLayout.LayoutParams(-1, -2));
        DuxTextView duxTextView2 = this.LIZIZ;
        if (duxTextView2 != null) {
            duxTextView2.setText(this.LIZ);
        }
        DuxTextView duxTextView3 = this.LIZIZ;
        if (duxTextView3 != null) {
            duxTextView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }
}
