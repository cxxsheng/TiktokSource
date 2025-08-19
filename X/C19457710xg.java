package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19457710xg extends RecyclerView.ViewHolder {
    public final TextView a;

    public final void h2(String letter) {
        Intrinsics.checkNotNullParameter(letter, "letter");
        this.a.setText(letter);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19457710xg(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kl0);
    }
}
