package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Y9, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C15Y9 extends RecyclerView.ViewHolder {
    public LiveFlashViewModel a;
    public View b;

    public abstract void h2(C20581015Yn c20581015Yn, int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15Y9(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void i2(boolean z) {
        int i;
        LiveFlashViewModel liveFlashViewModel;
        View view = this.b;
        if (view != null) {
            if (z && (liveFlashViewModel = this.a) != null && liveFlashViewModel.w) {
                i = R.color.__res_0x7f060a97;
            } else {
                i = R.color.__res_0x7f060a22;
            }
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C625110OXa.LIZ(), i));
        }
    }
}
