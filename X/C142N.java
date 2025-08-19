package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142N, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142N extends RecyclerView.ViewHolder {
    public final DoubleColorBallAnimationView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C142N(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.loading_view);
    }
}
