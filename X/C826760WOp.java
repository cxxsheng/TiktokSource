package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.commentv3.view.SheetPanelDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826760WOp extends RecyclerView.ViewHolder {
    public final TextView a;
    public final /* synthetic */ SheetPanelDialog b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C826760WOp(SheetPanelDialog sheetPanelDialog, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = sheetPanelDialog;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
    }
}
