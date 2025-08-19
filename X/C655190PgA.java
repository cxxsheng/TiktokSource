package X;

import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.karaokestation.view.CommonOrderSongDialog;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0PgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655190PgA extends AbstractC655170Pg8 {
    public final /* synthetic */ CommonOrderSongDialog a;

    public C655190PgA(CommonOrderSongDialog commonOrderSongDialog) {
        this.a = commonOrderSongDialog;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        boolean z;
        InterfaceC271390Ada interfaceC271390Ada = (InterfaceC271390Ada) this.a.h.getValue();
        if (interfaceC271390Ada != null) {
            interfaceC271390Ada.Vb1(((InterfaceC654820PfZ) ((ArrayList) this.a.d).get(i)).getFirstLevelTab().getValue(), UpdateTabType.DIRECT_CLICK);
        }
        Function3<Integer, List<? extends InterfaceC654820PfZ>, TabLayout, Unit> function3 = this.a.c.LIZIZ.LJ;
        Integer numValueOf = Integer.valueOf(i);
        CommonOrderSongDialog commonOrderSongDialog = this.a;
        function3.invoke(numValueOf, commonOrderSongDialog.d, commonOrderSongDialog.o);
        Iterator it = ((ArrayList) this.a.d).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC654820PfZ interfaceC654820PfZ = (InterfaceC654820PfZ) next;
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            interfaceC654820PfZ.onFirstLevelTabSelectStateChange(z);
            i2 = i3;
        }
        Function3<Integer, HSImageView, List<? extends InterfaceC654820PfZ>, Unit> function32 = this.a.c.LIZIZ.LJFF;
        Integer numValueOf2 = Integer.valueOf(i);
        CommonOrderSongDialog commonOrderSongDialog2 = this.a;
        function32.invoke(numValueOf2, commonOrderSongDialog2.s, commonOrderSongDialog2.d);
    }
}
