package Y;

import X.C1419670mwE;
import X.C20523815Cn;
import X.C20901916k2;
import X.C20913216lr;
import X.C20921316nA;
import X.C20926316ny;
import X.C20936116pY;
import X.C20982016wx;
import X.C210017170i;
import X.C210241178y;
import X.C21130617fp;
import X.C21132017g3;
import X.C21132917gC;
import X.C21223317um;
import X.InterfaceC21132617g9;
import android.view.View;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.LiveDialogButtonKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS23S2100000_43 implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS23S2100000_43 aObjectS23S2100000_43, Object obj) {
        C210241178y c210241178y = (C210241178y) aObjectS23S2100000_43.l2;
        String str = aObjectS23S2100000_43.s0;
        String str2 = aObjectS23S2100000_43.s1;
        c210241178y.LIZLLL = false;
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJJIII(str, str2, false);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS23S2100000_43 aObjectS23S2100000_43, Object obj) {
        Object obj2 = aObjectS23S2100000_43.l2;
        String str = aObjectS23S2100000_43.s0;
        String str2 = aObjectS23S2100000_43.s1;
        Throwable th = (Throwable) obj;
        C21130617fp c21130617fp = (C21130617fp) obj2;
        View view = c21130617fp.LIZIZ;
        String str3 = c21130617fp.LIZJ;
        String str4 = c21130617fp.LIZLLL;
        Intrinsics.checkNotNull(th);
        C21132017g3.LIZ(view, str3, str4, str, str2, th);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS23S2100000_43 aObjectS23S2100000_43, Object obj) {
        UnexpectedFrameMonitor unexpectedFrameMonitor = (UnexpectedFrameMonitor) aObjectS23S2100000_43.l2;
        String str = aObjectS23S2100000_43.s0;
        String str2 = aObjectS23S2100000_43.s1;
        if (C20982016wx.LIZJ()) {
            unexpectedFrameMonitor.LJIIL(1, str, str2);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS23S2100000_43 aObjectS23S2100000_43, Object obj) {
        UnexpectedFrameMonitor unexpectedFrameMonitor = (UnexpectedFrameMonitor) aObjectS23S2100000_43.l2;
        String str = aObjectS23S2100000_43.s0;
        String str2 = aObjectS23S2100000_43.s1;
        if (C20982016wx.LIZJ()) {
            unexpectedFrameMonitor.LJIIL(2, str, str2);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS23S2100000_43 aObjectS23S2100000_43, Object obj) {
        C210241178y c210241178y = (C210241178y) aObjectS23S2100000_43.l2;
        String str = aObjectS23S2100000_43.s0;
        String str2 = aObjectS23S2100000_43.s1;
        c210241178y.LIZLLL = false;
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJJIII(str, str2, true);
        }
        C20921316nA c20921316nALJIL2 = C20901916k2.LJIL();
        if (c20921316nALJIL2 != null) {
            c20921316nALJIL2.LJJ(str, str2, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS23S2100000_43 aObjectS23S2100000_43, Object obj) {
        C20913216lr c20913216lr = (C20913216lr) aObjectS23S2100000_43.l2;
        String str = aObjectS23S2100000_43.s0;
        String str2 = aObjectS23S2100000_43.s1;
        C20523815Cn showLiveDialog = (C20523815Cn) obj;
        Intrinsics.checkNotNullParameter(showLiveDialog, "$this$showLiveDialog");
        showLiveDialog.LIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11ae07, new Object[0]);
        LiveDialogButtonKey buttonKey = LiveDialogButtonKey.HORIZONTAL_1;
        String buttonString = C1419670mwE.LIZIZ(R.string.__res_0x7f11920e, new Object[0]);
        AObjectS23S2100000_43 aObjectS23S2100000_432 = new AObjectS23S2100000_43(c20913216lr, str, str2, 1);
        Intrinsics.checkNotNullParameter(buttonKey, "buttonKey");
        Intrinsics.checkNotNullParameter(buttonString, "buttonString");
        showLiveDialog.LIZ.put(buttonKey, new Pair<>(buttonString, aObjectS23S2100000_432));
        LiveDialogButtonKey buttonKey2 = LiveDialogButtonKey.HORIZONTAL_2;
        String buttonString2 = C1419670mwE.LIZIZ(R.string.__res_0x7f11921e, new Object[0]);
        AObjectS134S0000000_43 aObjectS134S0000000_43 = new AObjectS134S0000000_43(138);
        Intrinsics.checkNotNullParameter(buttonKey2, "buttonKey");
        Intrinsics.checkNotNullParameter(buttonString2, "buttonString");
        showLiveDialog.LIZ.put(buttonKey2, new Pair<>(buttonString2, aObjectS134S0000000_43));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS23S2100000_43 aObjectS23S2100000_43, Object obj) {
        C20913216lr c20913216lr = (C20913216lr) aObjectS23S2100000_43.l2;
        String str = aObjectS23S2100000_43.s0;
        String requestSource = aObjectS23S2100000_43.s1;
        C210017170i setButton = (C210017170i) obj;
        Intrinsics.checkNotNullParameter(setButton, "$this$setButton");
        C20926316ny c20926316nyLIZJ = c20913216lr.b.LIZJ(str, null);
        if (c20926316nyLIZJ != null) {
            Intrinsics.checkNotNullParameter(requestSource, "requestSource");
            C20936116pY c20936116pY = c20926316nyLIZJ.LJII;
            c20936116pY.getClass();
            if (!Intrinsics.areEqual(Boolean.FALSE, c20936116pY.LIZLLL.getValue())) {
                c20936116pY.LIZIZ.getCommonService().LJ(c20936116pY.LIZ, requestSource, new AObjectS46S0000000_43(3), new AObjectS332S0100000_43(c20936116pY, 11));
                c20936116pY.LIZIZ.c2().LJJIII(c20936116pY.LIZ, "shortcut_button", false);
            }
        }
        setButton.LIZ.invoke();
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS23S2100000_43 aObjectS23S2100000_43, Object obj) {
        InterfaceC21132617g9 interfaceC21132617g9 = (InterfaceC21132617g9) aObjectS23S2100000_43.l2;
        String str = aObjectS23S2100000_43.s0;
        String str2 = aObjectS23S2100000_43.s1;
        C21132917gC c21132917gC = (C21132917gC) obj;
        interfaceC21132617g9.LIZJ(c21132917gC.LIZ, c21132917gC.LIZIZ);
        interfaceC21132617g9.flush();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write ");
        sb.append(c21132917gC.LIZIZ.name());
        sb.append(" success ");
        sb.append(str);
        sb.append(", methodId: ");
        sb.append(str2);
        C21223317um.LIZLLL("RevenueJsMethodServer", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public AObjectS23S2100000_43(C20913216lr c20913216lr, String str, int i) {
        this.$t = i;
        this.l2 = c20913216lr;
        this.s0 = str;
        this.s1 = "connection_manage_setting";
    }

    public AObjectS23S2100000_43(C210241178y c210241178y, String str, int i) {
        this.$t = i;
        this.l2 = c210241178y;
        this.s0 = str;
        this.s1 = "connection_manage_setting";
    }

    public AObjectS23S2100000_43(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
