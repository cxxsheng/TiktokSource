package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.commentv3.view.CommentLynxView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RI, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RI extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int c = 0;
    public final C20559515Qg a;
    public final CommentLynxView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15RI(View itemView, C20559515Qg c20559515Qg) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c20559515Qg;
        this.b = (CommentLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qak);
    }
}
