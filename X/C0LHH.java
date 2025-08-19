package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LHH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LHH extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int d = 0;
    public final View a;
    public final float b;
    public final float c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LHH(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = UIUtils.dip2Px(view.getContext(), 266.0f);
        this.c = UIUtils.dip2Px(view.getContext(), 80.0f);
    }
}
