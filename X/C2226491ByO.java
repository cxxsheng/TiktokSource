package X;

import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.trust.BulletEventHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ByO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226491ByO implements IBulletLifecycleListener {
    public final /* synthetic */ BdpAppContext LIZ;
    public final /* synthetic */ C2226501ByP LIZIZ;
    public final /* synthetic */ IBulletLifecycleListener LIZJ;

    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
    public final void onOpen() {
        BdpLogger.i("OneBullet", "onOpen");
        BulletEventHelper bulletEventHelper = BulletEventHelper.INSTANCE;
        BdpAppContext bdpAppContext = this.LIZ;
        C2226501ByP c2226501ByP = this.LIZIZ;
        bulletEventHelper.mpDynamicContainerStage(bdpAppContext, c2226501ByP.LIZ, c2226501ByP.LJFF, BulletEventHelper.OPERATIONTYPE.OPEN, BulletEventHelper.STAGE.OPEN, null);
        IBulletLifecycleListener iBulletLifecycleListener = this.LIZJ;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onOpen();
        }
    }

    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
    public final void onClose(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClose containerId=");
        sb.append(containerId);
        BdpLogger.i("OneBullet", StringBuilderCache.release(sb));
        BulletEventHelper bulletEventHelper = BulletEventHelper.INSTANCE;
        BdpAppContext bdpAppContext = this.LIZ;
        C2226501ByP c2226501ByP = this.LIZIZ;
        bulletEventHelper.mpDynamicContainerStage(bdpAppContext, c2226501ByP.LIZ, c2226501ByP.LJFF, BulletEventHelper.OPERATIONTYPE.OPEN, BulletEventHelper.STAGE.CLOSE, containerId);
        IBulletLifecycleListener iBulletLifecycleListener = this.LIZJ;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onClose(containerId);
        }
    }

    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
    public final void onLoadFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        BdpLogger.e("OneBullet", "onLoadFailed", throwable);
        BulletEventHelper bulletEventHelper = BulletEventHelper.INSTANCE;
        BdpAppContext bdpAppContext = this.LIZ;
        C2226501ByP c2226501ByP = this.LIZIZ;
        bulletEventHelper.mpDynamicContainerStage(bdpAppContext, c2226501ByP.LIZ, c2226501ByP.LJFF, BulletEventHelper.OPERATIONTYPE.OPEN, BulletEventHelper.STAGE.FAILED, Log.getStackTraceString(throwable));
        IBulletLifecycleListener iBulletLifecycleListener = this.LIZJ;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onLoadFailed(throwable);
        }
    }

    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
    public final void onLoadSuccess(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadSuccess containerId=");
        sb.append(containerId);
        BdpLogger.i("OneBullet", StringBuilderCache.release(sb));
        BulletEventHelper bulletEventHelper = BulletEventHelper.INSTANCE;
        BdpAppContext bdpAppContext = this.LIZ;
        C2226501ByP c2226501ByP = this.LIZIZ;
        bulletEventHelper.mpDynamicContainerStage(bdpAppContext, c2226501ByP.LIZ, c2226501ByP.LJFF, BulletEventHelper.OPERATIONTYPE.OPEN, BulletEventHelper.STAGE.LOADSUCCESS, containerId);
        IBulletLifecycleListener iBulletLifecycleListener = this.LIZJ;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onLoadSuccess(containerId);
        }
    }

    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
    public final void onLoadFailed(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpLogger.e("OneBullet", "onLoadFailed", msg);
        BulletEventHelper bulletEventHelper = BulletEventHelper.INSTANCE;
        BdpAppContext bdpAppContext = this.LIZ;
        C2226501ByP c2226501ByP = this.LIZIZ;
        bulletEventHelper.mpDynamicContainerStage(bdpAppContext, c2226501ByP.LIZ, c2226501ByP.LJFF, BulletEventHelper.OPERATIONTYPE.OPEN, BulletEventHelper.STAGE.FAILED, msg);
        IBulletLifecycleListener iBulletLifecycleListener = this.LIZJ;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onLoadFailed(msg);
        }
    }

    public C2226491ByO(BdpAppContext bdpAppContext, C2226501ByP c2226501ByP, IBulletLifecycleListener iBulletLifecycleListener) {
        this.LIZ = bdpAppContext;
        this.LIZIZ = c2226501ByP;
        this.LIZJ = iBulletLifecycleListener;
    }
}
