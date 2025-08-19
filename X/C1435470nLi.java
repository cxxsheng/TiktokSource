package X;

import android.util.Pair;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.sticker.presenter.BeautyModeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435470nLi implements InterfaceC1435140nLB {
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJI;
    public boolean LJIIIIZZ;
    public final Map<String, BeautyModeInfo> LJ = new LinkedHashMap();
    public final Map<String, List<String>> LJFF = new LinkedHashMap();
    public String LJII = "";
    public final List<InterfaceC1435550nLq> LJIIIZ = new ArrayList();
    public final C1435520nLn LJIIJ = new InterfaceC1434160nJb() { // from class: X.0nLn
        @Override // X.InterfaceC1434160nJb
        public final void LIZ() {
            C1435470nLi c1435470nLi = this.LIZ;
            c1435470nLi.LJIIIIZZ = false;
            Iterator it = ((ArrayList) c1435470nLi.LJIIIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1435550nLq) it.next()).LIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已切换为");
            sb.append((String) InterfaceC1432320nGd.LJJJJZ.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).second);
            ToastUtil.centerToast(StringBuilderCache.release(sb));
        }
    };
    public final List<String> LJIIJJI = new ArrayList();

    @Override // X.InterfaceC1435140nLB
    public final Map<String, BeautyModeInfo> LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1435140nLB
    public final List<String> LJ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1435140nLB
    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1435140nLB
    public final String LJII() {
        return this.LJII;
    }

    @Override // X.InterfaceC1435140nLB
    public final boolean LJI() {
        if (!this.LJI) {
            return false;
        }
        this.LJI = false;
        return true;
    }

    @Override // X.InterfaceC1435140nLB
    public final boolean LIZ() {
        if (this.LIZJ) {
            return false;
        }
        if (!this.LIZIZ) {
            this.LIZJ = true;
            return false;
        }
        return this.LIZLLL;
    }

    public final BeautyModeInfo LJIIIZ(String modeKey) {
        Intrinsics.checkNotNullParameter(modeKey, "modeKey");
        return (BeautyModeInfo) ((LinkedHashMap) this.LJ).get(modeKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r9) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1435470nLi.LJIIJ(com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type):void");
    }

    @Override // X.InterfaceC1435140nLB
    public final void LIZLLL(InterfaceC1435550nLq listener, String panel) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(panel, "panel");
        ((ArrayList) this.LJIIIZ).remove(listener);
        ((ArrayList) this.LJIIJJI).remove(panel);
    }

    @Override // X.InterfaceC1435140nLB
    public final void LIZIZ(InterfaceC1435550nLq listener, String panel) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (panel.length() > 0) {
            if (!((ArrayList) this.LJIIJJI).contains(panel)) {
                ((ArrayList) this.LJIIJJI).add(panel);
                ((ArrayList) this.LJIIIZ).add(listener);
                return;
            }
            return;
        }
        ((ArrayList) this.LJIIIZ).add(listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1435140nLB
    public final void LJIIIIZZ(String newModeKey, String newModeName) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(newModeKey, "newModeKey");
        Intrinsics.checkNotNullParameter(newModeName, "newModeName");
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        C1435430nLe.LIZJ(liveEffectContextFactoryDelegate$Type).LLLLLLZ(newModeKey);
        C1436560nNT<Map<String, Double>> c1436560nNT = InterfaceC1432320nGd.LJI;
        Map map = (Map) c1436560nNT.LIZ(liveEffectContextFactoryDelegate$Type);
        Intrinsics.checkNotNull(map);
        C1436560nNT<Pair<String, String>> c1436560nNT2 = InterfaceC1432320nGd.LJJJJZ;
        Object obj = c1436560nNT2.LIZ(liveEffectContextFactoryDelegate$Type).first;
        C1436560nNT<Integer> c1436560nNT3 = InterfaceC1432320nGd.LJFF;
        map.put(obj, Double.valueOf(c1436560nNT3.LIZ(liveEffectContextFactoryDelegate$Type).intValue()));
        c1436560nNT.LIZJ(liveEffectContextFactoryDelegate$Type, map);
        c1436560nNT2.LIZJ(liveEffectContextFactoryDelegate$Type, new Pair<>(newModeKey, newModeName));
        this.LJIIIIZZ = true;
        Double d = (Double) ((Map) c1436560nNT.LIZ(liveEffectContextFactoryDelegate$Type)).get(c1436560nNT2.LIZ(liveEffectContextFactoryDelegate$Type).first);
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        c1436560nNT3.LIZJ(liveEffectContextFactoryDelegate$Type, Integer.valueOf((int) dDoubleValue));
        C1435430nLe.LIZJ(liveEffectContextFactoryDelegate$Type).LLLZI(this.LJIIJ);
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1435550nLq) it.next()).onChange();
        }
    }
}
