package X;

import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489900J2z {
    public static IBatManManger LIZ() {
        IBatManManger iBatManMangerLJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBatManManger.class, false);
        if (serviceFromMap != null) {
            iBatManMangerLJJI = (IBatManManger) serviceFromMap;
        } else {
            iBatManMangerLJJI = BatmanManagerDefaultImpl.LJJI();
        }
        Intrinsics.checkNotNullExpressionValue(iBatManMangerLJJI, "get().getService(IBatManManger::class.java)");
        return iBatManMangerLJJI;
    }
}
