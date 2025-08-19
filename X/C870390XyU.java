package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870390XyU extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int c = 0;
    public final TextView a;
    public final SmartImageView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C870390XyU(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uae);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmi);
        itemView.setOutlineProvider(new C10838045p(DuxUnitExtensionKt.dp2px(20)));
        itemView.setClipToOutline(true);
    }
}
