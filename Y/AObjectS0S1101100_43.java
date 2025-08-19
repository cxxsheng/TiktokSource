package Y;

import X.C1442730nXQ;
import X.C20867316eS;
import X.C20884716hG;
import X.C20902916kC;
import X.C20912616ll;
import X.C20926516o0;
import X.C20929216oR;
import X.C20939316q4;
import X.C20952116s8;
import X.InterfaceC20901816k1;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS0S1101100_43 implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS0S1101100_43 aObjectS0S1101100_43, Object obj) {
        PkPrecisionMatchDataContext pkPrecisionMatchDataContext = (PkPrecisionMatchDataContext) aObjectS0S1101100_43.l1;
        long j = aObjectS0S1101100_43.j3;
        int i = aObjectS0S1101100_43.i2;
        String str = aObjectS0S1101100_43.s0;
        Throwable th = (Throwable) obj;
        C20952116s8 c20952116s8LLLLLLZ = pkPrecisionMatchDataContext.LLLLLLZ();
        if (c20952116s8LLLLLLZ != null) {
            c20952116s8LLLLLLZ.LIZ(2, j, i, str, 0L, th, "un_available");
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS0S1101100_43 aObjectS0S1101100_43, Object obj) {
        PkPrecisionMatchDataContext pkPrecisionMatchDataContext = (PkPrecisionMatchDataContext) aObjectS0S1101100_43.l1;
        long j = aObjectS0S1101100_43.j3;
        int i = aObjectS0S1101100_43.i2;
        String str = aObjectS0S1101100_43.s0;
        C20952116s8 c20952116s8LLLLLLZ = pkPrecisionMatchDataContext.LLLLLLZ();
        if (c20952116s8LLLLLLZ != null) {
            c20952116s8LLLLLLZ.LIZ(2, j, i, str, 0L, null, "un_available");
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS0S1101100_43 aObjectS0S1101100_43, Object obj) {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S1101100_43.l1;
        String str = aObjectS0S1101100_43.s0;
        int i = aObjectS0S1101100_43.i2;
        long j = aObjectS0S1101100_43.j3;
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            c20926516o0LJIJ.LJII(i, pkAnchorLauncher.LIZ.invoke().intValue(), C20867316eS.LIZ(j), str, null);
        }
        pkAnchorLauncher.LJIILL.setValue(C20929216oR.LIZ);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S1101100_43 aObjectS0S1101100_43, Object obj) {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S1101100_43.l1;
        String str = aObjectS0S1101100_43.s0;
        int i = aObjectS0S1101100_43.i2;
        long j = aObjectS0S1101100_43.j3;
        Throwable th = (Throwable) obj;
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            c20926516o0LJIJ.LJII(i, pkAnchorLauncher.LIZ.invoke().intValue(), C20867316eS.LIZ(j), str, th);
        }
        C1442730nXQ.LIZLLL(th);
        pkAnchorLauncher.LJIILL.setValue(C20929216oR.LIZ);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS0S1101100_43 aObjectS0S1101100_43, Object obj) {
        C20912616ll c20912616llD;
        PkDoubleAudienceDataContext pkDoubleAudienceDataContext = (PkDoubleAudienceDataContext) aObjectS0S1101100_43.l1;
        String str = aObjectS0S1101100_43.s0;
        int i = aObjectS0S1101100_43.i2;
        long j = aObjectS0S1101100_43.j3;
        Throwable th = (Throwable) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = pkDoubleAudienceDataContext.f;
        if (interfaceC20901816k1 != null && (c20912616llD = interfaceC20901816k1.D()) != null) {
            c20912616llD.LJIILJJIL(1, pkDoubleAudienceDataContext.b, null, str, "pkSeiCheck", th);
        }
        C20884716hG c20884716hGS2 = pkDoubleAudienceDataContext.S2();
        if (c20884716hGS2 != null) {
            c20884716hGS2.LIZIZ(i, C20867316eS.LIZ(j));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS0S1101100_43 aObjectS0S1101100_43, Object obj) {
        C20902916kC c20902916kCLJJIII;
        ApiException apiException;
        MultiEnterRoomTracer multiEnterRoomTracerB0;
        long j = aObjectS0S1101100_43.j3;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2 = (AnchorLinkUserCenterV2) aObjectS0S1101100_43.l1;
        String str = aObjectS0S1101100_43.s0;
        int i = aObjectS0S1101100_43.i2;
        Throwable th = (Throwable) obj;
        long jLIZ = C20867316eS.LIZ(j);
        InterfaceC20901816k1 interfaceC20901816k1 = anchorLinkUserCenterV2.LIZJ;
        if (interfaceC20901816k1 != null && (multiEnterRoomTracerB0 = interfaceC20901816k1.B0()) != null) {
            multiEnterRoomTracerB0.LIZIZ(jLIZ, str, anchorLinkUserCenterV2.LJIILLIIL);
        }
        C20939316q4 c20939316q4LJJIJIIJI = anchorLinkUserCenterV2.LJJIJIIJI();
        if (c20939316q4LJJIJIIJI != null) {
            c20939316q4LJJIJIIJI.LJJIIZ(7, anchorLinkUserCenterV2.LJJIIJZLJL(), jLIZ, str, th);
        }
        anchorLinkUserCenterV2.LJIILIIL = null;
        if ((Intrinsics.areEqual(str, "multi_anchor_link_widget_create") || Intrinsics.areEqual(str, "enter_room_preload")) && (c20902916kCLJJIII = anchorLinkUserCenterV2.LJJIII()) != null) {
            anchorLinkUserCenterV2.LJJIJ();
            if (c20902916kCLJJIII.LJFF() && (!(th instanceof ApiServerException) || (apiException = (ApiException) th) == null || apiException.getErrorCode() != 31001)) {
                anchorLinkUserCenterV2.LIZJ(i, "request_failed_retry");
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S1101100_43(long j, AnchorLinkUserCenterV2 anchorLinkUserCenterV2, int i) {
        this.$t = i;
        this.j3 = j;
        this.l1 = anchorLinkUserCenterV2;
        this.s0 = "enter_room_backup";
        this.i2 = 4;
    }

    public AObjectS0S1101100_43(Object obj, String str, int i, long j, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.s0 = str;
        this.i2 = i;
        this.j3 = j;
    }
}
