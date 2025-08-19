package X;

import com.bytedance.android.ec.window.base.common.headlive.WindowV3LiveRoomVO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601060Nb3 {
    /* JADX WARN: Multi-variable type inference failed */
    public static WindowV3LiveRoomVO LIZ(C601050Nb2 dto) {
        C601080Nb5 c601080Nb5;
        Intrinsics.checkNotNullParameter(dto, "dto");
        WindowV3LiveRoomVO windowV3LiveRoomVO = new WindowV3LiveRoomVO();
        windowV3LiveRoomVO.setRoomId(dto.LJIIIIZZ());
        windowV3LiveRoomVO.setTitle(dto.LJIIJ());
        windowV3LiveRoomVO.setCover(dto.LIZIZ());
        windowV3LiveRoomVO.setStreamData(dto.LJIIIZ());
        windowV3LiveRoomVO.setEnterUrl(dto.LIZJ());
        windowV3LiveRoomVO.setAnchorId(dto.LIZ());
        windowV3LiveRoomVO.setPopUrl(dto.LJII());
        C601070Nb4 c601070Nb4 = null;
        if (dto.LJ() != null) {
            c601080Nb5 = new Object() { // from class: X.0Nb5
                public static final /* synthetic */ int LIZ = 0;
            };
        } else {
            c601080Nb5 = null;
        }
        windowV3LiveRoomVO.setLiveGift(c601080Nb5);
        C601040Nb1 c601040Nb1LJFF = dto.LJFF();
        if (c601040Nb1LJFF != null) {
            c601070Nb4 = new C601070Nb4();
            c601070Nb4.LIZ = c601040Nb1LJFF.LIZIZ();
            Integer numLIZ = c601040Nb1LJFF.LIZ();
            if (numLIZ != null) {
                numLIZ.intValue();
            }
        }
        windowV3LiveRoomVO.setLiveProduct(c601070Nb4);
        windowV3LiveRoomVO.setLiveType(dto.LJI());
        windowV3LiveRoomVO.setHasLiveTab(dto.LIZLLL());
        return windowV3LiveRoomVO;
    }
}
