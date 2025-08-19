package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FGG, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FGG {
    public static final List<C1FGE> LIZ(EffectCategoryResponse effectCategoryResponse) {
        if (effectCategoryResponse == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Effect effect : effectCategoryResponse.getTotalEffects()) {
            if (effect != null) {
                LIZIZ(effect, arrayList, -1);
            }
        }
        return arrayList;
    }

    public static final void LIZIZ(Effect it, List<C1FGE> result, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            C2237981Cbp c2237981Cbp = (C2237981Cbp) CukaieManifest.LJ().fromJson(it.getExtra(), C2237981Cbp.class);
            if (c2237981Cbp != null) {
                String name = it.getName();
                Intrinsics.checkNotNullParameter(name, "<set-?>");
                c2237981Cbp.LIZ = name;
            } else {
                c2237981Cbp = new C2237981Cbp("", "", "", false);
            }
            if (i != -1) {
                ((ArrayList) result).add(i, new C1FGE(it, c2237981Cbp));
            } else {
                ((ArrayList) result).add(new C1FGE(it, c2237981Cbp));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.rea28", "eff2reateefbea1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C1776250wDM.LIZIZ, e);
        }
    }
}
