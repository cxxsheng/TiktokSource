package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ks3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340200ks3 extends BaseAdapter<C503210Jhc> {
    public static final /* synthetic */ int B = 0;
    public C1340210ks4 A;
    public final Context x;
    public final Function1<String, Unit> y;
    public int z;

    public static String LLLLZIL(List list) {
        int size = list.size();
        String strRelease = "";
        for (int i = 0; i < size; i++) {
            if (i == 0) {
                strRelease = String.valueOf(((C503210Jhc) list.get(i)).LIZ.id);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(',');
                sb.append(((C503210Jhc) list.get(i)).LIZ.id);
                strRelease = StringBuilderCache.release(sb);
            }
        }
        return strRelease;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1340200ks3(Context mContext, Function1<? super String, Unit> dislikeSwapListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dislikeSwapListener, "dislikeSwapListener");
        this.x = mContext;
        this.y = dislikeSwapListener;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        final C1340180ks1 c1340180ks1 = new C1340180ks1(this.x);
        c1340180ks1.setMDislikeSwapListener(this.y);
        c1340180ks1.setMHeight(this.z);
        c1340180ks1.setImportantForAccessibility(2);
        return new RecyclerView.ViewHolder(c1340180ks1) { // from class: X.0ks5
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x010d A[PHI: r0
      0x010d: PHI (r0v38 java.lang.String) = (r0v34 java.lang.String), (r0v35 java.lang.String), (r0v41 java.lang.String) binds: [B:51:0x010a, B:49:0x0102, B:35:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r13, int r14) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1340200ks3.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
