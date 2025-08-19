package X;

import android.text.Editable;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.gamecp.business.comment.data.CommentLabelMarkSpan;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.11xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19714211xx {
    public final Function1<C19714111xw, RecyclerView.ViewHolder> LIZ;
    public final Function1<C19714111xw, Unit> LIZIZ;
    public final Map<CommentLabelMarkSpan, C19714111xw> LIZJ;
    public int LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C19714211xx(Function1<? super C19714111xw, ? extends RecyclerView.ViewHolder> function1, Function1<? super C19714111xw, Unit> onRefreshUi) {
        Intrinsics.checkNotNullParameter(onRefreshUi, "onRefreshUi");
        this.LIZ = function1;
        this.LIZIZ = onRefreshUi;
        this.LIZJ = new LinkedHashMap();
    }

    public final boolean LIZ(Editable editable, CommentLabelMarkSpan commentLabelMarkSpan) {
        C19714111xw c19714111xw = (C19714111xw) ((LinkedHashMap) this.LIZJ).get(commentLabelMarkSpan);
        if (c19714111xw == null) {
            return false;
        }
        TypeIntrinsics.asMutableMap(this.LIZJ).remove(commentLabelMarkSpan);
        int length = this.LIZLLL - (c19714111xw.LIZ.length() + 1);
        this.LIZLLL = length;
        if (length < 0) {
            this.LIZLLL = 0;
        }
        int spanStart = editable.getSpanStart(commentLabelMarkSpan);
        int spanEnd = editable.getSpanEnd(commentLabelMarkSpan);
        if (spanStart >= 0 && spanEnd >= 0) {
            editable.delete(spanStart, spanEnd);
        }
        c19714111xw.LIZIZ = false;
        c19714111xw.LIZJ = null;
        this.LIZIZ.invoke(c19714111xw);
        HashMap<String, String> map = c19714111xw.LIZLLL;
        if (map != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJII("dygame_result_show", map);
        }
        return true;
    }
}
