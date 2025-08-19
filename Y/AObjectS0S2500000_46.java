package Y;

import X.C0MFC;
import X.C1314050kBs;
import X.C1BIY;
import X.C1BIZ;
import X.InterfaceC1665400tKZ;
import android.view.View;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class AObjectS0S2500000_46 implements Observer {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS0S2500000_46 aObjectS0S2500000_46, Object obj) {
        final int[] iArr = (int[]) obj;
        System.currentTimeMillis();
        if (iArr == null) {
            C1BIY value = ((C2OtherEntranceViewModel) aObjectS0S2500000_46.l2).a.getValue();
            C1BIZ c1biz = C1BIZ.LIZ;
            if (!Intrinsics.areEqual(value, c1biz)) {
                ((C2OtherEntranceViewModel) aObjectS0S2500000_46.l2).a.setValue(c1biz);
                Function0 function0 = (Function0) aObjectS0S2500000_46.l3;
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) aObjectS0S2500000_46.l4;
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            }
            return;
        }
        final XTabContainerCustomViewPager xTabContainerCustomViewPager = (XTabContainerCustomViewPager) aObjectS0S2500000_46.l5;
        if (xTabContainerCustomViewPager == null) {
            return;
        }
        final C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) aObjectS0S2500000_46.l2;
        final InterfaceC1665400tKZ interfaceC1665400tKZ = (InterfaceC1665400tKZ) aObjectS0S2500000_46.l6;
        final Function0 function03 = (Function0) aObjectS0S2500000_46.l3;
        final String str = aObjectS0S2500000_46.s0;
        final String str2 = aObjectS0S2500000_46.s1;
        final Function0 function04 = (Function0) aObjectS0S2500000_46.l4;
        TimonTransmit.android_view_View_post(xTabContainerCustomViewPager, new Runnable() { // from class: X.1BIi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c2OtherEntranceViewModel.gl1(interfaceC1665400tKZ, iArr, function03, xTabContainerCustomViewPager, str, str2, function04);
            }
        });
    }

    public static final void onChanged$1(AObjectS0S2500000_46 aObjectS0S2500000_46, Object obj) {
        int[] iArrLIZ;
        C0MFC c0mfc = (C0MFC) obj;
        if (c0mfc == null) {
            C1BIY value = ((C2OtherEntranceViewModel) aObjectS0S2500000_46.l2).a.getValue();
            C1BIZ c1biz = C1BIZ.LIZ;
            if (!Intrinsics.areEqual(value, c1biz)) {
                ((C2OtherEntranceViewModel) aObjectS0S2500000_46.l2).a.setValue(c1biz);
                Function0 function0 = (Function0) aObjectS0S2500000_46.l3;
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) aObjectS0S2500000_46.l4;
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            }
            return;
        }
        Iterator it = ((ArrayList) ((C2OtherEntranceViewModel) aObjectS0S2500000_46.l2).k).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        Function0 function03 = (Function0) aObjectS0S2500000_46.l3;
        if (function03 != null) {
            function03.invoke();
        }
        View viewLIZIZ = C2TabChangeHelper.LIZIZ((InterfaceC1665400tKZ) aObjectS0S2500000_46.l5);
        C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) aObjectS0S2500000_46.l2;
        XTabContainerCustomViewPager xTabContainerCustomViewPager = (XTabContainerCustomViewPager) aObjectS0S2500000_46.l6;
        String str = aObjectS0S2500000_46.s0;
        String str2 = aObjectS0S2500000_46.s1;
        ((InterfaceC1665400tKZ) aObjectS0S2500000_46.l5).getCurrentItem();
        int[] iArr = c0mfc.LIZIZ;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        if (viewLIZIZ != null) {
            iArrLIZ = C1314050kBs.LIZ(viewLIZIZ);
        } else {
            iArrLIZ = null;
        }
        if (CommonUtilsKt.LJIILJJIL(Boolean.valueOf(c2OtherEntranceViewModel.ol1("homepage_hot", xTabContainerCustomViewPager, str, str2, iArrCopyOf, iArrLIZ, null, null, true, false)))) {
            ((C2OtherEntranceViewModel) aObjectS0S2500000_46.l2).a.setValue(C1BIZ.LIZ);
            Function0 function04 = (Function0) aObjectS0S2500000_46.l3;
            if (function04 != null) {
                function04.invoke();
            }
            Function0 function05 = (Function0) aObjectS0S2500000_46.l4;
            if (function05 == null) {
                return;
            }
            function05.invoke();
            return;
        }
        ((C2OtherEntranceViewModel) aObjectS0S2500000_46.l2).b.setValue(Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS0S2500000_46(C2OtherEntranceViewModel c2OtherEntranceViewModel, C2OtherEntranceViewModel c2OtherEntranceViewModel2, Function0<Unit> function0, Function0<Unit> function02, InterfaceC1665400tKZ interfaceC1665400tKZ, XTabContainerCustomViewPager xTabContainerCustomViewPager, String str, String str2) {
        this.$t = str2;
        this.l2 = c2OtherEntranceViewModel;
        this.l3 = c2OtherEntranceViewModel2;
        this.l4 = function0;
        this.l5 = function02;
        this.l6 = interfaceC1665400tKZ;
        this.s0 = xTabContainerCustomViewPager;
        this.s1 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0003: IPUT (r4 I:java.lang.Object), (r0 I:Y.AObjectS0S2500000_46) (LINE:151191555) Y.AObjectS0S2500000_46.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r1v0, types: [Y.AObjectS0S2500000_46, java.lang.Object] */
    public AObjectS0S2500000_46(long j, long j2, C2OtherEntranceViewModel c2OtherEntranceViewModel, Function0<Unit> function0, Function0<Unit> function02, XTabContainerCustomViewPager xTabContainerCustomViewPager, InterfaceC1665400tKZ interfaceC1665400tKZ, String str, String str2) {
        Object obj;
        obj.$t = str2;
        obj.l2 = obj;
        obj.l3 = c2OtherEntranceViewModel;
        obj.l4 = function0;
        obj.l5 = function02;
        obj.l6 = xTabContainerCustomViewPager;
        obj.s0 = interfaceC1665400tKZ;
        obj.s1 = str;
        ?? obj2 = new Object();
    }
}
