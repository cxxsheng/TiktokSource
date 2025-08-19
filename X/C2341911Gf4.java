package X;

import com.ss.android.ugc.aweme.live.msgcenter.interfaces.ReleaseScene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341911Gf4 implements InterfaceC2243881ClL {
    public C2342241Gfb LIZ;
    public C2342251Gfc LIZIZ;

    @Override // X.InterfaceC2243881ClL
    public final void LIZIZ(C2243901ClN subscriber, String str) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
    }

    @Override // X.InterfaceC2243881ClL
    public final void LIZJ(ReleaseScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.InterfaceC2243881ClL
    public final void LIZLLL(C2243901ClN subscriber, String str) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
    }

    @Override // X.InterfaceC2243881ClL
    public final Object getData(String str) {
        Map<String, Object> map;
        Object obj;
        C2342241Gfb c2342241Gfb = this.LIZ;
        if (c2342241Gfb == null || (map = c2342241Gfb.LJI) == null || (obj = map.get(str)) == null) {
            return null;
        }
        return obj;
    }

    @Override // X.InterfaceC2243881ClL
    public final void LIZ(Boolean bool, Object updateData, String dataName) {
        Intrinsics.checkNotNullParameter(dataName, "dataName");
        Intrinsics.checkNotNullParameter(updateData, "updateData");
        C2342241Gfb c2342241Gfb = this.LIZ;
        if (c2342241Gfb != null) {
            c2342241Gfb.LJI(updateData, dataName);
            C2342251Gfc c2342251Gfc = this.LIZIZ;
            if (c2342251Gfc != null) {
                c2342251Gfc.LIZLLL(this.LIZ, false, null, null, null, null);
            }
        }
    }
}
