package X;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import org.json.JSONObject;

/* renamed from: X.0J2G, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J2G implements BdpAppStatusListener {
    public final /* synthetic */ BaseAppbrandGameActivity LIZ;

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppCreate(IBdpAppInstance iBdpAppInstance) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final boolean onAppFallback(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchFinish(int i, String str, Bundle bundle) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final BdpStartUpParam onPluginInstalled(BdpStartUpParam bdpStartUpParam) {
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onScreenStateChange(int i) {
    }

    public C0J2G(BaseAppbrandGameActivity baseAppbrandGameActivity) {
        this.LIZ = baseAppbrandGameActivity;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppConfigDataReady(JSONObject jSONObject) {
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppConfigDataReady(jSONObject);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchProgress(int i) {
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchProgress(i);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onMetaReady(JSONObject jSONObject) {
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onMetaReady(jSONObject);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppExit(final int i) {
        BaseAppbrandGameActivity baseAppbrandGameActivity = this.LIZ;
        if (baseAppbrandGameActivity.isShowingLoadingView) {
            baseAppbrandGameActivity.mStarkTrace = ThreadMethodProxy.currentThread().getStackTrace().toString();
        }
        BdpPool.postMain(new Runnable() { // from class: X.0J2c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAppFinish exitType: ");
                sb.append(i);
                BdpLogger.i("BaseAppbrandGameActivity", StringBuilderCache.release(sb));
                this.b.LIZ.tryFinishApp(i);
            }
        });
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public void onCustomEvent(String str, Bundle bundle) {
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onCustomEvent(str, bundle);
        }
    }
}
