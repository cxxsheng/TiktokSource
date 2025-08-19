package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;

/* renamed from: X.1DYK, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DYK {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(AbstractC1331840keZ abstractC1331840keZ, RecyclerView.ViewHolder viewHolder) {
        int iLLLZL;
        if (abstractC1331840keZ != null && viewHolder != null) {
            int iIntValue = 0;
            if (abstractC1331840keZ instanceof PostAwemeAdapter) {
                iLLLZL = ((PostAwemeAdapter) abstractC1331840keZ).LLLZL();
            } else {
                iLLLZL = 0;
            }
            Integer numValueOf = Integer.valueOf(abstractC1331840keZ.getBasicItemCount());
            if (numValueOf.intValue() > 0) {
                iIntValue = numValueOf.intValue() - iLLLZL;
            }
            int layoutPosition = (viewHolder.getLayoutPosition() + 1) - iLLLZL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iIntValue);
            sb.append('-');
            sb.append(layoutPosition);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5, androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DYK.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, androidx.recyclerview.widget.RecyclerView$ViewHolder):java.util.Map");
    }
}
