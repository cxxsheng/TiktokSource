package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.model.INPUT_PARAM_KEY;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581770r9g extends AbstractC1581920r9v {
    public HSImageView c;
    public TextView d;
    public RecyclerView e;
    public final IBaseUser f;
    public Disposable g;
    public final C1581750r9e h;
    public final Boolean i;
    public final /* synthetic */ C1581780r9h j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581770r9g(C1581780r9h c1581780r9h, View view, AbstractC1582200rAN panelBridges) {
        Object obj;
        Map<Object, Object> map;
        super(view, panelBridges);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(panelBridges, "panelBridges");
        this.j = c1581780r9h;
        CommentFlowContext commentFlowContextLJJIL = panelBridges.LJJIL();
        if (commentFlowContextLJJIL != null && (map = commentFlowContextLJJIL.LIZIZ) != null) {
            obj = map.get(INPUT_PARAM_KEY.TargetUser);
        } else {
            obj = null;
        }
        this.f = obj instanceof IBaseUser ? (IBaseUser) obj : null;
        this.h = new C1581750r9e();
        this.i = C1581580r9N.LIZ.getValue();
    }
}
