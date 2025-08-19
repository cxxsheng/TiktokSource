package X;

import com.bytedance.android.livesdk.config.link.LiveStreamInfoConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650140PVh {
    public static C650120PVf LIZIZ(AnonymousClass0775 manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        LiveStreamInfoConfig liveStreamInfoConfigLJJL = C668970Q5s.LJJL();
        if (liveStreamInfoConfigLJJL.getType() != 2 && liveStreamInfoConfigLJJL.getType() != 3) {
            return null;
        }
        C650130PVg c650130PVg = new C650130PVg();
        c650130PVg.LIZ = true;
        c650130PVg.LIZIZ = true;
        return c650130PVg.LIZ(manager);
    }

    public static C650120PVf LIZ(AnonymousClass0775 manager) {
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        Integer numValueOf;
        List<String> interactive_scene;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        Intrinsics.checkNotNullParameter(manager, "manager");
        LiveStreamInfoConfig liveStreamInfoConfigLJJL = C668970Q5s.LJJL();
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c0c5mLJJIII.LIZ);
        } else {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
            if (interfaceC1702406epLJJ == null || (value = interfaceC1702406epLJJ.getValue()) == null || (c312290C5wLJJIII = value.LJJIII()) == null) {
                return null;
            }
            numValueOf = Integer.valueOf(c312290C5wLJJIII.LIZ);
        }
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return null;
        }
        if ((liveStreamInfoConfigLJJL.getType() != 2 && liveStreamInfoConfigLJJL.getType() != 3) || (interactive_scene = liveStreamInfoConfigLJJL.getInteractive_scene()) == null || !interactive_scene.contains(numValueOf.toString())) {
            return null;
        }
        C650130PVg c650130PVg = new C650130PVg();
        c650130PVg.LIZ = true;
        c650130PVg.LIZIZ = true;
        return c650130PVg.LIZ(manager);
    }
}
