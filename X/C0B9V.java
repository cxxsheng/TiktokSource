package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0B9V, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0B9V extends RecyclerView.ViewHolder {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final /* synthetic */ C0BE6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B9V(C0BE6 c0be6, View view) {
        super(view);
        this.d = c0be6;
        this.a = view;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0f);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xeb);
    }
}
