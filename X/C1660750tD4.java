package X;

import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0tD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660750tD4 extends C1660770tD6 implements InterfaceC1660400tCV {
    public List<InterfaceC20181013r3> a;

    @Override // X.InterfaceC1660960tDP
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJ(List<? extends InterfaceC20076613aD> list) {
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJFF(List<? extends InterfaceC20076613aD> list) {
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJII() {
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJIILL(HorizonPagerAdapter.Holder holder) {
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIFFI(float f) {
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIIZ(HorizonPagerAdapter.Holder holder) {
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIIZI(HorizonPagerAdapter.Holder holder) {
    }

    @Override // X.InterfaceC1660960tDP
    public final InterfaceC1306230jzG getPlayStateInfo() {
        return null;
    }

    @Override // X.InterfaceC1660960tDP
    public final void setVideoMute(boolean z) {
    }

    @Override // X.InterfaceC1660960tDP
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        List<InterfaceC20181013r3> list = this.a;
        if (list == null || interfaceC20181013r3 == null) {
            return;
        }
        list.remove(interfaceC20181013r3);
    }

    @Override // X.InterfaceC1660960tDP
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        if (interfaceC20181013r3 == null) {
            return;
        }
        List<InterfaceC20181013r3> list = this.a;
        if (list == null) {
            this.a = CollectionsKt__CollectionsKt.mutableListOf(interfaceC20181013r3);
        } else {
            list.add(interfaceC20181013r3);
        }
    }
}
