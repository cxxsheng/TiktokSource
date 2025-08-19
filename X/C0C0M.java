package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0M, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C0M extends C0C1L {
    public final Context LJFF;
    public final String LJI;
    public final ILinkmicInteractEntrance LJII;
    public final IButtonInfo LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;

    @Override // X.C0C1L
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.C0C1L
    public final String LJFF() {
        return this.LJIIIZ;
    }

    @Override // X.C0C1L
    public final boolean LJIIIIZZ() {
        return this.LJIIJ;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        String name;
        ILinkmicInteractEntrance iLinkmicInteractEntrance = this.LJII;
        if (iLinkmicInteractEntrance == null || (name = iLinkmicInteractEntrance.getName()) == null) {
            return "";
        }
        return name;
    }

    @Override // X.C0C1L
    public final void LIZ(HSImageView icon) {
        IImageModel icon2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        IButtonInfo iButtonInfo = this.LJIIIIZZ;
        if (iButtonInfo != null) {
            icon2 = iButtonInfo.getIcon();
        } else {
            icon2 = null;
        }
        ImageUtil.LJIIL(icon, icon2);
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        String schema;
        boolean z;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        Map<String, List<ILinkmicInteractEntrance>> map;
        List<ILinkmicInteractEntrance> list;
        List<IButtonInfo> buttons;
        List<IButtonInfo> buttons2;
        LinkUserInfoCenterV2 linkUserInfoCenterV22;
        List<ILinkmicInteractEntrance> list2;
        List<IButtonInfo> buttons3;
        List<IButtonInfo> buttons4;
        Intrinsics.checkNotNullParameter(v, "v");
        IButtonInfo iButtonInfo = this.LJIIIIZZ;
        if (iButtonInfo == null || (schema = iButtonInfo.getSchema()) == null) {
            schema = "";
        }
        if (schema.length() > 0) {
            C07Y1 c07y1 = new C07Y1(schema);
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            String str = this.LJI;
            str.toString();
            c07y1LIZLLL.LIZIZ("to_user_id", str);
            c07y1LIZLLL.LIZIZ("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
            c07y1LIZLLL.LIZIZ("live_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLiveTypeForLog());
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.LJFF, c07y1.LIZJ());
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_link_interact_panel_head_decorate_icon_click", new HashMap(), IRoom.class);
        IButtonInfo iButtonInfo2 = this.LJIIIIZZ;
        if (iButtonInfo2 != null && Intrinsics.areEqual(iButtonInfo2.getClickToNext(), Boolean.TRUE)) {
            String str2 = this.LJI;
            if (str2 != null && str2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = null;
            if (z) {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    linkUserInfoCenter = iInteractService.getLinkUserInfoCenter();
                }
                if ((linkUserInfoCenter instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV22 = (LinkUserInfoCenterV2) linkUserInfoCenter) != null && (list2 = linkUserInfoCenterV22.G) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (ILinkmicInteractEntrance iLinkmicInteractEntrance : list2) {
                        ILinkmicInteractEntrance iLinkmicInteractEntrance2 = iLinkmicInteractEntrance;
                        if ((iLinkmicInteractEntrance2 instanceof ILinkmicInteractEntrance) && iLinkmicInteractEntrance2.getEntranceId() == this.LJII.getEntranceId()) {
                            arrayList.add(iLinkmicInteractEntrance);
                        }
                    }
                    ILinkmicInteractEntrance iLinkmicInteractEntrance3 = (ILinkmicInteractEntrance) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (iLinkmicInteractEntrance3 != null && (buttons3 = iLinkmicInteractEntrance3.getButtons()) != null && buttons3.size() > 1 && (buttons4 = iLinkmicInteractEntrance3.getButtons()) != null) {
                        buttons4.remove(0);
                    }
                }
            } else {
                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService2 != null) {
                    linkUserInfoCenter = iInteractService2.getLinkUserInfoCenter();
                }
                if ((linkUserInfoCenter instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserInfoCenter) != null && (map = linkUserInfoCenterV2.H) != null && map.containsKey(this.LJI) && (list = map.get(this.LJI)) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        ILinkmicInteractEntrance iLinkmicInteractEntrance4 = (ILinkmicInteractEntrance) obj;
                        if ((iLinkmicInteractEntrance4 instanceof ILinkmicInteractEntrance) && iLinkmicInteractEntrance4.getEntranceId() == this.LJII.getEntranceId()) {
                            arrayList2.add(obj);
                        }
                    }
                    ILinkmicInteractEntrance iLinkmicInteractEntrance5 = (ILinkmicInteractEntrance) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
                    if (iLinkmicInteractEntrance5 != null && (buttons = iLinkmicInteractEntrance5.getButtons()) != null && buttons.size() > 1 && (buttons2 = iLinkmicInteractEntrance5.getButtons()) != null) {
                        buttons2.remove(0);
                    }
                }
            }
        }
        this.LIZ.dismissDialog();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0C0M(InterfaceC310990C0w action, Context context, String targetUser, ILinkmicInteractEntrance entrance) {
        IButtonInfo iButtonInfo;
        String toast;
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LJFF = context;
        this.LJI = targetUser;
        this.LJII = entrance;
        List<IButtonInfo> buttons = entrance.getButtons();
        if (buttons != null) {
            iButtonInfo = buttons.get(0);
        } else {
            iButtonInfo = null;
        }
        this.LJIIIIZZ = iButtonInfo;
        this.LJIIIZ = (iButtonInfo == null || (toast = iButtonInfo.getToast()) == null) ? "" : toast;
        this.LJIIJ = iButtonInfo != null ? iButtonInfo.getDisable() : false;
    }
}
