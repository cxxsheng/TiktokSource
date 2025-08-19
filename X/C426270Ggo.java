package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;

/* renamed from: X.0Ggo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426270Ggo extends AbstractC425780Gg1<AwemeDraft> {
    public TextView b;
    public TextView c;
    public final boolean d;
    public boolean e;
    public final Context f;

    public C426270Ggo(boolean z, View view) {
        super(view);
        this.d = z;
        this.b = (TextView) ViewCompat.requireViewById(view, R.id._2qc_res_0x7f0abaa0);
        this.c = (TextView) ViewCompat.requireViewById(view, R.id._1l3_res_0x7f0ab3a5);
        this.f = view.getContext();
    }
}
