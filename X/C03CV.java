package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.comment.IFamiliarDiggCommentTagService;
import com.ss.android.ugc.aweme.interaction.comment.service.FamiliarDiggCommentTagServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03CV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CV implements IFamiliarDiggCommentTagService {
    public static final C03CV LIZIZ = new C03CV();
    public final /* synthetic */ IFamiliarDiggCommentTagService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.comment.IFamiliarDiggCommentTagService
    public final void LIZ(Aweme aweme, Integer num, String str, String tagType, String actionType) {
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ.LIZ(aweme, num, str, tagType, actionType);
    }

    public C03CV() {
        IFamiliarDiggCommentTagService iFamiliarDiggCommentTagServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarDiggCommentTagService.class, false);
        if (serviceFromMap != null) {
            iFamiliarDiggCommentTagServiceLIZIZ = (IFamiliarDiggCommentTagService) serviceFromMap;
        } else {
            iFamiliarDiggCommentTagServiceLIZIZ = FamiliarDiggCommentTagServiceImpl.LIZIZ();
        }
        this.LIZ = iFamiliarDiggCommentTagServiceLIZIZ;
    }
}
