package X;

import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593660rSr implements InterfaceC1593330rSK {
    public static final C1593660rSr LIZIZ = new C1593660rSr();
    public static final float LIZJ = C1621630sBy.LIZIZ(130.0f);
    public static final float LIZLLL = C1621630sBy.LIZIZ(30.0f);
    public static final float LJ = C1621630sBy.LIZIZ(32.0f);
    public static final float LJFF;
    public static final float LJI;
    public static final float LJII;

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "MultiAnchorConnect";
    }

    static {
        C1593700rSv c1593700rSv = C1593700rSv.LIZIZ;
        LJFF = C1593700rSv.LIZJ;
        LJI = C1621630sBy.LIZIZ(160.0f);
        LJII = C1621630sBy.LIZIZ(126.0f);
    }

    @Override // X.InterfaceC1593330rSK
    public final boolean LIZJ(LiveRoomEnvStateHolder roomStatus) {
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (roomStatus.p && PadConfigUtils.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1593330rSK
    public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        float f;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (PadConfigUtils.LIZJ() && !roomStatus.LJIIJJI() && !OrientationUtils.LJIIL()) {
            int interactLayerHeight = uiContext.getInteractLayerHeight();
            int i3 = roomStatus.q;
            int i4 = roomStatus.r;
            if (i3 > 0) {
                RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
                if (roomAuthStatus != null && roomAuthStatus.enableGift && i4 < 3) {
                    f = LIZJ;
                } else {
                    f = LIZLLL;
                }
                float f2 = LJFF;
                int i5 = (int) f2;
                float f3 = ((interactLayerHeight - i3) - f) - i5;
                if (PadConfigUtils.LIZJ()) {
                    float f4 = LJII;
                    if (f3 < f4) {
                        f3 = f4;
                    }
                }
                TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pad height adjust, interactHeight is ");
                sb.append(interactLayerHeight);
                sb.append(", videoBottom is ");
                sb.append(i3);
                sb.append(", videoGap is ");
                sb.append(f);
                sb.append(", multiAnchorDefaultMargin is ");
                sb.append(f2);
                TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
                return new C1593310rSI((int) f3, i5, 12);
            }
        }
        if (PadConfigUtils.LIZJ() && !roomStatus.LJIIJJI() && OrientationUtils.LJIIL()) {
            return new C1593310rSI((int) (ScreenUtils.getScreenHeight() * 0.28f), (int) (LJ + LJFF), 12);
        }
        return new C1593310rSI((int) LJI, (int) LJFF, 12);
    }
}
