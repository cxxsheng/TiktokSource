package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.IEventObserver;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS191S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0psu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532930psu {
    public final IEventObserver LIZ;
    public final C1532960psx LIZIZ;

    public final int LIZIZ() {
        return this.LIZIZ.LIZIZ.size();
    }

    public C1532930psu(int i, IEventObserver iEventObserver) {
        this.LIZ = iEventObserver;
        this.LIZIZ = new C1532960psx(i, iEventObserver);
    }

    public final void LIZ(String cacheKey, C1532950psw callback, Function2 preRenderOp) throws JSONException {
        String sessionId;
        BulletCardView bulletCardView;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(preRenderOp, "preRenderOp");
        if (this.LIZIZ.LIZ(cacheKey)) {
            C1532960psx c1532960psx = this.LIZIZ;
            c1532960psx.getClass();
            CacheItem cacheItem = c1532960psx.LIZIZ.get(cacheKey);
            View view = null;
            if (cacheItem != null) {
                view = cacheItem.getView();
            }
            if (!(view instanceof BulletCardView) || (bulletCardView = (BulletCardView) view) == null || (sessionId = bulletCardView.getSessionId()) == null) {
                sessionId = "";
            }
            callback.onSuccess(sessionId);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreRender cacheKey ");
            sb.append(cacheKey);
            sb.append(" already exists");
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
            return;
        }
        try {
            preRenderOp.invoke(cacheKey, new ALambdaS191S1200000_31(this, cacheKey, callback, 0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.poo.im.key11", "pre1ren", "java/lang/Exception", ProfileManager.VERSION);
            if (this.LIZIZ.LIZ(cacheKey)) {
                this.LIZIZ.LIZJ(cacheKey);
            }
            callback.onFailed(PoolResult.FAIL_EXCEPTION, e.getMessage());
        }
    }
}
