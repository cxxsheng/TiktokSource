package Y;

import X.C0Q6H;
import X.C20900316jm;
import X.C20922916nQ;
import X.C20923116nS;
import X.C20939816q9;
import X.C210017170i;
import X.InterfaceC20912116lg;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.link.biz.component.MultiPKLauncherComponent;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class AObjectS1S0312000_43 implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$0(AObjectS1S0312000_43 aObjectS1S0312000_43, Object obj) {
        PkAnchorLauncher pkAnchorLauncherZk1;
        MultiPKLauncherComponent multiPKLauncherComponent = (MultiPKLauncherComponent) aObjectS1S0312000_43.l0;
        ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage = (ILinkMicBattleInviteMessage) aObjectS1S0312000_43.l1;
        int i = aObjectS1S0312000_43.i4;
        int i2 = aObjectS1S0312000_43.i5;
        boolean z = aObjectS1S0312000_43.z3;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS1S0312000_43.l2;
        C210017170i c210017170i = (C210017170i) obj;
        Intrinsics.checkNotNullParameter(c210017170i, "<this>");
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(multiPKLauncherComponent);
        if (interfaceC20912116lgLJJL != null && (pkAnchorLauncherZk1 = interfaceC20912116lgLJJL.zk1()) != null) {
            Intrinsics.checkNotNullParameter(iLinkMicBattleInviteMessage, "<this>");
            pkAnchorLauncherZk1.LJFF(new C20923116nS(iLinkMicBattleInviteMessage.get_inviteUid(), i, i2));
        }
        multiPKLauncherComponent.LIZJ("no");
        multiPKLauncherComponent.LIZ("reject", iLinkMicBattleInviteMessage.getBattleConfigSetting(), z, (String) objectRef.element, C20939816q9.LIZ(iLinkMicBattleInviteMessage), C0Q6H.LIZ(iLinkMicBattleInviteMessage.getEventTrackingInfo()));
        c210017170i.LIZ.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$1(AObjectS1S0312000_43 aObjectS1S0312000_43, Object obj) {
        PkAnchorLauncher pkAnchorLauncherZk1;
        MultiPKLauncherComponent multiPKLauncherComponent = (MultiPKLauncherComponent) aObjectS1S0312000_43.l0;
        ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage = (ILinkMicBattleInviteMessage) aObjectS1S0312000_43.l1;
        int i = aObjectS1S0312000_43.i4;
        int i2 = aObjectS1S0312000_43.i5;
        boolean z = aObjectS1S0312000_43.z3;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS1S0312000_43.l2;
        C210017170i c210017170i = (C210017170i) obj;
        Intrinsics.checkNotNullParameter(c210017170i, "<this>");
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(multiPKLauncherComponent);
        if (interfaceC20912116lgLJJL != null && (pkAnchorLauncherZk1 = interfaceC20912116lgLJJL.zk1()) != null) {
            Intrinsics.checkNotNullParameter(iLinkMicBattleInviteMessage, "<this>");
            pkAnchorLauncherZk1.LJFF(new C20922916nQ(iLinkMicBattleInviteMessage.get_inviteUid(), i, i2));
        }
        multiPKLauncherComponent.LIZJ("yes");
        multiPKLauncherComponent.LIZ("accept", iLinkMicBattleInviteMessage.getBattleConfigSetting(), z, (String) objectRef.element, C20939816q9.LIZ(iLinkMicBattleInviteMessage), C0Q6H.LIZ(iLinkMicBattleInviteMessage.getEventTrackingInfo()));
        c210017170i.LIZ.invoke();
        return Unit.INSTANCE;
    }

    public AObjectS1S0312000_43(MultiPKLauncherComponent multiPKLauncherComponent, ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage, int i, int i2, boolean z, Ref.ObjectRef objectRef, int i3) {
        this.$t = i3;
        this.l0 = multiPKLauncherComponent;
        this.l1 = iLinkMicBattleInviteMessage;
        this.i4 = i;
        this.i5 = i2;
        this.z3 = z;
        this.l2 = objectRef;
    }
}
