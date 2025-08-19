package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054O, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C054O extends RecyclerView.ViewHolder {
    public final ViewGroup a;
    public final TextView b;
    public final ImageView c;
    public final /* synthetic */ C054N d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C054O(C054N c054n, View itemView, ViewGroup parent) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.d = c054n;
        this.a = parent;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3dg_res_0x7f0abee4);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zw8);
    }
}
