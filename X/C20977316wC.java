package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.link.core.layoutstatus.AnchorPositionSnapShot;
import com.bytedance.android.live.revlink.link.core.layoutstatus.ForwardControlSnapShot;
import com.bytedance.android.live.revlink.link.core.layoutstatus.MinFramesSnapShot;
import com.bytedance.android.live.revlink.link.core.layoutstatus.ValidStreamsSnapShot;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20977316wC {
    public C20977416wD LIZ;
    public final C20978116wK LIZIZ;
    public final C20977816wH LIZJ;
    public final ValidStreamsSnapShot LIZLLL;
    public final ForwardControlSnapShot LJ;
    public final AnchorPositionSnapShot LJFF;
    public final C20951816s5 LJI;
    public final MinFramesSnapShot LJII;
    public final List<InterfaceC20978916wS<? extends Object>> LJIIIIZZ;
    public AbstractC20975316vs LJIIIZ;

    /* JADX WARN: Removed duplicated region for block: B:121:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(kotlin.jvm.functions.Function1<? super X.C20977416wD, kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20977316wC.LIZ(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    public C20977316wC(C17F4 dynamicLayoutClient, InterfaceC20873116fO rtcDataContext, AnchorLinkUserCenterV2 anchorLinkUserCenter, C20974716vm context, Function0<Unit> requestLayout) {
        Intrinsics.checkNotNullParameter(dynamicLayoutClient, "dynamicLayoutClient");
        Intrinsics.checkNotNullParameter(rtcDataContext, "rtcDataContext");
        Intrinsics.checkNotNullParameter(anchorLinkUserCenter, "anchorLinkUserCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestLayout, "requestLayout");
        C20978116wK c20978116wK = new C20978116wK(requestLayout, new AObjectS521S0100000_43(this, 228));
        this.LIZIZ = c20978116wK;
        C20977816wH c20977816wH = new C20977816wH(dynamicLayoutClient, c20978116wK);
        this.LIZJ = c20977816wH;
        ValidStreamsSnapShot validStreamsSnapShot = new ValidStreamsSnapShot(rtcDataContext, c20978116wK);
        this.LIZLLL = validStreamsSnapShot;
        ForwardControlSnapShot forwardControlSnapShot = new ForwardControlSnapShot(rtcDataContext, c20978116wK, context);
        this.LJ = forwardControlSnapShot;
        AnchorPositionSnapShot anchorPositionSnapShot = new AnchorPositionSnapShot(anchorLinkUserCenter, c20978116wK, context);
        this.LJFF = anchorPositionSnapShot;
        C20951816s5 c20951816s5 = new C20951816s5(rtcDataContext, context);
        this.LJI = c20951816s5;
        MinFramesSnapShot minFramesSnapShot = new MinFramesSnapShot(context, c20978116wK);
        this.LJII = minFramesSnapShot;
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20978916wS[]{c20977816wH, validStreamsSnapShot, forwardControlSnapShot, anchorPositionSnapShot, c20951816s5, minFramesSnapShot});
        this.LJIIIZ = C20907916l0.LIZ(context);
    }
}
