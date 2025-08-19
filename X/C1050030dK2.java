package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter;
import com.ss.android.ugc.aweme.comment.util.CommentAnimManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dK2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050030dK2 {
    public final C1051840dMx LIZ;
    public final CommentEmbedDataCenter LIZIZ;
    public final InterfaceC1050100dK9 LIZJ;
    public final RecyclerView.Adapter LIZLLL;
    public final InterfaceC1050040dK3 LJ;
    public boolean LJFF;
    public final CommentAnimManager LJI;
    public final ArrayList<String> LJII;

    public C1050030dK2(C1051840dMx commentEmbedParam, CommentEmbedDataCenter commentEmbedDataCenter) {
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        Intrinsics.checkNotNullParameter(commentEmbedDataCenter, "commentEmbedDataCenter");
        this.LIZ = commentEmbedParam;
        this.LIZIZ = commentEmbedDataCenter;
        this.LIZJ = commentEmbedParam.LJFF;
        this.LIZLLL = commentEmbedParam.LIZIZ.getAdapter();
        this.LJ = commentEmbedParam.LJ;
        this.LJFF = true;
        this.LJI = new CommentAnimManager(commentEmbedParam.LIZIZ.getContext());
        this.LJII = new ArrayList<>();
    }
}
