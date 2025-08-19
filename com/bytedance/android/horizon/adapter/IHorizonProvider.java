package com.bytedance.android.horizon.adapter;

import X.InterfaceC1664060tIP;
import X.InterfaceC1664070tIQ;
import android.view.ViewGroup;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter.Holder;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;

/* loaded from: classes28.dex */
public interface IHorizonProvider<VH extends HorizonPagerAdapter.Holder> extends InterfaceC1664060tIP, InterfaceC1664070tIQ {
    void LIZ(VH vh);

    void LJIIIIZZ(VH vh);

    void LJIIIZ(VH vh, HorizonStruct horizonStruct, HorizonParams horizonParams);

    void LJIIJ(VH vh, boolean z);

    void LJIIJJI(VH vh, int i);

    VH LJIIL(ViewGroup viewGroup, HorizonParams horizonParams);

    String LJIILIIL(VH vh);

    void LJIILJJIL(VH vh, int i, float f, int i2);

    void LJIILL(VH vh, int i);
}
