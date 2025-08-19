package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ComponentConfigManager;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1953007e9 implements InterfaceC1623380sEn<C1888507Lc>, InterfaceC1953407eD {
    public final ContainerContextEnv a;
    public final HashMap<Integer, C078W> b;
    public final boolean c;
    public final DataCenter d;

    public abstract boolean LJIILIIL();

    public abstract boolean LJIILJJIL(C1888507Lc c1888507Lc);

    public abstract void LJIIZILJ(C1888507Lc c1888507Lc);

    public abstract void LJIJ(C1888507Lc c1888507Lc);

    @Override // X.InterfaceC1953507eE
    public void LJJL(String str) {
        this.b.clear();
    }

    public AbstractC1953007e9(ContainerContextEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.a = env;
        this.b = new HashMap<>();
        this.c = ((Boolean) env.g.getValue()).booleanValue();
        this.d = env.f;
    }

    public final C078W LJIIL(C1888507Lc model) {
        C078W c078wLJII;
        Intrinsics.checkNotNullParameter(model, "model");
        int i = model.LIZ;
        AbstractC1941107cE abstractC1941107cED3 = this.a.D3(i);
        if (abstractC1941107cED3 == null || (c078wLJII = abstractC1941107cED3.LJII(model, LJIILIIL(), Boolean.valueOf(this.c))) == null) {
            if (this.a.D3(i) == null) {
                return null;
            }
            LJIILIIL();
            return new C06PF();
        }
        return c078wLJII;
    }

    public final void LJIILL(String info) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(info, "info");
        if (LJIILIIL()) {
            strLIZ = C1623080sEJ.LIZIZ.LIZJ();
        } else {
            strLIZ = C1623080sEJ.LIZIZ.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("behavior ");
        sb.append(info);
        ALogger.i(strLIZ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1623380sEn
    public final void LIZJ(C1888507Lc c1888507Lc, ListActionEnum action) {
        boolean zLJIILJJIL;
        C1888507Lc data = c1888507Lc;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        int i = C1623210sEW.LIZ[action.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJIJ(data);
                }
            } else {
                LJIIZILJ(data);
            }
            zLJIILJJIL = true;
        } else {
            zLJIILJJIL = LJIILJJIL(data);
        }
        C1623080sEJ.LIZIZ.LJIIIZ(data, action.name(), LJIILIIL(), this.c, zLJIILJJIL);
    }

    public final void LJIILLIIL(C1888507Lc data, boolean z) {
        String str;
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(data, "data");
        ComponentConfigManager componentConfigManager = this.a.a;
        boolean zLJIILIIL = LJIILIIL();
        if (componentConfigManager != null) {
            if (z) {
                str = "cmd_specific_behavior_loaded";
            } else {
                str = "cmd_specific_behavior_un_loaded";
            }
            boolean z2 = this.c;
            AbstractC1941107cE abstractC1941107cE = componentConfigManager.a.get(data.LIZ);
            if (abstractC1941107cE == null || (strLJIIIIZZ = abstractC1941107cE.LJIIIIZZ(zLJIILIIL, z2)) == null) {
                strLJIIIIZZ = "null";
            }
            DataCenter dataCenter = this.d;
            if (dataCenter != null) {
                dataCenter.lambda$put$1(str, new ToolbarBehaviorData(strLJIIIIZZ, zLJIILIIL, data.LJIIJJI.LIZIZ, data.LIZ, data.LIZLLL));
            }
            LJIILL("notify to component config.");
            ToolbarButton toolbarButtonLJIIJJI = null;
            if (z) {
                boolean z3 = this.c;
                AbstractC1941107cE abstractC1941107cE2 = componentConfigManager.a.get(data.LIZ);
                if (abstractC1941107cE2 != null) {
                    AbstractC1941107cE abstractC1941107cE3 = componentConfigManager.a.get(data.LIZ);
                    if (abstractC1941107cE3 != null) {
                        toolbarButtonLJIIJJI = abstractC1941107cE3.LJIIJJI(z3, zLJIILIIL);
                    }
                    abstractC1941107cE2.LIZ(toolbarButtonLJIIJJI);
                    return;
                }
                return;
            }
            boolean z4 = this.c;
            AbstractC1941107cE abstractC1941107cE4 = componentConfigManager.a.get(data.LIZ);
            if (abstractC1941107cE4 == null) {
                return;
            }
            AbstractC1941107cE abstractC1941107cE5 = componentConfigManager.a.get(data.LIZ);
            if (abstractC1941107cE5 != null) {
                toolbarButtonLJIIJJI = abstractC1941107cE5.LJIIJJI(z4, zLJIILIIL);
            }
            abstractC1941107cE4.LIZIZ(toolbarButtonLJIIJJI);
            return;
        }
        LJIILL("configManager is null when notify");
    }
}
