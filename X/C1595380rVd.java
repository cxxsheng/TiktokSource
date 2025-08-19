package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinWidget;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger;
import com.bytedance.android.livesdk.interactivity.pin.ui.HighlightViewPager;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595380rVd implements ViewPager.OnPageChangeListener {
    public boolean a;
    public final /* synthetic */ PinWidget b;
    public final /* synthetic */ HighlightViewPager c;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                this.a = true;
                return;
            }
            return;
        }
        this.a = false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        String str;
        PinType pinTypeLJIILIIL;
        Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(this.b.f, i);
        if (pair == null) {
            return;
        }
        InterfaceC1595330rVY interfaceC1595330rVY = (InterfaceC1595330rVY) pair.getSecond();
        HighlightItem highlightItem = (HighlightItem) pair.getFirst();
        int contentHeight = interfaceC1595330rVY.getContentHeight();
        if (contentHeight == 0) {
            interfaceC1595330rVY.getView().measure(0, 0);
            contentHeight = interfaceC1595330rVY.getView().getMeasuredHeight();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get page content error, measureHeight = ");
            sb.append(contentHeight);
            C267290ASu.LIZ(StringBuilderCache.release(sb));
        }
        int iMax = Math.max(interfaceC1595330rVY.getMinHeight(), contentHeight);
        C04B2 c04b2 = this.b.g;
        c04b2.LIZLLL = iMax;
        c04b2.invalidateSelf();
        this.c.setContentHeight(iMax);
        Iterator it = ((ArrayList) this.b.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC1595610rW0) it.next()).onPageSelected();
        }
        String strLIZ = this.b.b.LIZ(highlightItem);
        boolean zLJFF = this.b.b.LJFF(highlightItem);
        if (!Intrinsics.areEqual(strLIZ, this.b.k) || !Intrinsics.areEqual(Boolean.valueOf(zLJFF), this.b.l)) {
            interfaceC1595330rVY.LIZIZ(highlightItem);
            if (this.a) {
                str = "user";
            } else {
                str = "auto";
            }
            PinWidget pinWidget = this.b;
            InterfaceC1595400rVf interfaceC1595400rVfLJI = pinWidget.b.LJI(highlightItem);
            if (interfaceC1595400rVfLJI != null) {
                pinTypeLJIILIIL = interfaceC1595400rVfLJI.LJIILIIL();
            } else {
                pinTypeLJIILIIL = null;
            }
            PinContainerAppLogger pinContainerAppLogger = PinContainerAppLogger.LIZ;
            List<InterfaceC1595350rVa> listLJIIIIZZ = pinWidget.b.LJIIIIZZ(pinTypeLJIILIIL);
            pinContainerAppLogger.getClass();
            PinContainerAppLogger.LJI(pinTypeLJIILIIL, str, listLJIIIIZZ, highlightItem);
        }
        PinWidget pinWidget2 = this.b;
        pinWidget2.k = strLIZ;
        pinWidget2.l = Boolean.valueOf(zLJFF);
    }

    public C1595380rVd(PinWidget pinWidget, HighlightViewPager highlightViewPager) {
        this.b = pinWidget;
        this.c = highlightViewPager;
    }
}
