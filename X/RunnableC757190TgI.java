package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.ui.UploadLoadingNewUIDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC757190TgI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ UploadLoadingNewUIDelegate a;
    public final /* synthetic */ int b;

    public RunnableC757190TgI(int i, UploadLoadingNewUIDelegate uploadLoadingNewUIDelegate) {
        this.a = uploadLoadingNewUIDelegate;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.a.LIZIZ;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u2h);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append('%');
        textView.setText(StringBuilderCache.release(sb));
        View view3 = this.a.LIZIZ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.u2h);
        View view4 = this.a.LIZIZ;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view2 = view4;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u2h)).getText());
    }
}
