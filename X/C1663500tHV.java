package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663500tHV {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC1660690tCy) {
            ((InterfaceC1660690tCy) holder).onViewHolderSelected(holder.f);
        }
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
            ((InterfaceC1660690tCy) interfaceC1660870tDG).onViewHolderSelected(holder.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC1660690tCy) {
            ((InterfaceC1660690tCy) holder).onViewHolderUnSelected();
        }
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
            ((InterfaceC1660690tCy) interfaceC1660870tDG).onViewHolderUnSelected();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(HorizonPagerAdapter.Holder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) holder).onPageScrollStateChanged(i);
        }
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) interfaceC1660870tDG).onPageScrollStateChanged(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(HorizonPagerAdapter.Holder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) holder).onPageSelected(i);
        }
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) interfaceC1660870tDG).onPageSelected(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(HorizonPagerAdapter.Holder holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC1663700tHp) {
            ((InterfaceC1663700tHp) holder).LIZLLL(z);
        }
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
            ((InterfaceC1663700tHp) interfaceC1660870tDG).LIZLLL(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(HorizonPagerAdapter.Holder holder, HorizonStruct data, HorizonParams params) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        if (holder instanceof InterfaceC1663700tHp) {
            ((InterfaceC1663700tHp) holder).LIZIZ(data, holder.f);
        }
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
            ((InterfaceC1663700tHp) interfaceC1660870tDG).LIZIZ(data, holder.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(HorizonPagerAdapter.Holder holder, int i, float f, int i2) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) holder).onPageScrolled(i, f, i2);
        }
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) interfaceC1660870tDG).onPageScrolled(i, f, i2);
        }
    }
}
