package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.common.impl.debugtool.SceneListItemView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B56, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B56 extends RecyclerView.ViewHolder {
    public final ViewGroup a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B56(SceneListItemView theDisplayView) {
        super(theDisplayView);
        Intrinsics.checkNotNullParameter(theDisplayView, "theDisplayView");
        this.a = theDisplayView;
    }
}
