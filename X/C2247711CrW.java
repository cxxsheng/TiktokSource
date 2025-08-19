package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IPadCommentSplitService;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.service.PadCommentSplitService;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "使用IMultifacetedCommentSplitDelegate")
/* renamed from: X.1CrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247711CrW implements IPadCommentSplitService {
    public static final C2247711CrW LIZIZ = new C2247711CrW();
    public final /* synthetic */ IPadCommentSplitService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IPadCommentSplitService
    public final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IPadCommentSplitService
    public final boolean LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZIZ(activity);
    }

    public C2247711CrW() {
        IPadCommentSplitService iPadCommentSplitServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadCommentSplitService.class, false);
        if (serviceFromMap != null) {
            iPadCommentSplitServiceLIZJ = (IPadCommentSplitService) serviceFromMap;
        } else {
            iPadCommentSplitServiceLIZJ = PadCommentSplitService.LIZJ();
        }
        this.LIZ = iPadCommentSplitServiceLIZJ;
    }
}
