package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1291204uh extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final SmartImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1291204uh(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qj2);
    }
}
