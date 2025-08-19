package X;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800900VNd extends C800930VNg {
    public final /* synthetic */ C0VNK LIZ;

    @Override // X.InterfaceC800950VNi
    public final void onStart() {
    }

    @Override // X.InterfaceC800950VNi
    public final void onFinish() {
        final C0VNK c0vnk = this.LIZ;
        C0VO9.LIZJ(new Runnable() { // from class: X.0VNa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView textView = c0vnk.l;
                String string = null;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmSmsBtn");
                    textView = null;
                }
                textView.setEnabled(true);
                TextView textView2 = c0vnk.l;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmSmsBtn");
                    textView2 = null;
                }
                AppCompatActivity appCompatActivityLIZIZ = c0vnk.LIZIZ();
                if (appCompatActivityLIZIZ != null) {
                    string = appCompatActivityLIZIZ.getString(R.string.__res_0x7f113a6a);
                }
                textView2.setText(string);
            }
        });
    }

    public C800900VNd(C0VNK c0vnk) {
        this.LIZ = c0vnk;
    }

    @Override // X.InterfaceC800950VNi
    public final void onTick(final long j) {
        final C0VNK c0vnk = this.LIZ;
        C0VO9.LIZJ(new Runnable() { // from class: X.0VNb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView textView = c0vnk.l;
                String string = null;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmSmsBtn");
                    textView = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                AppCompatActivity appCompatActivityLIZIZ = c0vnk.LIZIZ();
                if (appCompatActivityLIZIZ != null) {
                    string = appCompatActivityLIZIZ.getString(R.string.__res_0x7f113a6a);
                }
                sb.append(string);
                sb.append(" (");
                sb.append((j / 1000) + 1);
                sb.append("s)");
                textView.setText(StringBuilderCache.release(sb));
            }
        });
    }
}
