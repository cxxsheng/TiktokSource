package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoomAuthStatusExtensionImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AC8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC8 {
    public static final /* synthetic */ C0AC8 LIZ = new C0AC8();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247817yj LJIIIZ;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("WordAssociation", 82, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("EmojiOutside", 58, c0a2z, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ChatReply", 116, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ChatMention", 117, c0a2z, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("AudioChatTotext", 89, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("AudioChat", 23, c0a2z, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("FixedChat", 103, c0a2z, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("MyLiveEntrance", NitaOptAB.OPEN_ALL, c0a2z, null);
        LJIIIIZZ = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk7, c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ICommunityRoomAuthStatusExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomAuthStatus");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IRoomAuthStatus.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        LJIIIZ = new C21247817yj(ICommunityRoomAuthStatusExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
