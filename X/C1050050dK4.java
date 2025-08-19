package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataFetcher;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050050dK4 {
    public final C1051840dMx LIZ;
    public final CommentEmbedDataCenter LIZIZ;
    public final RecyclerView LIZJ;
    public final InterfaceC1050100dK9 LIZLLL;
    public final InterfaceC1050040dK3 LJ;
    public final Map<String, Boolean> LJFF;
    public final C1047130dFM LJI;

    public C1050050dK4(C1051840dMx commentEmbedParam, CommentEmbedDataCenter commentEmbedDataCenter) {
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        Intrinsics.checkNotNullParameter(commentEmbedDataCenter, "commentEmbedDataCenter");
        this.LIZ = commentEmbedParam;
        this.LIZIZ = commentEmbedDataCenter;
        this.LIZJ = commentEmbedParam.LIZIZ;
        this.LIZLLL = commentEmbedParam.LJFF;
        this.LJ = commentEmbedParam.LJ;
        this.LJFF = new LinkedHashMap();
        this.LJI = new C1047130dFM(commentEmbedParam);
    }

    public final void LIZ(C1049840dJj c1049840dJj, C1050070dK6 c1050070dK6, C1050060dK5 c1050060dK5) {
        String str;
        Boolean bool = (Boolean) ((LinkedHashMap) this.LJFF).get(c1050070dK6.LJFF);
        if (bool != null && bool.booleanValue()) {
            return;
        }
        this.LJFF.put(c1050070dK6.LJFF, Boolean.TRUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEmbedLoadMore: start fetch ");
        CommentRoot<?> commentRoot = c1049840dJj.LJIJJ;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        CommentEmbedDataFetcher<CommentItemList> commentEmbedDataFetcherLIZ = this.LIZIZ.LIZ(c1049840dJj);
        if (commentEmbedDataFetcherLIZ != null) {
            commentEmbedDataFetcherLIZ.LIZJ(new ALambdaS247S0300000_24(this, c1050070dK6, c1050060dK5, 15));
            ((ArrayList) commentEmbedDataFetcherLIZ.LJI).add(new ALambdaS247S0300000_24(c1049840dJj, this, c1050070dK6, 16));
            C788170UpA.LIZ(commentEmbedDataFetcherLIZ, this.LIZ.LIZ);
            commentEmbedDataFetcherLIZ.LIZLLL();
        }
    }
}
