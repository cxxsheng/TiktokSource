package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.PublicAreaBadge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rI5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586980rI5 {
    @JvmStatic
    public static final void LIZIZ(List<RenderPiece> badgeList, C1586990rI6 c1586990rI6) {
        PublicAreaBadge badge;
        PublicAreaBadge badge2;
        IImageModel imageModel;
        IImageModel imageModel2;
        IImageModel imageModel3;
        Intrinsics.checkNotNullParameter(badgeList, "badgeList");
        for (RenderPiece renderPiece : badgeList) {
            ITextPieceImage imageValue = renderPiece.getImageValue();
            if (imageValue != null && (imageModel3 = imageValue.getImageModel()) != null && imageModel3.isAnimated()) {
                c1586990rI6.LIZ = true;
            }
            ITextPieceImage imageValue2 = renderPiece.getImageValue();
            if ((imageValue2 != null && (imageModel2 = imageValue2.getImageModel()) != null && imageModel2.getImageType() == 35) || ((badge = renderPiece.getBadge()) != null && badge.getBadgeType() == 9)) {
                c1586990rI6.LIZJ = true;
            }
            ITextPieceImage imageValue3 = renderPiece.getImageValue();
            if ((imageValue3 != null && (imageModel = imageValue3.getImageModel()) != null && imageModel.getImageType() == 34) || ((badge2 = renderPiece.getBadge()) != null && badge2.getBadgeType() == 8)) {
                c1586990rI6.LIZIZ = true;
            }
        }
    }

    @JvmStatic
    public static final void LIZ(C1586890rHw renderText, C1586990rI6 c1586990rI6) {
        boolean z;
        IBaseUser user;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        boolean zAreEqual = false;
        if (iRoomContextService != null && (roomDataContext2 = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext2.getRoom()) != null && (value = room.getValue()) != null && value.isMediaRoom()) {
            z = true;
        } else {
            z = false;
        }
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService2 != null && (roomDataContext = iRoomContextService2.getRoomDataContext(null, 0L)) != null) {
            zAreEqual = Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE);
        }
        ArrayList arrayList = new ArrayList();
        for (RenderPiece renderPiece : renderText.LIZ) {
            if (renderPiece.getType() == PieceType.USER.getPieceType()) {
                ITextPieceUser userValue = renderPiece.getUserValue();
                if (userValue != null) {
                    user = userValue.getUser();
                } else {
                    user = null;
                }
                List<RenderPiece> listLJ = C1596180rWv.LJ(user, z, zAreEqual);
                if (!listLJ.isEmpty()) {
                    LIZIZ(listLJ, c1586990rI6);
                    renderPiece.setBindUserBadgePieceList(listLJ);
                    arrayList.addAll(listLJ);
                }
            }
            arrayList.add(renderPiece);
        }
        renderText.LIZ.clear();
        renderText.LIZJ(arrayList);
    }
}
