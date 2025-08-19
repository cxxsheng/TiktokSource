package X;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.settings.AllianceOnlineSettings$$SettingImpl;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;

/* renamed from: X.0HVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC446370HVo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsDebugMode) {
                C0HTH.LIZ("BDAlliance", "not change smp process name because cur is debug mode");
                return;
            }
            if (Utils.LJFF != null) {
                C0HTH.LIZ("BDAlliance", "[updateName]do nothing because setArgV01Method is not null");
                return;
            }
            if (C0HBG.LIZ().c) {
                C0HTH.LIZ("BDAlliance", "[updateName]not convert because app has to foreground");
                if (Utils.LJFF != null) {
                    C0HTH.LIZ("BDAlliance", "[updateName]revert name because app has to foreground");
                    Method method = Utils.LJFF;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.a.getPackageName());
                    sb.append(":smp");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{StringBuilderCache.release(sb)});
                    return;
                }
                return;
            }
            String strLLIIL = new AllianceOnlineSettings$$SettingImpl(new C0HCM(this.a, "alliance_sp_online")).LLIIL();
            if (TextUtils.isEmpty(strLLIIL)) {
                C0HTH.LIZ("BDAlliance", "[updateName]not convert because depthsProcessName is empty");
                return;
            }
            Method methodLIZ = C02ZK.LIZ(Process.class, "setArgV0", String.class);
            Utils.LJFF = methodLIZ;
            methodLIZ.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Utils.LJFF, null, new Object[]{strLLIIL});
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[updateName]success convert to : ");
            sb2.append(strLLIIL);
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[updateName]failed convert to : ");
            sb3.append("");
            C0HTH.LIZJ("BDAlliance", StringBuilderCache.release(sb3), th);
        }
    }

    public RunnableC446370HVo(Context context) {
        this.a = context;
    }
}
