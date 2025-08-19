package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleStateTransitionResponseFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09kF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2500409kF {
    public static final /* synthetic */ C2500409kF LIZ = new C2500409kF();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    public static C21247817yj LIZ() {
        return LIZJ;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("state_info", 1, new C21247617yh("webcast.im.BattleStateSyncMessage"), new AObjectS15S0000000_5(836));
        LIZIZ = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleStateTransitionResponseFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.BattleStateTransitionResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IBattleStateTransitionResponseFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
