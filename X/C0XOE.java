package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.following.model.DefaultImpl;
import com.ss.android.ugc.aweme.following.model.IFollowItemService;
import java.util.List;

/* renamed from: X.0XOE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOE implements IFollowItemService {
    public static final C0XOE LIZIZ = new C0XOE();
    public final /* synthetic */ IFollowItemService LIZ;

    @Override // com.ss.android.ugc.aweme.following.model.IFollowItemService
    public final List<C0XO9> items() {
        return this.LIZ.items();
    }

    public C0XOE() {
        IFollowItemService iFollowItemServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowItemService.class, false);
        if (serviceFromMap != null) {
            iFollowItemServiceLIZ = (IFollowItemService) serviceFromMap;
        } else {
            iFollowItemServiceLIZ = DefaultImpl.LIZ();
        }
        this.LIZ = iFollowItemServiceLIZ;
    }
}
