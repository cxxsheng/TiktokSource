package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.useritem.IUserItemService;
import com.ss.android.ugc.aweme.useritem.UserItemServiceImpl;
import com.ss.android.ugc.aweme.useritem.bean.UserItemResponse;
import kotlin.coroutines.Continuation;

/* renamed from: X.0Ekk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377750Ekk implements IUserItemService {
    public static final C377750Ekk LIZIZ = new C377750Ekk();
    public final /* synthetic */ IUserItemService LIZ;

    @Override // com.ss.android.ugc.aweme.useritem.IUserItemService
    public final Object LIZ(C373670EeA c373670EeA, Continuation<? super UserItemResponse> continuation) {
        return this.LIZ.LIZ(c373670EeA, continuation);
    }

    public C377750Ekk() {
        IUserItemService iUserItemServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserItemService.class, false);
        if (serviceFromMap != null) {
            iUserItemServiceLIZIZ = (IUserItemService) serviceFromMap;
        } else {
            iUserItemServiceLIZIZ = UserItemServiceImpl.LIZIZ();
        }
        this.LIZ = iUserItemServiceLIZIZ;
    }
}
