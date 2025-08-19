package X;

import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.setting.ui.widget.SelfInfoItemView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC818820VxV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SelfInfoItemView a;
    public final /* synthetic */ String b;

    public RunnableC818820VxV(SelfInfoItemView selfInfoItemView, String str) {
        this.a = selfInfoItemView;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.d.getPaint().measureText(this.b) > this.a.d.getWidth()) {
            DmtTextView dmtTextView = this.a.d;
            String strSubstring = this.b.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            dmtTextView.setText(strSubstring);
            return;
        }
        this.a.d.setText(this.b);
    }
}
