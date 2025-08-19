package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;
import com.ss.android.ugc.aweme.privacy.IPartlySeeService;
import com.ss.android.ugc.aweme.privacy.partsee.PartlySeeServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255111D8g implements IPartlySeeService {
    public static final C2255111D8g LIZIZ = new C2255111D8g();
    public final /* synthetic */ IPartlySeeService LIZ;

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final boolean LIZJ(Aweme aweme) {
        return this.LIZ.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LIZLLL(C14R0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ.LIZLLL(action);
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LJ(Aweme aweme, int i, Function0<Unit> function0) {
        this.LIZ.LJ(aweme, i, function0);
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LJFF(Aweme aweme, List<? extends User> list, int i, Function0<Unit> function0) {
        this.LIZ.LJFF(aweme, list, i, function0);
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LJI(C1D8Q authorizeAndShareAction) {
        Intrinsics.checkNotNullParameter(authorizeAndShareAction, "authorizeAndShareAction");
        this.LIZ.LJI(authorizeAndShareAction);
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final boolean LJII(Aweme aweme) {
        return this.LIZ.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final boolean LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LJIIIZ(Aweme aweme, PrivateUrlModel privateUrlModel) {
        Intrinsics.checkNotNullParameter(privateUrlModel, "privateUrlModel");
        this.LIZ.LJIIIZ(aweme, privateUrlModel);
    }

    public C2255111D8g() {
        IPartlySeeService iPartlySeeServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPartlySeeService.class, false);
        if (serviceFromMap != null) {
            iPartlySeeServiceLIZIZ = (IPartlySeeService) serviceFromMap;
        } else {
            iPartlySeeServiceLIZIZ = PartlySeeServiceImpl.LIZIZ();
        }
        this.LIZ = iPartlySeeServiceLIZIZ;
    }
}
