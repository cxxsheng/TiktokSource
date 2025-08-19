package X;

import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.card.CardCommandHelper;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C483360Iqh extends AbsBdpAppInstance {
    public final SchemaInfo LIZ;
    public final C483380Iqj LIZIZ;

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void executeCommandAsync(String str, Bundle bundle, BdpResultListener<Bundle> bdpResultListener) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void finish() {
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void addEventListener(String event, BdpAppInstanceEventListener listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C483380Iqj c483380Iqj = this.LIZIZ;
        c483380Iqj.getClass();
        c483380Iqj.LIZ.put(event, listener);
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void removeEventListener(String event, BdpAppInstanceEventListener listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C483380Iqj c483380Iqj = this.LIZIZ;
        c483380Iqj.getClass();
        c483380Iqj.LIZ.remove(event);
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final Bundle executeCommand(String str, Bundle bundle) {
        if (Intrinsics.areEqual(str, "kill_miniapp")) {
            LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(this.LIZ.getAppId());
            if (bindLaunchInfo != null) {
                bindLaunchInfo.forceRelease();
            }
        } else if (Intrinsics.areEqual(str, "update_anchor_btn_state")) {
            String appId = this.LIZ.getAppId();
            if (appId != null && appId.length() > 0) {
                final BdpAppContext appContextByAppId = MiniAppContextManager.INSTANCE.getAppContextByAppId(appId);
                if (appContextByAppId != null) {
                    BdpPool.runOnMain(new Runnable() { // from class: X.0IqH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MiniAppViewService) appContextByAppId.getService(MiniAppViewService.class)).getMiniAppView().getAnchorView().update();
                        }
                    });
                    return null;
                }
                InnerMiniAppProcessBridge.notifyAllMiniAppUpdateAnchorBtnState(appId);
                return null;
            }
        } else if (str != null) {
            LiveCastController liveCastController = LiveCastController.INSTANCE;
            if (liveCastController.getCommandList().contains(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiniAppInstance executeCommand command:");
                sb.append(str);
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
                liveCastController.executeCommand(this.LIZ.getAppId(), str, bundle);
                return null;
            }
            CardCommandHelper cardCommandHelper = CardCommandHelper.INSTANCE;
            if (cardCommandHelper.shouldHandle(str) && bundle != null) {
                return cardCommandHelper.executeMethod(str, this.LIZ.getAppId(), bundle, null);
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C483360Iqh(String launchId, SchemaInfo schemeInfo, BdpStartUpParam startUpParam) {
        super(schemeInfo.toSchema(), startUpParam);
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        Intrinsics.checkNotNullParameter(schemeInfo, "schemeInfo");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        this.LIZ = schemeInfo;
        String appId = schemeInfo.getAppId();
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!C483390Iqk.LIZIZ) {
            C483390Iqk.LIZIZ = true;
            MiniAppLaunchInfoPool.getAppXProcessMonitor().addStatusListener(C483390Iqk.LIZJ);
        }
        C483380Iqj c483380Iqj = new C483380Iqj(appId);
        C483390Iqk.LIZ.put(appId, c483380Iqj);
        this.LIZIZ = c483380Iqj;
    }
}
