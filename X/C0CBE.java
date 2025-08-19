package X;

import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CBE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBE {
    public final DataCenter LIZ;
    public final C0CCK LIZIZ;
    public final InteractAnimationController LIZJ;
    public final HashSet<AbstractC313690CBg> LIZLLL;
    public final HashMap<Class<? extends C0CAV>, Function3<Class<? extends C0CAV>, C0CCV, C304500Bpt, C0CAV>> LJ;
    public AbstractC313690CBg LJFF;
    public List<Integer> LJI;
    public AbstractC313690CBg LJII;
    public final List<Integer> LJIIIIZZ;
    public final List<Integer> LJIIIZ;
    public C0CAV LJIIJ;

    public static C312290C5w LIZIZ() {
        InterfaceC312270C5u value;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            return value.LJJIII();
        }
        return null;
    }

    public static List LIZ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue != 7) {
                    arrayList.add(Integer.valueOf(iIntValue));
                }
            }
        }
        return arrayList;
    }

    public C0CBE(DataCenter dataCenter, C0CCK callback, InteractAnimationController interactAnimationController) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = dataCenter;
        this.LIZIZ = callback;
        this.LIZJ = interactAnimationController;
        this.LIZLLL = new HashSet<>();
        this.LJ = new HashMap<>();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final X.C0CBE r22, final X.C0CCV r23, final java.util.List r24, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r25, boolean r26, int r27) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CBE.LIZJ(X.0CBE, X.0CCV, java.util.List, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo, boolean, int):void");
    }
}
