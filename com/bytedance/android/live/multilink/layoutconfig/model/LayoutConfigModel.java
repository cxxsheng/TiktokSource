package com.bytedance.android.live.multilink.layoutconfig.model;

import X.C0Q50;
import X.C0Q51;
import X.C0Q5B;
import X.C668680Q4p;
import X.C668730Q4u;
import X.C668780Q4z;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class LayoutConfigModel {

    @SerializedName("adjust_base")
    public int LIZ;

    @SerializedName("adjust_map")
    public Map<String, C0Q5B> LIZLLL;

    @SerializedName("ui_container")
    public C668780Q4z LJ;

    @SerializedName("canvas")
    public C0Q51 LJFF;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public C0Q50 LJI;

    @SerializedName("regions")
    public List<C668730Q4u> LJII;

    @SerializedName("seats")
    public List<C668680Q4p> LJIIIIZZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public int LJIIIZ;

    @SerializedName("ui_layout")
    public int LJIIJ;

    @SerializedName("play_mode")
    public int LJIIJJI;

    @SerializedName("sei_ver")
    public int LJIILIIL;

    @SerializedName("sei_sub_scene")
    public int LJIILJJIL;

    @SerializedName("orientation")
    public int LJIILL;

    @SerializedName("scale")
    public int LIZIZ = 1;

    @SerializedName("align")
    public int LIZJ = 8;

    @SerializedName("spatial_id")
    public int LJIIL = -1;

    public final void LJIIZILJ() {
        this.LIZ = 0;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, C0Q5B> LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final C0Q51 LJ() {
        return this.LJFF;
    }

    public final C0Q50 LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LJIILL;
    }

    public final int LJII() {
        return this.LJIIJJI;
    }

    public final List<C668730Q4u> LJIIIIZZ() {
        return this.LJII;
    }

    public final int LJIIIZ() {
        return this.LIZIZ;
    }

    public final int LJIIJ() {
        return this.LJIIIZ;
    }

    public final List<C668680Q4p> LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final int LJIIL() {
        return this.LJIILJJIL;
    }

    public final int LJIILIIL() {
        return this.LJIILIIL;
    }

    public final int LJIILJJIL() {
        return this.LJIIL;
    }

    public final C668780Q4z LJIILL() {
        return this.LJ;
    }

    public final int LJIILLIIL() {
        return this.LJIIJ;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), this);
        json.toString();
        return json;
    }

    public final LayoutConfigModel LIZ() {
        C668780Q4z c668780Q4zLIZ;
        C0Q51 c0q51LIZ;
        LayoutConfigModel layoutConfigModel = new LayoutConfigModel();
        layoutConfigModel.LJIIIZ = this.LJIIIZ;
        layoutConfigModel.LJIIJ = this.LJIIJ;
        layoutConfigModel.LJIIJJI = this.LJIIJJI;
        layoutConfigModel.LJIILIIL = this.LJIILIIL;
        layoutConfigModel.LJIIL = this.LJIIL;
        layoutConfigModel.LJIILJJIL = this.LJIILJJIL;
        layoutConfigModel.LJIILL = this.LJIILL;
        Map<String, C0Q5B> map = this.LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry<String, C0Q5B> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue().LIZ());
            }
        }
        layoutConfigModel.LIZLLL = linkedHashMap;
        layoutConfigModel.LIZ = this.LIZ;
        layoutConfigModel.LIZIZ = this.LIZIZ;
        layoutConfigModel.LIZJ = this.LIZJ;
        C668780Q4z c668780Q4z = this.LJ;
        C0Q50 c0q50LIZ = null;
        if (c668780Q4z != null) {
            c668780Q4zLIZ = c668780Q4z.LIZ();
        } else {
            c668780Q4zLIZ = null;
        }
        layoutConfigModel.LJ = c668780Q4zLIZ;
        C0Q51 c0q51 = this.LJFF;
        if (c0q51 != null) {
            c0q51LIZ = c0q51.LIZ();
        } else {
            c0q51LIZ = null;
        }
        layoutConfigModel.LJFF = c0q51LIZ;
        C0Q50 c0q50 = this.LJI;
        if (c0q50 != null) {
            c0q50LIZ = c0q50.LIZ();
        }
        layoutConfigModel.LJI = c0q50LIZ;
        List<C668730Q4u> list = this.LJII;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).LIZ());
            }
        }
        layoutConfigModel.LJII = arrayList;
        List<C668680Q4p> list2 = this.LJIIIIZZ;
        ArrayList arrayList2 = new ArrayList();
        if (list2 != null) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList2.add(list2.get(i2).LIZ());
            }
        }
        layoutConfigModel.LJIIIIZZ = arrayList2;
        return layoutConfigModel;
    }

    public final void LJIJ(int i) {
        this.LIZJ = i;
    }

    public final void LJIJI(C0Q51 c0q51) {
        this.LJFF = c0q51;
    }

    public final void LJIJJ(C0Q50 c0q50) {
        this.LJI = c0q50;
    }

    public final void LJIJJLI(int i) {
        this.LJIILL = i;
    }

    public final void LJIL(int i) {
        this.LJIIJJI = i;
    }

    public final void LJJ(List<C668730Q4u> list) {
        this.LJII = list;
    }

    public final void LJJI(int i) {
        this.LIZIZ = i;
    }

    public final void LJJIFFI(int i) {
        this.LJIIIZ = i;
    }

    public final void LJJII(List<C668680Q4p> list) {
        this.LJIIIIZZ = list;
    }

    public final void LJJIII(int i) {
        this.LJIILJJIL = i;
    }

    public final void LJJIIJ(int i) {
        this.LJIILIIL = i;
    }

    public final void LJJIIJZLJL(int i) {
        this.LJIIL = i;
    }

    public final void LJJIIZ(C668780Q4z c668780Q4z) {
        this.LJ = c668780Q4z;
    }

    public final void LJJIIZI(int i) {
        this.LJIIJ = i;
    }
}
