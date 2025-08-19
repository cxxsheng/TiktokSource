package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0siJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641680siJ {
    public boolean LIZJ;
    public final boolean LIZLLL;
    public final ConcurrentHashMap<Long, Integer> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Long, List<C1641670siI>> LIZIZ = new ConcurrentHashMap<>();
    public final C1641690siK LJ = new AbstractC1639400sed() { // from class: X.0siK
        @Override // X.AbstractC1639400sed
        public final void LIZ() {
            this.LIZ.LIZJ = false;
        }

        @Override // X.AbstractC1639400sed
        public final void LIZIZ(List<IGiftPage> list) {
            C1641680siJ c1641680siJ = this.LIZ;
            c1641680siJ.LIZJ = false;
            c1641680siJ.LIZ();
        }
    };

    public final void LIZ() {
        IRoom room;
        String secUid;
        long j;
        int roomLayout;
        if (this.LIZJ) {
            return;
        }
        Iterator<Map.Entry<Long, Integer>> it = this.LIZ.entrySet().iterator();
        while (true) {
            room = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Long, Integer> next = it.next();
            if (next.getValue().intValue() >= ((Number) C1646440spz.LIZLLL.getValue(null, C1646440spz.LIZ[2])).intValue()) {
                for (C1641670siI c1641670siI : LIZIZ(next.getKey().longValue())) {
                    IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(c1641670siI.LIZ, null);
                    if (iGiftLJIIIIZZ == null) {
                        c1641670siI.LIZJ.LIZ(c1641670siI.LIZ);
                        boolean z = C1641790siU.LIZ;
                        boolean z2 = this.LIZLLL;
                        long j2 = c1641670siI.LIZ;
                        long j3 = c1641670siI.LIZIZ;
                        String strLIZ = C1640780sgr.LIZ("ttlive_gift_find_more_error");
                        C1640980shB c1640980shB = new C1640980shB();
                        c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
                        new C406200FpX(c1640980shB.LIZ).LIZ("is_anchor", Boolean.valueOf(z2));
                        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZIZ);
                        c406200FpX.LIZ("gift_id", Long.valueOf(j2));
                        c406200FpX.LIZ("room_id", Long.valueOf(j3));
                        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                        C1641780siT c1641780siT = c1640980shB.LIZLLL;
                        interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
                    } else {
                        c1641670siI.LIZJ.LIZIZ(iGiftLJIIIIZZ);
                    }
                }
                this.LIZIZ.remove(next.getKey());
                this.LIZ.remove(next.getKey());
            }
        }
        Iterator<Map.Entry<Long, List<C1641670siI>>> it2 = this.LIZIZ.entrySet().iterator();
        while (it2.hasNext()) {
            Iterator<C1641670siI> it3 = it2.next().getValue().iterator();
            while (it3.hasNext()) {
                C1641670siI next2 = it3.next();
                IGift iGiftLJIIIIZZ2 = GiftManagerKt.LJIIIIZZ(next2.LIZ, null);
                if (iGiftLJIIIIZZ2 != null) {
                    next2.LIZJ.LIZIZ(iGiftLJIIIIZZ2);
                    it3.remove();
                }
            }
        }
        for (Map.Entry<Long, Integer> entry : this.LIZ.entrySet()) {
            int iIntValue = entry.getValue().intValue();
            if (iIntValue < ((Number) C1646440spz.LIZLLL.getValue(null, C1646440spz.LIZ[2])).intValue()) {
                long jLongValue = entry.getKey().longValue();
                entry.setValue(Integer.valueOf(iIntValue + 1));
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                if (interfaceC1642330sjM != null) {
                    IRoom room2 = interfaceC1642330sjM.k6();
                    String secUid2 = "";
                    if (room2 == null || room2.getOwner() == null) {
                        secUid = "";
                    } else {
                        secUid = room2.getOwner().getSecUid();
                    }
                    long id = 0;
                    if (LIZIZ(jLongValue) != null && !LIZIZ(jLongValue).isEmpty()) {
                        j = LIZIZ(jLongValue).get(0).LIZ;
                    } else {
                        j = 0;
                    }
                    C1641690siK c1641690siK = this.LJ;
                    boolean z3 = this.LIZLLL;
                    GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
                    if (!GiftUtilsKt.LJIJJLI()) {
                        GiftManagerKt.LIZ.getClass();
                        InterfaceC1642330sjM interfaceC1642330sjMLJIJJLI = GiftManagerKt.LJIJJLI();
                        if (interfaceC1642330sjMLJIJJLI != null && (room = interfaceC1642330sjMLJIJJLI.k6()) != null && room.getOwner() != null) {
                            IBaseUser owner = room.getOwner();
                            Intrinsics.checkNotNull(owner);
                            secUid2 = owner.getSecUid();
                        }
                        if (room != null) {
                            id = room.getId();
                        }
                        if (id == jLongValue && room != null) {
                            roomLayout = room.getRoomLayout();
                        } else {
                            roomLayout = 0;
                        }
                        GiftListRepo.LJIIIIZZ(c1641690siK, jLongValue, 4, z3, secUid2, j, roomLayout);
                    } else {
                        GiftManagerKt.LIZ.getClass();
                        GiftManagerKt.LJJIJL(c1641690siK, jLongValue, jLongValue, 1, 4, z3, secUid, secUid, null, j);
                    }
                    this.LIZJ = true;
                    return;
                }
            }
        }
    }

    public final List<C1641670siI> LIZIZ(long j) {
        return this.LIZIZ.get(Long.valueOf(j));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0siK] */
    public C1641680siJ(boolean z) {
        this.LIZLLL = z;
    }
}
