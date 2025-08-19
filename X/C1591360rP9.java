package X;

import com.bytedance.android.livesdk.interactivity.api.entity.PSMessagePriority;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSMessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0rP9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591360rP9 {
    public long LIZ;
    public IRoom LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final Map<String, C1591390rPC> LJIIIZ = new LinkedHashMap();
    public final Map<PSMessagePriority, C1591400rPD> LJIIJ;
    public final C1591390rPC LJIIJJI;

    public C1591360rP9() {
        EnumMap enumMap = new EnumMap(PSMessagePriority.class);
        for (PSMessagePriority pSMessagePriority : PSMessagePriority.values()) {
            enumMap.put((EnumMap) pSMessagePriority, (PSMessagePriority) new C1591400rPD(pSMessagePriority));
        }
        this.LJIIJ = enumMap;
        this.LJIIJJI = new C1591390rPC(PSMessageType.OTHER);
        C1591390rPC c1591390rPC = new C1591390rPC(PSMessageType.CHAT);
        C1591390rPC c1591390rPC2 = new C1591390rPC(PSMessageType.GIFT);
        C1591390rPC c1591390rPC3 = new C1591390rPC(PSMessageType.SYSTEM);
        this.LJIIIZ.put("WebcastChatMessage", c1591390rPC);
        this.LJIIIZ.put("WebcastScreenChatMessage", c1591390rPC);
        this.LJIIIZ.put("WebcastGiftMessage", c1591390rPC2);
        this.LJIIIZ.put("GiftGroupMessage", c1591390rPC2);
        this.LJIIIZ.put("WebcastRoomMessage", c1591390rPC3);
        this.LJIIIZ.put("WebcastControlMessage", c1591390rPC3);
        this.LJIIIZ.put("WebcastMemberMessage", c1591390rPC3);
    }
}
