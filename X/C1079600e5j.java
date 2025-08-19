package X;

import android.view.View;
import com.bytedance.jedi.ext.adapter.multitype.SingleTypeAdapter;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0e5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079600e5j extends SingleTypeAdapter<CommentEmoji> {
    public final List<CommentEmoji> b = new ArrayList();
    public Integer c;
    public Function3<? super View, ? super CommentEmoji, ? super Integer, Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[PHI: r0
      0x003b: PHI (r0v2 java.lang.Integer) = (r0v1 java.lang.Integer), (r0v9 java.lang.Integer) binds: [B:3:0x0007, B:8:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Integer] */
    @Override // com.bytedance.jedi.ext.adapter.multitype.SingleTypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder<com.ss.android.ugc.aweme.comment.model.CommentEmoji> LLLLL(android.view.ViewGroup r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Integer r0 = r3.c
            if (r0 != 0) goto L3b
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r1 = r2.getHasMatched()
            r0 = 2131559464(0x7f0d0428, float:1.8744273E38)
            if (r1 != 0) goto L24
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.value = r0
        L24:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L3b
            r0 = 2131559464(0x7f0d0428, float:1.8744273E38)
        L31:
            X.0e5k r1 = new X.0e5k
            r1.<init>(r4, r0)
            kotlin.jvm.functions.Function3<? super android.view.View, ? super com.ss.android.ugc.aweme.comment.model.CommentEmoji, ? super java.lang.Integer, kotlin.Unit> r0 = r3.d
            r1.b = r0
            return r1
        L3b:
            int r0 = r0.intValue()
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1079600e5j.LLLLL(android.view.ViewGroup):com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder");
    }

    @Override // X.C0DW1
    public final Object LLLLIL(int i, boolean z) {
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            return ((ArrayList) this.b).get(i);
        }
        return null;
    }
}
