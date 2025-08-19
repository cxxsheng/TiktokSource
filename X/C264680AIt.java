package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264680AIt {
    public static final /* synthetic */ C264680AIt LIZ = new C264680AIt();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    public static C21247817yj LIZ() {
        return LJII;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("ui_translation", 1, new C21247617yh("webcast.data.UITranslation"), new AObjectS15S0000000_5(337));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ui_feature_list", 2, new C1607280rop(C260330A2a.LIZJ), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("audio_chat_cycle", 10, new C21247617yh("webcast.data.AudioChatCycleUIInfo"), new AObjectS15S0000000_5(339));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("real_time_chorus", 11, new C21247617yh("webcast.data.RealTimeChorusUIInfo"), new AObjectS15S0000000_5(341));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("video_chat_dynamic_1v7", 12, new C21247617yh("webcast.data.VideoChatDynamic1V7Info"), new AObjectS15S0000000_5(343));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("cross_room_linkmic", 13, new C21247617yh("webcast.data.CrossRoomLinkmicUIInfo"), new AObjectS15S0000000_5(345));
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ClientUIInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ClientUIInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(ClientUIInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
