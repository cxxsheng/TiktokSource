package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08R6, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C08R6 extends RecyclerView.ViewHolder {
    public abstract void h2(CertificateTaskStruct certificateTaskStruct);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08R6(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
