package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VRC, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VRC extends RecyclerView.ViewHolder {
    public abstract void h2(C0VRI c0vri);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VRC(View itemView, AmeSSActivity activity) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
