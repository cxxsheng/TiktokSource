package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentMoreActionDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1391705Qa extends RecyclerView.ViewHolder {
    public final TextView a;
    public final /* synthetic */ CommentMoreActionDialog b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1391705Qa(CommentMoreActionDialog commentMoreActionDialog, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = commentMoreActionDialog;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
    }
}
