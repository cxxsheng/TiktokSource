package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BrZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305540BrZ extends RecyclerView.ViewHolder {
    public final DoubleColorBallAnimationView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C305540BrZ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rn0);
    }
}
