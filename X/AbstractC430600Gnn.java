package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC430600Gnn extends RecyclerView.ViewHolder {
    public final View a;

    public void i2(CoCreatorModel coCreatorModel) {
    }

    public final FragmentActivity h2() {
        Activity activityLIZ;
        Context context = this.a.getContext();
        if (context != null) {
            activityLIZ = C430610Gno.LIZ(context);
        } else {
            activityLIZ = null;
        }
        if (!(activityLIZ instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) activityLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC430600Gnn(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }
}
