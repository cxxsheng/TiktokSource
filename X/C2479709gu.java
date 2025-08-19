package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessageExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2479709gu {
    public static final /* synthetic */ C2479709gu LIZ = new C2479709gu();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247817yj LJIIIIZZ;

    public static C21247817yj LIZ() {
        return LJIIIIZZ;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("interaction_score_action", 6, c260330A2a, null);
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("start_time", 5, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("interaction_score_status", 3, c260330A2a, null);
        LIZLLL = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 7, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("channel_id", 4, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("game_extra", 8, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("anchor_infos", 2, new C1607300ror(c0a2z, new C21247617yh("webcast.im.ProfitInteractionScoreAnchorInfo")), new AObjectS15S0000000_5(739));
        LJII = c21247917yk7;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IProfitInteractionScoreMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ProfitInteractionScoreMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IProfitInteractionScoreMessageBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        LJIIIIZZ = new C21247817yj(IProfitInteractionScoreMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
