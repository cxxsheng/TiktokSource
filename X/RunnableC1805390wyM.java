package X;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd$mLifecycleObserver$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1805390wyM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ProtectNewUserForAd a;
    public final /* synthetic */ ProtectNewUserForAd$mLifecycleObserver$1 b;

    public RunnableC1805390wyM(ProtectNewUserForAd protectNewUserForAd, ProtectNewUserForAd$mLifecycleObserver$1 protectNewUserForAd$mLifecycleObserver$1) {
        this.a = protectNewUserForAd;
        this.b = protectNewUserForAd$mLifecycleObserver$1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.a.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lifecycle protectFinish appId:");
        sb.append(this.b.a);
        sb.append(" protect time over！");
        BdpLogger.d(str, StringBuilderCache.release(sb));
        SharedPreferences.Editor editorEdit = C0JRY.LIZ().edit();
        ProtectNewUserForAd protectNewUserForAd = this.a;
        String str2 = this.b.a;
        protectNewUserForAd.getClass();
        editorEdit.putInt(ProtectNewUserForAd.LIZIZ(str2), 0).apply();
        this.a.LIZ.removeLifeObserver(this.b);
        this.a.LIZ(this.b.a, true);
    }
}
