package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.icon_modify.IPadIconModifyService;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252511CzG implements IPadIconModifyService {
    public static final C2252511CzG LIZIZ = new C2252511CzG();
    public final /* synthetic */ IPadIconModifyService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.icon_modify.IPadIconModifyService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.icon_modify.IPadIconModifyService
    public final void LIZIZ(C1DEE dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZ.LIZIZ(dialog);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.icon_modify.IPadIconModifyService
    public final boolean enable() {
        return this.LIZ.enable();
    }

    public C2252511CzG() {
        IPadIconModifyService iPadIconModifyServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadIconModifyService.class, false);
        if (serviceFromMap != null) {
            iPadIconModifyServiceLIZJ = (IPadIconModifyService) serviceFromMap;
        } else {
            iPadIconModifyServiceLIZJ = PadIconModifyServiceImpl.LIZJ();
        }
        this.LIZ = iPadIconModifyServiceLIZJ;
    }
}
