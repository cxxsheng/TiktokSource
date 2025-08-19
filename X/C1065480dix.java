package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.digg.IDiggService;
import com.ss.android.ugc.aweme.interaction.digg.DiggServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065480dix implements IDiggService {
    public static final C1065480dix LIZIZ = new C1065480dix();
    public final /* synthetic */ IDiggService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.digg.IDiggService
    public final Fragment LIZ(Aweme aweme, String str, String previousPage, String str2, VideoCommentPageParam videoCommentPageParam) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        return this.LIZ.LIZ(aweme, str, previousPage, str2, videoCommentPageParam);
    }

    public C1065480dix() {
        IDiggService iDiggServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDiggService.class, false);
        if (serviceFromMap != null) {
            iDiggServiceLIZIZ = (IDiggService) serviceFromMap;
        } else {
            iDiggServiceLIZIZ = DiggServiceImpl.LIZIZ();
        }
        this.LIZ = iDiggServiceLIZIZ;
    }
}
