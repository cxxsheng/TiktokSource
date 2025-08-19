package X;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.following.special.ISpecialFollowService;
import com.ss.android.ugc.aweme.following.special.SpecialFollowCommitResponse;
import com.ss.android.ugc.aweme.following.special.SpecialFollowServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19456510xU implements ISpecialFollowService {
    public static final C19456510xU LIZIZ = new C19456510xU();
    public final /* synthetic */ ISpecialFollowService LIZ;

    @Override // com.ss.android.ugc.aweme.following.special.ISpecialFollowService
    public final void LIZ(String enterFrom, String entrancePosition, String str, String authorId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entrancePosition, "entrancePosition");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        this.LIZ.LIZ(enterFrom, entrancePosition, str, authorId);
    }

    @Override // com.ss.android.ugc.aweme.following.special.ISpecialFollowService
    public final void LIZIZ(FragmentManager fragmentManager, String enterFrom, User user) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LIZIZ(fragmentManager, enterFrom, user);
    }

    @Override // com.ss.android.ugc.aweme.following.special.ISpecialFollowService
    public final void LIZJ(String userId, String str, int i, String enterFrom, String enterMethod, Map<String, String> map, FragmentManager fragmentManager, LifecycleOwner lifecycleOwner, int i2, Function1<? super Result<SpecialFollowCommitResponse>, Unit> function1) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LIZJ(userId, str, i, enterFrom, enterMethod, map, fragmentManager, lifecycleOwner, i2, function1);
    }

    @Override // com.ss.android.ugc.aweme.following.special.ISpecialFollowService
    public final void LIZLLL(String toastString) {
        Intrinsics.checkNotNullParameter(toastString, "toastString");
        this.LIZ.LIZLLL(toastString);
    }

    public C19456510xU() {
        ISpecialFollowService iSpecialFollowServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISpecialFollowService.class, false);
        if (serviceFromMap != null) {
            iSpecialFollowServiceLJ = (ISpecialFollowService) serviceFromMap;
        } else {
            iSpecialFollowServiceLJ = SpecialFollowServiceImpl.LJ();
        }
        this.LIZ = iSpecialFollowServiceLJ;
    }
}
