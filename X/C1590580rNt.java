package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0rNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590580rNt {
    public long LIZ;
    public IRoom LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public int LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public final Map<String, C1590590rNu> LJIJJ;

    public C1590580rNt() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJIJJ = linkedHashMap;
        C1590590rNu c1590590rNu = new C1590590rNu("message_chat");
        C1590590rNu c1590590rNu2 = new C1590590rNu("message_gift");
        C1590590rNu c1590590rNu3 = new C1590590rNu("message_system");
        linkedHashMap.put("WebcastChatMessage", c1590590rNu);
        linkedHashMap.put("WebcastScreenChatMessage", c1590590rNu);
        linkedHashMap.put("WebcastGiftMessage", c1590590rNu2);
        linkedHashMap.put("GiftGroupMessage", c1590590rNu2);
        linkedHashMap.put("WebcastRoomMessage", c1590590rNu3);
        linkedHashMap.put("WebcastControlMessage", c1590590rNu3);
    }
}
