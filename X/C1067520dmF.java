package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067520dmF extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final DuxTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1067520dmF(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c_g_res_0x7f0a199a);
    }
}
