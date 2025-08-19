package com.bytedance.android.live.broadcast.widget;

import X.C2359291HGy;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class PreviewConfirmReplayWidget extends AbsPreviewWidget {
    public final Lazy p = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 46));

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewConfirmReplayWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZIZ(Jg().kl1(), new ALambdaS914S0100000_30(this, 376)));
    }

    public static void zh(boolean z) {
        String str;
        String str2;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("is_open", str);
        map.put("request_page", "live_start");
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().isEnableShowCommerceSale()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_ecom", str2);
        map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        map.put("live_status_type", "live_before");
        map.put("room_id", "");
        map.put("_param_live_platform", "live");
        iLiveLoggerLIZLLL.sendLog("livesdk_click_explain_replay_toggle_confirm_window", map, new Object[0]);
    }
}
