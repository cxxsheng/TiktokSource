package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r43, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578280r43 implements InterfaceC1589690rMS {
    public static final C1578280r43 LIZ = new C1578280r43();
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static float LJIIJJI;
    public static long LJIIL;
    public static long LJIILIIL;
    public static long LJIILJJIL;

    @Override // X.InterfaceC1589690rMS
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIIZZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIZ(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJJI(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILL(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILLIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIL() {
        LJ = System.nanoTime();
    }

    public static void LJIJJ() {
        LIZIZ = 0L;
        LIZJ = 0L;
        LIZLLL = 0L;
        LJ = 0L;
        LJFF = 0L;
        LJI = 0L;
        LJII = 0L;
        LJIIIIZZ = 0L;
        LJIIIZ = 0L;
        LJIIJ = 0L;
        LJIIJJI = 0.0f;
        LJIIL = 0L;
        LJIILIIL = 0L;
        LJIILJJIL = 0L;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJFF() {
        LJFF += System.nanoTime() - LJ;
        LJI++;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        LIZJ += System.nanoTime() - LIZIZ;
        LIZLLL++;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJII(AbstractC1587520rIx<?> abstractC1587520rIx) {
        LIZIZ = System.nanoTime();
        if (abstractC1587520rIx != null && !abstractC1587520rIx.LJJ) {
            abstractC1587520rIx.LJJ = true;
            if (abstractC1587520rIx.LJIL >= abstractC1587520rIx.LJIJJ) {
                LJIILIIL += ((System.nanoTime() - abstractC1587520rIx.LJIL) + abstractC1587520rIx.LJIJJ) - abstractC1587520rIx.LJIJI;
                LJIILJJIL++;
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJI(IWidget iWidget, String str) {
        C1578290r44.LIZIZ(iWidget, str);
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILJJIL(IWidget widget, IRoom room, C1578230r3y c1578230r3y) {
        float f;
        float f2;
        float f3;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long j = LIZJ;
        long j2 = LIZLLL;
        float f4 = 0.0f;
        if (j2 == 0) {
            f = 0.0f;
        } else {
            f = j / j2;
        }
        linkedHashMap.put("vhbind", String.valueOf(f));
        linkedHashMap.put("vhbind_cnt", String.valueOf(LIZLLL));
        long j3 = LJFF;
        long j4 = LJI;
        if (j4 == 0) {
            f2 = 0.0f;
        } else {
            f2 = j3 / j4;
        }
        linkedHashMap.put("vhcreate", String.valueOf(f2));
        linkedHashMap.put("vhcreate_cnt", String.valueOf(LJI));
        long j5 = LJIIIIZZ;
        long j6 = LJIIIZ;
        if (j6 == 0) {
            f3 = 0.0f;
        } else {
            f3 = j5 / j6;
        }
        linkedHashMap.put("measure_time", String.valueOf(f3));
        linkedHashMap.put("measure_cnt", String.valueOf(LJIIIZ));
        linkedHashMap.put("layout_time", String.valueOf(LJIIJJI));
        linkedHashMap.put("layout_cnt", String.valueOf(LJIIL));
        long j7 = LJIILIIL;
        long j8 = LJIILJJIL;
        if (j8 != 0) {
            f4 = j7 / j8;
        }
        linkedHashMap.put("before_bind", String.valueOf(f4));
        linkedHashMap.put("before_bind_cnt", String.valueOf(LJIILJJIL));
        linkedHashMap.put("room_id", String.valueOf(room.getId()));
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        linkedHashMap.put("user_id", currentUserIdStr);
        MiddlewareLiveLogger.inst().sendLog("ttlive_publicscreen_performance", linkedHashMap, new Object[0]);
        LJIJJ();
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJI(TextMessageWidget widget, IRoom room, boolean z, boolean z2, InterfaceC1578220r3x publicScreenData) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(publicScreenData, "publicScreenData");
        C1578290r44.LIZ(widget, room, publicScreenData);
        LJIJJ();
    }
}
