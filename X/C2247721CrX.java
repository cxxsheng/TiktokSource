package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.fold.feed.IFoldCommentSplitService;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.service.FoldCommentSplitService;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "使用IMultifacetedCommentSplitDelegate")
/* renamed from: X.1CrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247721CrX implements IFoldCommentSplitService {
    public static final C2247721CrX LIZIZ = new C2247721CrX();
    public final /* synthetic */ IFoldCommentSplitService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.fold.feed.IFoldCommentSplitService
    public final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.feed.IFoldCommentSplitService
    public final boolean LIZIZ(Context context) {
        return this.LIZ.LIZIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.feed.IFoldCommentSplitService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    public C2247721CrX() {
        IFoldCommentSplitService iFoldCommentSplitServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFoldCommentSplitService.class, false);
        if (serviceFromMap != null) {
            iFoldCommentSplitServiceLIZLLL = (IFoldCommentSplitService) serviceFromMap;
        } else {
            iFoldCommentSplitServiceLIZLLL = FoldCommentSplitService.LIZLLL();
        }
        this.LIZ = iFoldCommentSplitServiceLIZLLL;
    }
}
