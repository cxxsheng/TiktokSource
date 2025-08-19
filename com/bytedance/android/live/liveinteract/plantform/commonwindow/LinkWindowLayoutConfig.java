package com.bytedance.android.live.liveinteract.plantform.commonwindow;

import X.C1503405np;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C666830Pyw;
import X.C667060PzJ;
import X.C668630Q4k;
import X.C668640Q4l;
import X.C668650Q4m;
import X.C668670Q4o;
import X.C668970Q5s;
import X.InterfaceC665780PxF;
import X.InterfaceC665790PxG;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LinkWindowLayoutConfig implements InterfaceC665780PxF {

    @SerializedName("ui_container")
    public C668630Q4k LIZ;

    @SerializedName("canvas")
    public C668670Q4o LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public C668650Q4m LIZJ;

    @SerializedName("regions")
    public List<C666830Pyw> LIZLLL;

    @SerializedName("seats")
    public List<C668640Q4l> LJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public int LJFF;

    @SerializedName("ui_layout")
    public int LJI;

    @SerializedName("play_mode")
    public int LJII;

    @SerializedName("sei_ver")
    public int LJIIIZ;

    @SerializedName("sei_sub_scene")
    public int LJIIJ;

    @SerializedName("orientation")
    public int LJIIJJI;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public C667060PzJ LJIILL;
    public List<Integer> LJIILLIIL;

    @SerializedName("spatial_id")
    public int LJIIIIZZ = -1;
    public boolean LJIIL = true;

    @Override // X.InterfaceC665780PxF
    public final void LIZ() {
    }

    public final C668670Q4o LIZLLL() {
        return this.LIZIZ;
    }

    public final C668650Q4m LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LJIIJJI;
    }

    public final int LJI() {
        return this.LJIIJJI;
    }

    public final int LJII() {
        return this.LJII;
    }

    public final List<C666830Pyw> LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final List<InterfaceC665790PxG> LJIIIZ() {
        return this.LIZLLL;
    }

    public final int LJIIJ() {
        return this.LJFF;
    }

    public final List<C668640Q4l> LJIIJJI() {
        return this.LJ;
    }

    public final int LJIIL() {
        return this.LJIIJ;
    }

    public final int LJIILIIL() {
        return this.LJIIIZ;
    }

    public final int LJIILJJIL() {
        return this.LJIIIIZZ;
    }

    public final C668630Q4k LJIJI() {
        return this.LIZ;
    }

    public final int LJIJJ() {
        return this.LJI;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), this);
        json.toString();
        return json;
    }

    @Override // X.InterfaceC665780PxF
    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("linkWindowLayoutConfig: (scene=");
        sb.append(this.LJFF);
        sb.append(",uiLayout=");
        sb.append(this.LJI);
        sb.append(",seiVer=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LinkWindowLayoutConfig LIZJ() {
        C668630Q4k c668630Q4kLIZ;
        C668670Q4o c668670Q4oLIZ;
        LinkWindowLayoutConfig linkWindowLayoutConfig = new LinkWindowLayoutConfig();
        linkWindowLayoutConfig.LJFF = this.LJFF;
        linkWindowLayoutConfig.LJI = this.LJI;
        linkWindowLayoutConfig.LJIIIZ = this.LJIIIZ;
        linkWindowLayoutConfig.LJIIIIZZ = this.LJIIIIZZ;
        C668630Q4k c668630Q4k = this.LIZ;
        C668650Q4m c668650Q4mLIZ = null;
        if (c668630Q4k != null) {
            c668630Q4kLIZ = c668630Q4k.LIZ();
        } else {
            c668630Q4kLIZ = null;
        }
        linkWindowLayoutConfig.LIZ = c668630Q4kLIZ;
        C668670Q4o c668670Q4o = this.LIZIZ;
        if (c668670Q4o != null) {
            c668670Q4oLIZ = c668670Q4o.LIZ();
        } else {
            c668670Q4oLIZ = null;
        }
        linkWindowLayoutConfig.LIZIZ = c668670Q4oLIZ;
        C668650Q4m c668650Q4m = this.LIZJ;
        if (c668650Q4m != null) {
            c668650Q4mLIZ = c668650Q4m.LIZ();
        }
        linkWindowLayoutConfig.LIZJ = c668650Q4mLIZ;
        List<C666830Pyw> list = this.LIZLLL;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).LIZ());
            }
        }
        linkWindowLayoutConfig.LIZLLL = arrayList;
        List<C668640Q4l> list2 = this.LJ;
        ArrayList arrayList2 = new ArrayList();
        if (list2 != null) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList2.add(list2.get(i2).LIZ());
            }
        }
        linkWindowLayoutConfig.LJ = arrayList2;
        linkWindowLayoutConfig.LJIIL = this.LJIIL;
        linkWindowLayoutConfig.LJIILIIL = this.LJIILIIL;
        linkWindowLayoutConfig.LJIILL = this.LJIILL;
        return linkWindowLayoutConfig;
    }

    public final void LJIJJLI(C668670Q4o c668670Q4o) {
        this.LIZIZ = c668670Q4o;
    }

    public final void LJIL(C668650Q4m c668650Q4m) {
        this.LIZJ = c668650Q4m;
    }

    public final void LJJ(int i) {
        this.LJIIJJI = i;
    }

    public final void LJJI(int i) {
        this.LJII = i;
    }

    public final void LJJIFFI(List<C666830Pyw> list) {
        this.LIZLLL = list;
    }

    public final void LJJII(int i) {
        this.LJFF = i;
    }

    public final void LJJIII(List<C668640Q4l> list) {
        this.LJ = list;
    }

    public final void LJJIIJ(int i) {
        this.LJIIJ = i;
    }

    public final void LJJIIJZLJL(int i) {
        this.LJIIIZ = i;
    }

    public final void LJJIIZ(int i) {
        this.LJIIIIZZ = i;
    }

    public final void LJJIIZI(C668630Q4k c668630Q4k) {
        this.LIZ = c668630Q4k;
    }

    public final void LJJIJ(int i) {
        this.LJI = i;
    }

    public final int LJIILL(int i) {
        float fLIZIZ;
        float fLJIL = i / C1621630sBy.LJIL();
        C668630Q4k c668630Q4k = this.LIZ;
        if (c668630Q4k != null) {
            fLIZIZ = c668630Q4k.LIZIZ();
        } else {
            fLIZIZ = 0.0f;
        }
        return (int) (fLJIL * C1621630sBy.LIZJ(fLIZIZ));
    }

    public final int LJIILLIIL(int i) {
        float fLIZLLL;
        float fLJIL = i / C1621630sBy.LJIL();
        C668630Q4k c668630Q4k = this.LIZ;
        if (c668630Q4k != null) {
            fLIZLLL = c668630Q4k.LIZLLL();
        } else {
            fLIZLLL = 0.0f;
        }
        return (int) (fLJIL * C1621630sBy.LIZJ(fLIZLLL));
    }

    public final int LJIIZILJ(int i) {
        float fLJ;
        C668630Q4k c668630Q4k = this.LIZ;
        if (c668630Q4k != null) {
            fLJ = c668630Q4k.LJ();
        } else {
            fLJ = 0.0f;
        }
        int iLIZJ = C1621630sBy.LIZJ(fLJ);
        if (((Boolean) C668970Q5s.g1.getValue(null, C668970Q5s.LIZ[343])).booleanValue() && !this.LJIIL && iLIZJ > 0) {
            iLIZJ += C1503405np.LIZ(C1621630sBy.LJI());
        }
        return (int) ((i / C1621630sBy.LJIL()) * iLIZJ);
    }

    public final float LJIJ(int i, int i2) {
        float fLIZIZ;
        int i3;
        C668650Q4m c668650Q4m;
        float f = i;
        C668650Q4m c668650Q4m2 = this.LIZJ;
        if (c668650Q4m2 != null) {
            Intrinsics.checkNotNull(c668650Q4m2);
            float fLIZJ = c668650Q4m2.LIZJ();
            Intrinsics.checkNotNull(this.LIZJ);
            fLIZIZ = fLIZJ / r0.LIZIZ();
        } else {
            fLIZIZ = 1.0f;
        }
        float f2 = f / fLIZIZ;
        float fLJIL = ((C1621630sBy.LJIL() - LJIIZILJ(i2)) - LJIILL(i2)) * (i2 / C1621630sBy.LJIL());
        C668670Q4o c668670Q4o = this.LIZIZ;
        if (c668670Q4o != null && c668670Q4o.LJ() == 2) {
            if (((Boolean) C668970Q5s.d1.getValue(null, C668970Q5s.LIZ[340])).booleanValue() && ((Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || PadConfigUtils.LIZJ() || FoldScreenUtils.LJ()) && (((i3 = this.LJI) == 1 || i3 == 6 || i3 == 9 || i3 == 112) && (c668650Q4m = this.LIZJ) != null))) {
                float f3 = f / fLJIL;
                Intrinsics.checkNotNull(c668650Q4m);
                float fLIZJ2 = c668650Q4m.LIZJ();
                Intrinsics.checkNotNull(this.LIZJ);
                if (f3 > fLIZJ2 / r0.LIZIZ()) {
                    return f2;
                }
            }
            return fLJIL;
        }
        return Math.min(f2, fLJIL);
    }
}
