package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.editor.track.maintrack.FrameItemView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EK9, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EK9 extends RecyclerView.ViewHolder {
    public final ViewGroup a;
    public final FrameItemView b;
    public C1EK5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EK9(ViewGroup root, FrameItemView frameView) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(frameView, "frameView");
        this.a = root;
        this.b = frameView;
    }
}
