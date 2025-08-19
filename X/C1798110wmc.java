package X;

import Y.ACallableS422S0100000_35;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798110wmc extends AbstractC1798310wmw {
    public final /* synthetic */ AntiAddictionMgr LIZ;

    @Override // X.AbstractC1798310wmw
    public final void LIZIZ() {
        if (this.LIZ.invalid()) {
            AppBrandLogger.w("Anti-Mgr", "PollTiming finished.invalid");
            return;
        }
        Long l = (Long) HealthUtil.callOnUiThread(new ACallableS422S0100000_35(this, 7));
        if (l == null) {
            AppBrandLogger.e("Anti-Mgr", "PollTiming finished.null delay");
            return;
        }
        long jLongValue = l.longValue();
        if (jLongValue <= 0 || jLongValue > this.LIZ.mAntiConfig.LIZ) {
            jLongValue = this.LIZ.mAntiConfig.LIZ;
        }
        if (this.LIZ.mRequestHelper == null) {
            return;
        }
        this.LIZ.mTaskHelper.LIZ(this, jLongValue, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Next Task submit(delay=");
        sb.append(jLongValue);
        sb.append(")");
        AppBrandLogger.d("Anti-Mgr", StringBuilderCache.release(sb));
    }

    public C1798110wmc(AntiAddictionMgr antiAddictionMgr) {
        this.LIZ = antiAddictionMgr;
    }

    @Override // X.AbstractC1798310wmw
    public final void LIZ(final int i) {
        ACallableS422S0100000_35 aCallableS422S0100000_35;
        if (this.LIZ.invalid()) {
            return;
        }
        if (2 == i) {
            aCallableS422S0100000_35 = new ACallableS422S0100000_35(this, 5);
        } else {
            aCallableS422S0100000_35 = new ACallableS422S0100000_35(this, 6);
        }
        if (!Boolean.TRUE.equals(HealthUtil.callOnUiThread(aCallableS422S0100000_35))) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task running.taskFlag?");
        sb.append(i);
        AppBrandLogger.d("Anti-Mgr", StringBuilderCache.release(sb));
        C0J9U.LJFF(new Runnable() { // from class: X.0wma
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:102:0x02b5  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x01b4  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0217  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException, java.security.NoSuchAlgorithmException {
                /*
                    Method dump skipped, instructions count: 933
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1798090wma.run():void");
            }
        }, ThreadPools.longIO(), true);
    }
}
