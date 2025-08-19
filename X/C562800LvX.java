package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562800LvX extends RecyclerView.ViewHolder {
    public final TextView a;
    public final TextView b;
    public final Context c;
    public FavoritesFolderInfo d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C562800LvX(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_2_res_0x7f0ab80b);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.c = itemView.getContext();
    }
}
