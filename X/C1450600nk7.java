package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nk7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450600nk7 {
    public static final void LIZ(Context context, final Function0<Unit> onNext) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection onlineUserList;
        Object next;
        IBaseUser user;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        String idString = null;
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            Iterator it = onlineUserList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
                    Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
                    if (C304640Bq7.LIZ(iLinkPlayerInfoBridge)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) next;
            if (iLinkPlayerInfoBridge2 != null) {
                if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a006);
                    return;
                }
                C1872707Fa c1872707Fa = new C1872707Fa(context);
                c1872707Fa.LIZIZ = context.getString(R.string.__res_0x7f11a00a);
                c1872707Fa.LIZJ = context.getString(R.string.__res_0x7f11a009);
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = context.getString(R.string.__res_0x7f11a007);
                c1263404qD.LIZJ = InterfaceC1818706xa.LIZ;
                C1263404qD c1263404qD2 = new C1263404qD();
                c1263404qD2.LIZIZ = context.getString(R.string.__res_0x7f11a008);
                c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.0nk8
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        onNext.invoke();
                    }
                };
                c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
                c1872707Fa.LIZ();
                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService2 != null && iInteractService2.getTalkRoomLogUtils() != null) {
                    if (iLinkPlayerInfoBridge2 != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                        idString = user.getIdString();
                    }
                    if (idString != null) {
                        HashMap map = new HashMap();
                        map.put("popup_type", "connection_tips");
                        map.put("AI_guest_id", idString);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_AI_connection_invite_show", map, C274780Aj3.class, IRoom.class);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        onNext.invoke();
    }
}
