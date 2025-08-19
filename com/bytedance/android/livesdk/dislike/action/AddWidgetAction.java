package com.bytedance.android.livesdk.dislike.action;

import X.C04WM;
import X.C04WQ;
import X.C07AY;
import X.C1861507As;
import X.C282040Aul;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AddWidgetAction extends OptionAction {
    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final LoginGuideScene LJFF() {
        return C1861507As.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddWidgetAction(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        Context context;
        Intrinsics.checkNotNullParameter(v, "v");
        C04WM c04wm = C04WM.LIZ;
        if (!c04wm.getValue().LIZIZ()) {
            C282040Aul.LIZ("livesdk_live_widget_click", this.LIZIZ, AFLambdaS358S0000000_6.get$arr$(202));
        }
        Room room = this.LIZIZ;
        if (room == null || (context = v.getContext()) == null) {
            return;
        }
        if (!NetworkUtils.LJ(context)) {
            ToastUtil.centerToast(R.string.__res_0x7f1192da);
            return;
        }
        if (c04wm.getValue().LIZIZ()) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
            String ownerUserIdString = room.getOwnerUserIdString();
            if (ownerUserIdString == null) {
                ownerUserIdString = "";
            }
            iHostBusiness.addPanelThreeDesktop("live_desktop_business", "panel_desktop_item", "passAll", ProfileManager.VERSION, ownerUserIdString);
            C04WQ.LIZJ("livesdk_desktop_app_guide_click", "long_press");
            return;
        }
        boolean zHasLiveAppWidgetAdded = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).hasLiveAppWidgetAdded(context);
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL != null) {
            if (!zHasLiveAppWidgetAdded) {
                if (C07AY.LIZ.getValue().booleanValue()) {
                    ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).tryAddLiveAppWidget(activityLIZLLL, false, "long_press");
                    return;
                } else {
                    ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).tryAddLiveAppWidget(activityLIZLLL, false);
                    return;
                }
            }
            ToastUtil.centerToast(R.string.__res_0x7f118e6c);
        }
    }
}
