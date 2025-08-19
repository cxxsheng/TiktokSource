package Y;

import X.C20916416mN;
import X.C20917216mV;
import X.C210017170i;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class AObjectS0S0720100_43 implements Function1 {
    public final int $t;
    public long j9;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public boolean z7;
    public boolean z8;

    public static final Object invoke$0(AObjectS0S0720100_43 aObjectS0S0720100_43, Object obj) {
        return DoublePKLaunchComponent.LJIIL((DoublePKLaunchComponent) aObjectS0S0720100_43.l0, aObjectS0S0720100_43.z7, (C20917216mV) aObjectS0S0720100_43.l1, (C20916416mN) aObjectS0S0720100_43.l2, (IBattleShellConfig) aObjectS0S0720100_43.l3, aObjectS0S0720100_43.j9, aObjectS0S0720100_43.z8, (ILinkMicBattleInviteMessage) aObjectS0S0720100_43.l4, (IClientAttachedInfo) aObjectS0S0720100_43.l5, (ICustomConfig) aObjectS0S0720100_43.l6, (C210017170i) obj);
    }

    public static final Object invoke$1(AObjectS0S0720100_43 aObjectS0S0720100_43, Object obj) {
        return DoublePKLaunchComponent.LJIILIIL((DoublePKLaunchComponent) aObjectS0S0720100_43.l0, aObjectS0S0720100_43.z7, (C20917216mV) aObjectS0S0720100_43.l1, (C20916416mN) aObjectS0S0720100_43.l2, (IBattleShellConfig) aObjectS0S0720100_43.l3, aObjectS0S0720100_43.j9, aObjectS0S0720100_43.z8, (ILinkMicBattleInviteMessage) aObjectS0S0720100_43.l4, (IClientAttachedInfo) aObjectS0S0720100_43.l5, (ICustomConfig) aObjectS0S0720100_43.l6, (C210017170i) obj);
    }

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

    public AObjectS0S0720100_43(DoublePKLaunchComponent doublePKLaunchComponent, boolean z, C20917216mV c20917216mV, C20916416mN c20916416mN, IBattleShellConfig iBattleShellConfig, long j, boolean z2, ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage, IClientAttachedInfo iClientAttachedInfo, ICustomConfig iCustomConfig, int i) {
        this.$t = i;
        this.l0 = doublePKLaunchComponent;
        this.z7 = z;
        this.l1 = c20917216mV;
        this.l2 = c20916416mN;
        this.l3 = iBattleShellConfig;
        this.j9 = j;
        this.z8 = z2;
        this.l4 = iLinkMicBattleInviteMessage;
        this.l5 = iClientAttachedInfo;
        this.l6 = iCustomConfig;
    }
}
