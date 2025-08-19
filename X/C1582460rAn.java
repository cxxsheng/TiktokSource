package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582460rAn extends AbstractC1581920r9v {
    public TextView c;
    public Boolean d;
    public final /* synthetic */ C1582450rAm e;

    public final void LJII(boolean z) {
        if (Intrinsics.areEqual(this.d, Boolean.valueOf(z))) {
            return;
        }
        if (z) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setClickable(true);
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setAlpha(1.0f);
            }
            LiveAccessibilityHelper.LIZIZ(this.c, C1621630sBy.LJJIII(R.string.__res_0x7f118dc3), true);
        } else {
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setClickable(false);
            }
            TextView textView4 = this.c;
            if (textView4 != null) {
                textView4.setAlpha(0.34f);
            }
            LiveAccessibilityHelper.LIZ(this.c, C1621630sBy.LJJIII(R.string.__res_0x7f118dc4));
        }
        this.d = Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582460rAn(C1582450rAm c1582450rAm, View view, AbstractC1582200rAN panelBridge) {
        super(view, panelBridge);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        this.e = c1582450rAm;
    }
}
