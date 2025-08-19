package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.IC2FloatWindowService;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.C2FloatWindowService;

/* renamed from: X.1BIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206731BIe {
    public static final /* synthetic */ C2206731BIe LIZ = new C2206731BIe();

    public static IC2FloatWindowService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2FloatWindowService.class, false);
        if (serviceFromMap != null) {
            return (IC2FloatWindowService) serviceFromMap;
        }
        return C2FloatWindowService.LIZLLL();
    }
}
