package X;

import com.bytedance.locallife.live.msgcenter.interfaces.ReleaseScene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gf3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341901Gf3 implements InterfaceC2243871ClK {
    public C2342231Gfa LIZ;
    public C2342221GfZ LIZIZ;

    @Override // X.InterfaceC2243871ClK
    public final void LIZIZ(ReleaseScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.InterfaceC2243871ClK
    public final void LIZJ(C2243891ClM subscriber, String str) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
    }

    @Override // X.InterfaceC2243871ClK
    public final void LIZLLL(C2243891ClM subscriber, String str) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
    }

    @Override // X.InterfaceC2243871ClK
    public final Object getData(String str) {
        Map<String, Object> map;
        Object obj;
        C2342231Gfa c2342231Gfa = this.LIZ;
        if (c2342231Gfa == null || (map = c2342231Gfa.LJI) == null || (obj = map.get(str)) == null) {
            return null;
        }
        return obj;
    }

    @Override // X.InterfaceC2243871ClK
    public final void LIZ(Boolean bool, Object updateData, String dataName) {
        Intrinsics.checkNotNullParameter(dataName, "dataName");
        Intrinsics.checkNotNullParameter(updateData, "updateData");
        C2342231Gfa c2342231Gfa = this.LIZ;
        if (c2342231Gfa != null) {
            c2342231Gfa.LJI(updateData, dataName);
            C2342221GfZ c2342221GfZ = this.LIZIZ;
            if (c2342221GfZ != null) {
                c2342221GfZ.LIZLLL(this.LIZ, false, null, null, null, null);
            }
        }
    }
}
