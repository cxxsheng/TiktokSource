package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.format.DateUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.settings.AllianceLocalSetting;
import com.bytedance.alliance.settings.AllianceOnlineSettings;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.process.cross.IMethodObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.BaseJson;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXE extends BaseJson implements InterfaceC445930HTw, IMethodObserver, Observer {
    public C0HY9 a;
    public final AllianceLocalSetting b;
    public final AllianceOnlineSettings c;
    public final List<Long> d = new ArrayList();
    public final Context e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public boolean h;
    public boolean i;
    public volatile boolean j;
    public C0HY6 k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public WakeUpLog f1589m;

    public static void LJJI(AccountManager accountManager, Account account, String str) {
        if (HeliosOptimize.shouldSkip(102509, accountManager)) {
            accountManager.getAuthToken(account, str, (Bundle) null, false, (AccountManagerCallback<Bundle>) null, (Handler) null);
            return;
        }
        Object[] objArr = {account, str, null, Boolean.FALSE, null, null};
        if (HeliosOptimize.shouldSkip(102509, accountManager, objArr)) {
            accountManager.getAuthToken(account, str, (Bundle) null, false, (AccountManagerCallback<Bundle>) null, (Handler) null);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;ZLandroid/accounts/AccountManagerCallback;Landroid/os/Handler;)Landroid/accounts/AccountManagerFuture;");
        extraInfo.setHashTokenValue(1502248285);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102509, "android/accounts/AccountManager", "getAuthToken", accountManager, objArr, "android.accounts.AccountManagerFuture", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            resultPreInvoke.getReturnValue();
        } else {
            accountManager.getAuthToken(account, str, (Bundle) null, false, (AccountManagerCallback<Bundle>) null, (Handler) null);
        }
    }

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String getMethodName() {
        return "account_retry";
    }

    public final void LJJ() {
        if (this.g.compareAndSet(false, true)) {
            C0HTH.LIZ("AccountDepthsServiceImpl", "[addAppStatusObserver]");
            if (ToolUtils.LJJIFFI(this.e)) {
                this.d.addAll(ActivityLifecycleObserver.getIns().getEnterBackgroundTimeStampList());
            }
            C0HBG.LIZ().addObserver(this);
        }
    }

    public C0HXE() {
        new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.i = false;
        this.j = false;
        this.l = 0L;
        Application application = C0HAY.LIZ;
        this.e = application;
        if (ToolUtils.LJJIFFI(application)) {
            CrossProcessHelper.getInstance().registerMethodObserver(this);
        }
        C0HWX c0hwx = C443700HLh.LIZ;
        AllianceLocalSetting allianceLocalSettingLIZJ = ((C0HWM) c0hwx.LJIIJJI()).LIZJ(application);
        this.b = allianceLocalSettingLIZJ;
        this.c = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(application);
        if (allianceLocalSettingLIZJ.LLILLJJLI()) {
            LJJ();
        }
    }

    public final Bundle LJJII() throws JSONException {
        boolean z;
        boolean z2;
        long j;
        long j2;
        WakeUpLog wakeUpLog;
        Bundle bundle = new Bundle();
        boolean zLIZLLL = C0HBG.LIZLLL();
        C0HTH.LIZ("AccountDepthsServiceImpl", "[onAccountServiceBindEd]mAllowExecuteInForeground:" + this.i + " isInBackGround:" + zLIZLLL + " mRunningAccountRetryConfig:" + this.a);
        if (!zLIZLLL && (wakeUpLog = this.f1589m) != null) {
            wakeUpLog.f = new JSONObject();
            add(this.f1589m.f, "finish_reason", "app_to_foreground");
            ((C0HWL) C443700HLh.LIZ.LJII()).LJIILIIL(this.f1589m, false, null);
            this.f1589m = null;
        }
        C0HY6 c0hy6 = this.k;
        if (c0hy6 != null && (this.i || zLIZLLL)) {
            z = true;
        } else {
            z = false;
        }
        if (z && c0hy6.LIZLLL > 0) {
            z = true;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.l;
            if (jCurrentTimeMillis > this.k.LIZLLL) {
                C0HTH.LIZ("AccountDepthsServiceImpl", "[onAccountServiceBindEd]set isClientAllowExecute to false because hasWorkingDuration:" + jCurrentTimeMillis + " maxWorkingDuration:" + this.k.LIZLLL);
                z = false;
            }
        }
        C0HY9 c0hy9 = this.a;
        if (c0hy9 != null && zLIZLLL) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && c0hy9.LIZJ > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.l;
            if (jCurrentTimeMillis2 > this.a.LIZJ) {
                C0HTH.LIZ("AccountDepthsServiceImpl", "[onAccountServiceBindEd]set isServerAllowExecute to false because hasWorkingDuration:" + jCurrentTimeMillis2 + " maxWorkingDuration:" + this.a.LIZJ);
                WakeUpLog wakeUpLog2 = this.f1589m;
                if (wakeUpLog2 != null) {
                    wakeUpLog2.f = new JSONObject();
                    add(this.f1589m.f, "finish_reason", "alive_duration");
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILIIL(this.f1589m, false, null);
                    this.f1589m = null;
                }
                z2 = false;
            }
        }
        C0HTH.LIZ("AccountDepthsServiceImpl", "[onAccountServiceBindEd]isClientAllowExecute:" + z + " isServerAllowExecute:" + z2);
        if (!z && !z2) {
            this.j = false;
            return bundle;
        }
        if (z) {
            j = this.k.LIZJ;
        } else {
            j = 0;
        }
        if (z2) {
            j2 = this.a.LIZIZ;
        } else {
            j2 = 0;
        }
        long jMax = Math.max(j, j2);
        C0HTH.LIZ("AccountDepthsServiceImpl", "[onAccountServiceBindEd]sleepInterval:" + jMax);
        if (jMax > 0) {
            try {
                Thread.sleep(jMax);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AccountDepthsServiceImpl", "onAccountServiceBindEd", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("DepthsAuthenticator", "[getAuthToken]exception:" + th.getLocalizedMessage());
            }
        }
        bundle.putBoolean("retry", true);
        return bundle;
    }

    public final void LJJIIJZLJL(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startServerAccountRetryTask]accountRetryConfig:");
        sb.append(jSONObject);
        C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb));
        if (ToolUtils.LJJIIZ(this.e)) {
            String strLLJZIJLIL = this.b.LLJZIJLIL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[startServerAccountRetryTask]depths accountRetryConfigFromCache:");
            sb2.append(strLLJZIJLIL);
            C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb2));
            LJJIIZ((C0HY9) C0HW1.LIZ(C0HY9.class, strLLJZIJLIL));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "account_retry", arrayList, false);
    }

    public final void LJJIIZ(C0HY9 c0hy9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startServerAccountRetryTaskForDepthsProcessInternal]accountRetryConfig:");
        sb.append(c0hy9);
        C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb));
        if (c0hy9 != null) {
            if (c0hy9.LIZ == 0) {
                C0HTH.LIZ("AccountDepthsServiceImpl", "[startServerAccountRetryTaskForDepthsProcessInternal]set accountRetryConfig to null because it's default status");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[startServerAccountRetryTaskForDepthsProcessInternal]start account retry,mStartedServerTask:");
            sb2.append(this.f);
            C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb2));
            if (!this.f.compareAndSet(false, true)) {
                return;
            }
            this.a = c0hy9;
            LJJ();
            boolean zIsBackGround = ActivityLifecycleObserver.getIns().isBackGround();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[startServerAccountRetryTaskForDepthsProcessInternal]backGround:");
            sb3.append(zIsBackGround);
            C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb3));
            if (zIsBackGround) {
                C0HTH.LIZ("AccountDepthsServiceImpl", "[startServerAccountRetryTaskForDepthsProcessInternal]start task because cur is in background and times is ok");
                LJJIII("depths_server_account_retry");
            } else {
                C0HTH.LIZ("AccountDepthsServiceImpl", "[startServerAccountRetryTaskForDepthsProcessInternal]not start task");
            }
        }
    }

    public final void LJJIIJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startClientAccountRetryTask]launchFrom:");
        sb.append(str);
        C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb));
        C0HY6 c0hy6LIZJ = this.c.LIZJ();
        this.k = c0hy6LIZJ;
        if (c0hy6LIZJ.LIZ) {
            String strLJIIJ = ToolUtils.LJIIJ(this.e);
            List<String> list = this.k.LJ;
            if (list != null && list.contains(strLJIIJ)) {
                List<String> list2 = this.k.LJFF;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[startClientAccountRetryTask]effectLaunchReason:");
                sb2.append(list2);
                C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb2));
                if (list2 != null && list2.contains(str)) {
                    if (this.k.LIZIZ) {
                        LJJ();
                        if (ActivityLifecycleObserver.getIns().isBackGround()) {
                            C0HTH.LIZ("AccountDepthsServiceImpl", "[startClientAccountRetryTask]start account retry task now because cur is in background");
                            LJJIII("client_account_retry");
                            return;
                        } else {
                            this.h = true;
                            return;
                        }
                    }
                    this.i = true;
                    LJJIII(null);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[startClientAccountRetryTask]do nothing because effectLaunchReason not contains ");
                sb3.append(str);
                sb3.append(",effectLaunchReason:");
                sb3.append(list2);
                C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb3));
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[startClientAccountRetryTask]do nothing because effectProcess not contains ");
                sb4.append(strLJIIJ);
                sb4.append(" effectProcess:");
                sb4.append(list);
                C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb4));
            }
        } else {
            C0HTH.LIZ("AccountDepthsServiceImpl", "[startClientAccountRetryTask]do nothing because enableAccountRetryAlive is false");
        }
        this.k = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJJIII(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HXE.LJJIII(java.lang.String):void");
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onAppStatusUpdate]isInBackGround:");
        sb.append(zBooleanValue);
        C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb));
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HXF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                int iLLLILZJ;
                if (zBooleanValue) {
                    C0HXE c0hxe = this.b;
                    c0hxe.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[onEnterBackground]mNeedStartAccountRetryAfterBackground:");
                    sb2.append(c0hxe.h);
                    C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb2));
                    if (c0hxe.a != null && ToolUtils.LJJIFFI(c0hxe.e)) {
                        synchronized (c0hxe.d) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            z = true;
                            if (!DateUtils.isToday(c0hxe.b.LJLI())) {
                                iLLLILZJ = 1;
                            } else {
                                iLLLILZJ = c0hxe.b.LLLILZJ() + 1;
                            }
                            if (iLLLILZJ <= c0hxe.a.LIZ) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[onEnterBackground]startAccountRetryTask because curEnterBackgroundIndex<=allowEffectTime,allowEffectTime:");
                                sb3.append(c0hxe.a.LIZ);
                                sb3.append(" curEnterBackgroundIndex:");
                                sb3.append(iLLLILZJ);
                                C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb3));
                                ((ArrayList) c0hxe.d).add(Long.valueOf(jCurrentTimeMillis));
                                c0hxe.b.LLLLII(iLLLILZJ);
                                c0hxe.b.LLJILJILJ(jCurrentTimeMillis);
                                c0hxe.LJJIII("server_account_retry");
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[onEnterBackground]not execute because curEnterBackgroundIndex>allowEffectTime,allowEffectTime:");
                                sb4.append(c0hxe.a.LIZ);
                                sb4.append(" curEnterBackgroundIndex:");
                                sb4.append(iLLLILZJ);
                                C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb4));
                                C0HWX c0hwx = C443700HLh.LIZ;
                                ((C0HWL) c0hwx.LJII()).LJIILLIIL(C0HWN.LIZIZ(((C446590HWk) c0hwx.LIZLLL()).LIZLLL(), c0hxe.e.getPackageName(), "server_account_retry", null, null, "to_max_retry", false));
                                z = false;
                            }
                        }
                        if (c0hxe.b.LLILLJJLI()) {
                            ((C0HWL) C443700HLh.LIZ.LJII()).LIZIZ(z);
                        }
                    }
                    if (c0hxe.h) {
                        c0hxe.LJJIII("client_account_retry");
                    }
                }
            }
        });
    }

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String onMethodCall(ProcessEnum processEnum, List list) {
        long j;
        C0HTH.LIZ("AccountDepthsServiceImpl", "[onMethodCall]");
        if (list != null && !list.isEmpty()) {
            int i = 0;
            C0HY9 c0hy9 = (C0HY9) C0HW1.LIZ(C0HY9.class, (String) list.get(0));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[startServerAccountRetryTaskForMainProcessInternal]mStartedServerTask:");
            sb.append(this.f);
            C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb));
            if (this.f.compareAndSet(false, true)) {
                if (c0hy9 != null) {
                    if (c0hy9.LIZ == 0) {
                        C0HTH.LIZ("AccountDepthsServiceImpl", "[startServerAccountRetryTaskForMainProcessInternal]set accountRetryConfig to null because it's default status");
                    } else {
                        this.b.LJLLLL(true);
                        LJJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[startServerAccountRetryTaskForMainProcessInternal]start account retry,enterBackgroundTimeStampList.size:");
                        sb2.append(((ArrayList) this.d).size());
                        C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb2));
                        long jLJLI = this.b.LJLI();
                        synchronized (this.d) {
                            if (((ArrayList) this.d).size() > 0) {
                                int size = ((ArrayList) this.d).size() - 1;
                                j = 0;
                                while (size >= 0) {
                                    long jLongValue = ((Long) ((ArrayList) this.d).get(size)).longValue();
                                    if (!DateUtils.isToday(jLongValue)) {
                                        break;
                                    }
                                    i++;
                                    size--;
                                    j = jLongValue;
                                }
                            } else {
                                j = 0;
                            }
                            if (!DateUtils.isToday(jLJLI)) {
                                this.b.LLLLII(i);
                            } else {
                                AllianceLocalSetting allianceLocalSetting = this.b;
                                allianceLocalSetting.LLLLII(allianceLocalSetting.LLLILZJ() + i);
                            }
                            if (j > 0) {
                                this.b.LLJILJILJ(j);
                            }
                            this.a = c0hy9;
                            boolean zIsBackGround = ActivityLifecycleObserver.getIns().isBackGround();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[refreshAccountRetryStatus]backGround:");
                            sb3.append(zIsBackGround);
                            sb3.append(" todayEnterBackgroundTimes:");
                            sb3.append(this.b.LLLILZJ());
                            sb3.append(" allowEffectTime:");
                            sb3.append(this.a.LIZ);
                            C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb3));
                            if (zIsBackGround && this.b.LLLILZJ() <= this.a.LIZ) {
                                C0HTH.LIZ("AccountDepthsServiceImpl", "[refreshAccountRetryStatus]start task because cur is in background and times is ok");
                                LJJIII("server_account_retry");
                            } else {
                                C0HTH.LIZ("AccountDepthsServiceImpl", "[refreshAccountRetryStatus]not start task");
                            }
                        }
                        return null;
                    }
                }
                C0HTH.LIZ("AccountDepthsServiceImpl", "[startServerAccountRetryTaskForMainProcessInternal]do nothing because both of accountRetryConfig is null");
                this.b.LJLLLL(false);
            }
        }
        return null;
    }
}
