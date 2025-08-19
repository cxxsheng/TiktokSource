package X;

import android.view.Surface;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CHC, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHC {
    public static C0C23 LIZ(LinkScreenCastType linkCastType, String appId) {
        C0CHD miniAppLiveCastEntranceInfo;
        Intrinsics.checkNotNullParameter(linkCastType, "linkCastType");
        Intrinsics.checkNotNullParameter(appId, "appId");
        int i = C314550CEo.LIZ[linkCastType.ordinal()];
        boolean zBooleanValue = false;
        if (i != 1) {
            if (i == 2) {
                Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
                if (boolIsAnchor != null && boolIsAnchor.booleanValue()) {
                    miniAppLiveCastEntranceInfo = ((IMiddlewareOpenPlatformService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAnchorService.class)).getMiniAppLiveCastEntranceInfo();
                } else {
                    miniAppLiveCastEntranceInfo = ((IMiddlewareOpenPlatformService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAudienceService.class)).getMiniAppLiveCastEntranceInfo();
                }
                if (miniAppLiveCastEntranceInfo != null) {
                    return new C0C23(miniAppLiveCastEntranceInfo.LIZ, miniAppLiveCastEntranceInfo.LIZJ, miniAppLiveCastEntranceInfo.LIZIZ);
                }
                return null;
            }
            return null;
        }
        Boolean boolIsAnchor2 = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor2 != null) {
            zBooleanValue = boolIsAnchor2.booleanValue();
        }
        C0CHE c0cheFetchGameIconInfo = ((IMiddlewareInteractGameService) ServiceManager.LJIIJ(IMiddlewareInteractGameService.class)).fetchGameIconInfo(appId, zBooleanValue);
        if (c0cheFetchGameIconInfo != null) {
            return new C0C23(c0cheFetchGameIconInfo.LIZ, c0cheFetchGameIconInfo.LIZJ, c0cheFetchGameIconInfo.LIZIZ);
        }
        return null;
    }

    public static void LIZIZ(LinkScreenCastType linkCastType, String appId) {
        String idString;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(linkCastType, "linkCastType");
        Intrinsics.checkNotNullParameter(appId, "appId");
        int i = C314550CEo.LIZ[linkCastType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
                if (boolIsAnchor != null && boolIsAnchor.booleanValue()) {
                    ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAnchorService.class)).openLiveCastingMiniApp();
                    return;
                } else {
                    ((IMiddlewareOpenPlatformAudienceService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAudienceService.class)).openMountedMiniApp(MountedMiniAppSource.ConnectionPanel);
                    return;
                }
            }
            return;
        }
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null && (owner = currentRoom.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        if (Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            ((IMiddlewareInteractGameService) ServiceManager.LJIIJ(IMiddlewareInteractGameService.class)).anchorLaunchGame(appId);
        } else {
            ((IMiddlewareInteractGameService) ServiceManager.LJIIJ(IMiddlewareInteractGameService.class)).audienceLaunchGame();
        }
    }

    public static void LIZJ(LinkScreenCastType linkCastType, Surface surface, int i, boolean z) {
        Intrinsics.checkNotNullParameter(linkCastType, "linkCastType");
        int i2 = C314550CEo.LIZ[linkCastType.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAnchorService.class)).notifyMiniAppStartLinkCastResult(z, surface, i);
                return;
            }
            return;
        }
        ((IMiddlewareInteractGameService) ServiceManager.LJIIJ(IMiddlewareInteractGameService.class)).notifyStartLinkCastResult(z, surface, i);
    }

    public static void LIZLLL(LinkScreenCastType linkCastType, boolean z, String reason, boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(linkCastType, "linkCastType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        int i = C314550CEo.LIZ[linkCastType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key_stop_reason", reason);
                ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAnchorService.class)).notifyMiniAppStopLinkCastResult(z, jSONObject, z2);
                return;
            }
            return;
        }
        ((IMiddlewareInteractGameService) ServiceManager.LJIIJ(IMiddlewareInteractGameService.class)).notifyStopLinkCastResult(z);
    }
}
