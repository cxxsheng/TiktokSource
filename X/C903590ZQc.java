package X;

import android.graphics.Rect;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IClip;
import com.bytedance.android.livesdkapi.depend.model.live.IExtension;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903590ZQc {
    public final AbstractC904960ZVj LIZ;

    public C903590ZQc(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = session;
    }

    public static C0ZPO LIZ(IClip iClip) {
        return new C0ZPO(iClip.getX(), iClip.getY(), iClip.getW(), iClip.getH());
    }

    public static void LIZJ(IRoom iRoom, StreamUrl streamUrl, ILivePlayerClient iLivePlayerClient) {
        IExtension extension;
        IClip gameClip;
        IClip cameraClipCustom;
        boolean z;
        C0ZPO c0zpo = null;
        if ((iRoom != null && (extension = iRoom.getExtension()) != null) || (streamUrl != null && (extension = streamUrl.getExtension()) != null)) {
            String multiViewData = extension.getMultiViewData();
            if ((multiViewData != null && multiViewData.length() != 0) || (gameClip = extension.getGameClip()) == null || (cameraClipCustom = extension.getCameraClipCustom()) == null) {
                return;
            }
            C0ZPO c0zpoLIZ = LIZ(gameClip);
            C0ZPO c0zpoLIZ2 = LIZ(cameraClipCustom);
            ILiveCoreSDKData.ICameraHorizontalPosition cameraHorizontalPosition = extension.getCameraHorizontalPosition();
            if (cameraHorizontalPosition != null) {
                c0zpo = new C0ZPO(cameraHorizontalPosition.getX(), cameraHorizontalPosition.getY(), cameraHorizontalPosition.getW(), cameraHorizontalPosition.getH());
            }
            int cameraHorizontalType = extension.getCameraHorizontalType();
            if (extension.getCameraHidden() == 1) {
                z = true;
            } else {
                z = false;
            }
            iLivePlayerClient.gameExtraRenderController().LJ(new C0ZPL(new C0ZPM(c0zpoLIZ, c0zpoLIZ2, c0zpo, cameraHorizontalType, z), 126));
        }
    }

    public static void LIZIZ(C903590ZQc c903590ZQc, IRoom iRoom, StreamUrl streamUrl, ILivePlayerClient iLivePlayerClient) {
        StreamUrl streamUrl2;
        IExtension extension;
        boolean z;
        boolean z2;
        CommentaryRoomInfo commentaryRoomInfo;
        String str;
        List<String> urls;
        Rect rect = new Rect(0, 0, 0, 0);
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient.extraRenderController();
        boolean z3 = true;
        C0ZPO c0zpo = null;
        if ((iRoom != null && (extension = iRoom.getExtension()) != null) || ((streamUrl2 = c903590ZQc.LIZ.LJJJJZ) != null && streamUrl2.getCompoundSceneType() == 1 && streamUrl != null && (extension = streamUrl.getExtension()) != null)) {
            IClip gameClip = extension.getGameClip();
            IClip cameraClip = extension.getCameraClip();
            IClip cameraClipCustom = extension.getCameraClipCustom();
            if (cameraClipCustom == null) {
                cameraClipCustom = cameraClip;
            }
            if (gameClip != null && cameraClip != null && cameraClipCustom != null) {
                C0ZQF c0zqf = new C0ZQF();
                C0ZPO c0zpoLIZ = LIZ(gameClip);
                c0zpoLIZ.LJ = true;
                c0zqf.LIZ = c0zpoLIZ;
                c0zqf.LIZIZ = LIZ(cameraClip);
                c0zqf.LJ = extension.getDisplayMode();
                if (extension.getCameraHidden() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c0zqf.LIZJ = z;
                if (extension.getGameHidden() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0zqf.LIZLLL = z2;
                String gameRoomIdStr = extension.getGameRoomIdStr();
                String str2 = "";
                if (gameRoomIdStr == null) {
                    gameRoomIdStr = "";
                }
                c0zqf.LJFF = gameRoomIdStr;
                c0zqf.LJI = LIZ(cameraClipCustom);
                c0zqf.LJII = extension.getCameraVerticalType();
                c0zqf.LJIIIZ = extension.getCameraHorizontalType();
                ILiveCoreSDKData.ICameraHorizontalPosition cameraHorizontalPosition = extension.getCameraHorizontalPosition();
                if (cameraHorizontalPosition != null) {
                    c0zpo = new C0ZPO(cameraHorizontalPosition.getX(), cameraHorizontalPosition.getY(), cameraHorizontalPosition.getW(), cameraHorizontalPosition.getH());
                }
                c0zqf.LJIIJ = c0zpo;
                if (extension.getCameraHorizontalHidden() != 1) {
                    z3 = false;
                }
                c0zqf.LJIIIIZZ = z3;
                C903580ZQb c903580ZQb = new C903580ZQb();
                if (iRoom != null && (commentaryRoomInfo = iRoom.getCommentaryRoomInfo()) != null) {
                    String userIdStr = commentaryRoomInfo.getUserIdStr();
                    if (userIdStr == null) {
                        userIdStr = "";
                    }
                    c903580ZQb.LIZ = userIdStr;
                    IImageModel iImageModel = commentaryRoomInfo.avatar;
                    if (iImageModel == null || (urls = iImageModel.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0)) == null) {
                        str = "";
                    }
                    c903580ZQb.LIZIZ = str;
                    String str3 = commentaryRoomInfo.nickName;
                    if (str3 == null) {
                        str3 = "";
                    }
                    c903580ZQb.LIZJ = str3;
                    String strValueOf = String.valueOf(commentaryRoomInfo.roomId);
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    c903580ZQb.LIZLLL = strValueOf;
                    String str4 = commentaryRoomInfo.title;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    c903580ZQb.LJ = str2;
                }
                PlayerExtraRenderInfo playerExtraRenderInfo = new PlayerExtraRenderInfo(extension.getLayout());
                playerExtraRenderInfo.LJFF = c0zqf;
                playerExtraRenderInfo.LIZLLL = c903580ZQb;
                C0ZP7 c0zp7 = playerExtraRenderInfo.LIZJ;
                c0zp7.getClass();
                c0zp7.LJFF = rect;
                iLivePlayerExtraRenderControllerExtraRenderController.LJIILL(playerExtraRenderInfo);
            }
        }
    }
}
