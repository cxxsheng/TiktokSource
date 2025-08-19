package X;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.am.KeepAlive;
import com.bytedance.mira.am.PluginActivityManagerProvider;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0Hpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class BinderC457410Hpw extends AbstractBinderC457420Hpx {
    public final /* synthetic */ PluginActivityManagerProvider b;

    public final void LLJJ() {
        ActivityManager activityManager;
        MiraLogger.LIZ("mira/pam", "PluginAMBinder ensureStubProcessAlive");
        if (this.b.mBusyProcesses.isEmpty() || (activityManager = (ActivityManager) this.b.getContext().getSystemService("activity")) == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().processName);
        }
        Iterator<Map.Entry<String, C457400Hpv>> it2 = this.b.mBusyProcesses.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<String, C457400Hpv> next = it2.next();
            if (!hashSet.contains(next.getKey())) {
                C457400Hpv value = next.getValue();
                value.LJIIL();
                it2.remove();
                this.b.mSpareProcesses.put(next.getKey(), value);
                if (this.b.mBusyProcesses.size() == 0 && Build.VERSION.SDK_INT < 29) {
                    KeepAlive.LIZ();
                }
            }
        }
    }

    public final void LLJJIJIIJIL() {
        MiraLogger.LIZ("mira/pam", "PluginAMBinder scheduleGc");
        ActivityManager activityManager = (ActivityManager) this.b.getContext().getSystemService("activity");
        if (activityManager == null) {
            return;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            ActivityManager.RunningAppProcessInfo next = it.next();
            Set<String> setKeySet = this.b.mBusyProcesses.keySet();
            if (next.uid != Process.myUid() || !setKeySet.contains(next.processName) || next.pid == Process.myPid()) {
                it.remove();
            }
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            int i = runningAppProcessInfo.importance;
            if (i == 1000 || i == 500 || i == 400 || i == 300) {
                MiraLogger.LIZ("mira/pam", "PluginAMBinder doGc");
                C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(runningAppProcessInfo.processName);
                if (c457400Hpv != null) {
                    Iterator it2 = new HashSet(c457400Hpv.LJIIL.entrySet()).iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (entry != null && ((ArrayList) entry.getValue()).size() == 0) {
                            it2.remove();
                            for (ServiceInfo serviceInfo : c457400Hpv.LJIIIIZZ.values()) {
                                if (TextUtils.equals(serviceInfo.name, (CharSequence) entry.getKey())) {
                                    Intent intent = new Intent();
                                    intent.setClassName(serviceInfo.packageName, serviceInfo.name);
                                    this.b.getContext().stopService(intent);
                                }
                            }
                        }
                    }
                    if (c457400Hpv.LJIIJJI.size() == 0 && c457400Hpv.LJIIL.size() == 0 && c457400Hpv.LJIILIIL.size() == 0 && c457400Hpv.LJIILJJIL.size() == 0) {
                        Message messageObtain = Message.obtain();
                        int i2 = c457400Hpv.LIZ;
                        if (i2 == 0) {
                            i2 = runningAppProcessInfo.pid;
                        }
                        messageObtain.what = 16777216 | i2;
                        this.b.mHandler.sendMessageDelayed(messageObtain, 30000L);
                    }
                }
            }
        }
    }

    public BinderC457410Hpw(PluginActivityManagerProvider pluginActivityManagerProvider) {
        this.b = pluginActivityManagerProvider;
    }

    public final void LLJJJ(List<String> list) {
        MiraLogger.LIZ("mira/pam", "PluginAMBinder shareStubProcess");
        C457390Hpu c457390Hpu = this.b.mProcessMap;
        synchronized (c457390Hpu) {
            if (list != null) {
                if (list.size() >= 2) {
                    ((ArrayList) c457390Hpu.LIZIZ).add(list);
                }
            }
        }
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized ServiceInfo LJJIIJZLJL(ServiceInfo serviceInfo) {
        ArrayList<ServiceInfo> arrayList;
        C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(serviceInfo.processName);
        if (c457400Hpv != null && c457400Hpv.LJIIL.containsKey(serviceInfo.name) && (arrayList = c457400Hpv.LJIIL.get(serviceInfo.name)) != null && arrayList.size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PluginAMBinder getTargetService, ");
            sb.append(serviceInfo);
            sb.append(" >>> ");
            sb.append(arrayList.get(0));
            MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb));
            return arrayList.get(0);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PluginAMBinder getTargetService, ");
        sb2.append(serviceInfo);
        sb2.append(" >>> null");
        MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb2));
        return null;
    }

    public final void LLJJI(C457400Hpv c457400Hpv) throws InterruptedException {
        MiraLogger.LIZ("mira/pam", "PluginAMBinder ensureStubProcessDied");
        ActivityManager activityManager = (ActivityManager) this.b.getContext().getSystemService("activity");
        if (activityManager != null && !c457400Hpv.LIZLLL) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (TextUtils.equals(runningAppProcessInfo.processName, c457400Hpv.LIZIZ)) {
                    try {
                        if (!Build.BRAND.toLowerCase().equals("oppo")) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(runningAppProcessInfo.pid);
                            Thread.sleep(50L);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized boolean LJJJLIIL(ServiceInfo serviceInfo) {
        Iterator<C457400Hpv> it = this.b.mBusyProcesses.values().iterator();
        while (it.hasNext()) {
            if (it.next().LJIIIIZZ.get(serviceInfo.name) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PluginAMBinder isStubService, ");
                sb.append(serviceInfo.name);
                sb.append("=true");
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
                return true;
            }
        }
        Iterator<C457400Hpv> it2 = this.b.mSpareProcesses.values().iterator();
        while (it2.hasNext()) {
            if (it2.next().LJIIIIZZ.get(serviceInfo.name) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginAMBinder isStubService, ");
                sb2.append(serviceInfo.name);
                sb2.append("=true");
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb2));
                return true;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PluginAMBinder isStubService, ");
        sb3.append(serviceInfo.name);
        sb3.append("=false");
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb3));
        return false;
    }

    public final synchronized boolean LLJJIII(ActivityInfo activityInfo) {
        Iterator<C457400Hpv> it = this.b.mBusyProcesses.values().iterator();
        while (it.hasNext()) {
            if (it.next().LJII.get(activityInfo.name) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PluginAMBinder isStubActivity, ");
                sb.append(activityInfo.name);
                sb.append("=true");
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
                return true;
            }
        }
        Iterator<C457400Hpv> it2 = this.b.mSpareProcesses.values().iterator();
        while (it2.hasNext()) {
            if (it2.next().LJII.get(activityInfo.name) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginAMBinder isStubActivity, ");
                sb2.append(activityInfo.name);
                sb2.append("=true");
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb2));
                return true;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PluginAMBinder isStubActivity, ");
        sb3.append(activityInfo.name);
        sb3.append("=false");
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb3));
        return false;
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized ServiceInfo LJJLIIIJLJLI(ServiceInfo serviceInfo) {
        ServiceInfo serviceInfoLJIILLIIL;
        ServiceInfo serviceInfoLJIILLIIL2;
        this.b.waitFor();
        LLJJIJIIJIL();
        LLJJ();
        String strLIZ = this.b.mProcessMap.LIZ(serviceInfo.processName);
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = serviceInfo.processName;
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(strLIZ);
            if (c457400Hpv != null && (serviceInfoLJIILLIIL2 = c457400Hpv.LJIILLIIL(serviceInfo)) != null) {
                QmiHandler.removeMessages2(this.b.mHandler, c457400Hpv.LIZ | ViewCompat.MEASURED_STATE_TOO_SMALL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PluginAMBinder selectStubService from mBusyProcesses, ");
                sb.append(serviceInfo);
                sb.append(" <<< ");
                sb.append(serviceInfoLJIILLIIL2);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
                return serviceInfoLJIILLIIL2;
            }
            C457400Hpv c457400Hpv2 = this.b.mSpareProcesses.get(strLIZ);
            if (c457400Hpv2 != null) {
                ServiceInfo serviceInfoLJIILLIIL3 = c457400Hpv2.LJIILLIIL(serviceInfo);
                LLJJI(c457400Hpv2);
                this.b.mSpareProcesses.remove(c457400Hpv2.LIZIZ);
                this.b.mBusyProcesses.put(c457400Hpv2.LIZIZ, c457400Hpv2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginAMBinder selectStubService from mSpareProcesses, ");
                sb2.append(serviceInfo);
                sb2.append(" <<< ");
                sb2.append(serviceInfoLJIILLIIL3);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb2));
                return serviceInfoLJIILLIIL3;
            }
        }
        for (C457400Hpv c457400Hpv3 : this.b.mBusyProcesses.values()) {
            if (c457400Hpv3.LJ(serviceInfo, this.b.mProcessMap) && (serviceInfoLJIILLIIL = c457400Hpv3.LJIILLIIL(serviceInfo)) != null) {
                QmiHandler.removeMessages2(this.b.mHandler, c457400Hpv3.LIZ | ViewCompat.MEASURED_STATE_TOO_SMALL);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PluginAMBinder selectStubService from mBusyProcesses canRunHere, ");
                sb3.append(serviceInfo);
                sb3.append(" <<< ");
                sb3.append(serviceInfoLJIILLIIL);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb3));
                return serviceInfoLJIILLIIL;
            }
        }
        Iterator<Map.Entry<String, C457400Hpv>> it = this.b.mSpareProcesses.entrySet().iterator();
        while (it.hasNext()) {
            C457400Hpv value = it.next().getValue();
            if (value.LJ(serviceInfo, this.b.mProcessMap)) {
                ServiceInfo serviceInfoLJIILLIIL4 = value.LJIILLIIL(serviceInfo);
                LLJJI(value);
                it.remove();
                this.b.mBusyProcesses.put(value.LIZIZ, value);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PluginAMBinder selectStubService from mSpareProcesses to mBusyProcesses, ");
                sb4.append(serviceInfo);
                sb4.append(" <<< ");
                sb4.append(serviceInfoLJIILLIIL4);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb4));
                return serviceInfoLJIILLIIL4;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("PluginAMBinder selectStubService null, ");
        sb5.append(serviceInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb5));
        return null;
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized ActivityInfo LJJLIIJ(ActivityInfo activityInfo) {
        ActivityInfo activityInfoLJIILIIL;
        ActivityInfo activityInfoLJIILIIL2;
        this.b.waitFor();
        LLJJIJIIJIL();
        LLJJ();
        String strLIZ = this.b.mProcessMap.LIZ(activityInfo.processName);
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = activityInfo.processName;
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(strLIZ);
            if (c457400Hpv != null && (activityInfoLJIILIIL2 = c457400Hpv.LJIILIIL(activityInfo)) != null) {
                QmiHandler.removeMessages2(this.b.mHandler, c457400Hpv.LIZ | ViewCompat.MEASURED_STATE_TOO_SMALL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PluginAMBinder selectStubActivity from mBusyProcesses, ");
                sb.append(activityInfo);
                sb.append(" <<< ");
                sb.append(activityInfoLJIILIIL2);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
                return activityInfoLJIILIIL2;
            }
            C457400Hpv c457400Hpv2 = this.b.mSpareProcesses.get(strLIZ);
            if (c457400Hpv2 != null) {
                ActivityInfo activityInfoLJIILIIL3 = c457400Hpv2.LJIILIIL(activityInfo);
                LLJJI(c457400Hpv2);
                this.b.mSpareProcesses.remove(c457400Hpv2.LIZIZ);
                this.b.mBusyProcesses.put(c457400Hpv2.LIZIZ, c457400Hpv2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginAMBinder selectStubActivity from mSpareProcesses, ");
                sb2.append(activityInfo);
                sb2.append(" <<< ");
                sb2.append(activityInfoLJIILIIL3);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb2));
                return activityInfoLJIILIIL3;
            }
        }
        for (C457400Hpv c457400Hpv3 : this.b.mBusyProcesses.values()) {
            if (c457400Hpv3.LJ(activityInfo, this.b.mProcessMap) && (activityInfoLJIILIIL = c457400Hpv3.LJIILIIL(activityInfo)) != null) {
                QmiHandler.removeMessages2(this.b.mHandler, c457400Hpv3.LIZ | ViewCompat.MEASURED_STATE_TOO_SMALL);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PluginAMBinder selectStubActivity from mBusyProcesses canRunHere, ");
                sb3.append(activityInfo);
                sb3.append(" <<< ");
                sb3.append(activityInfoLJIILIIL);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb3));
                return activityInfoLJIILIIL;
            }
        }
        Iterator<Map.Entry<String, C457400Hpv>> it = this.b.mSpareProcesses.entrySet().iterator();
        while (it.hasNext()) {
            C457400Hpv value = it.next().getValue();
            if (value.LJ(activityInfo, this.b.mProcessMap)) {
                ActivityInfo activityInfoLJIILIIL4 = value.LJIILIIL(activityInfo);
                LLJJI(value);
                it.remove();
                this.b.mBusyProcesses.put(value.LIZIZ, value);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PluginAMBinder selectStubActivity from mSpareProcesses to mBusyProcesses, ");
                sb4.append(activityInfo);
                sb4.append(" <<< ");
                sb4.append(activityInfoLJIILIIL4);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb4));
                return activityInfoLJIILIIL4;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("PluginAMBinder selectStubActivity null, ");
        sb5.append(activityInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb5));
        return null;
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized ProviderInfo LLJILJIL(ProviderInfo providerInfo) {
        ProviderInfo providerInfoLJIILJJIL;
        ProviderInfo providerInfoLJIILJJIL2;
        this.b.waitFor();
        LLJJIJIIJIL();
        LLJJ();
        String strLIZ = this.b.mProcessMap.LIZ(providerInfo.processName);
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = providerInfo.processName;
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(strLIZ);
            if (c457400Hpv != null && (providerInfoLJIILJJIL2 = c457400Hpv.LJIILJJIL(providerInfo)) != null) {
                QmiHandler.removeMessages2(this.b.mHandler, c457400Hpv.LIZ | ViewCompat.MEASURED_STATE_TOO_SMALL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PluginAMBinder selectStubProvider from mBusyProcesses, ");
                sb.append(providerInfo);
                sb.append(" <<< ");
                sb.append(providerInfoLJIILJJIL2);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
                return providerInfoLJIILJJIL2;
            }
            C457400Hpv c457400Hpv2 = this.b.mSpareProcesses.get(strLIZ);
            if (c457400Hpv2 != null) {
                ProviderInfo providerInfoLJIILJJIL3 = c457400Hpv2.LJIILJJIL(providerInfo);
                LLJJI(c457400Hpv2);
                this.b.mSpareProcesses.remove(c457400Hpv2.LIZIZ);
                this.b.mBusyProcesses.put(c457400Hpv2.LIZIZ, c457400Hpv2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginAMBinder selectStubProvider from mSpareProcesses, ");
                sb2.append(providerInfo);
                sb2.append(" <<< ");
                sb2.append(providerInfoLJIILJJIL3);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb2));
                return providerInfoLJIILJJIL3;
            }
        }
        for (C457400Hpv c457400Hpv3 : this.b.mBusyProcesses.values()) {
            if (c457400Hpv3.LJ(providerInfo, this.b.mProcessMap) && (providerInfoLJIILJJIL = c457400Hpv3.LJIILJJIL(providerInfo)) != null) {
                QmiHandler.removeMessages2(this.b.mHandler, c457400Hpv3.LIZ | ViewCompat.MEASURED_STATE_TOO_SMALL);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PluginAMBinder selectStubProvider from mBusyProcesses canRunHere, ");
                sb3.append(providerInfo);
                sb3.append(" <<< ");
                sb3.append(providerInfoLJIILJJIL);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb3));
                return providerInfoLJIILJJIL;
            }
        }
        Iterator<Map.Entry<String, C457400Hpv>> it = this.b.mSpareProcesses.entrySet().iterator();
        while (it.hasNext()) {
            C457400Hpv value = it.next().getValue();
            if (value.LJ(providerInfo, this.b.mProcessMap)) {
                ProviderInfo providerInfoLJIILJJIL4 = value.LJIILJJIL(providerInfo);
                LLJJI(value);
                it.remove();
                this.b.mBusyProcesses.put(value.LIZIZ, value);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PluginAMBinder selectStubProvider from mSpareProcesses to mBusyProcesses, ");
                sb4.append(providerInfo);
                sb4.append(" <<< ");
                sb4.append(providerInfoLJIILJJIL4);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb4));
                return providerInfoLJIILJJIL4;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("PluginAMBinder selectStubProvider null, ");
        sb5.append(providerInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb5));
        return null;
    }

    public final synchronized ActivityInfo LLJJIJIL(ActivityInfo activityInfo) {
        ActivityInfo activityInfoLJIILL;
        ActivityInfo activityInfoLJIILL2;
        this.b.waitFor();
        LLJJIJIIJIL();
        LLJJ();
        String strLIZ = this.b.mProcessMap.LIZ(activityInfo.processName);
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = activityInfo.processName;
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(strLIZ);
            if (c457400Hpv != null && (activityInfoLJIILL2 = c457400Hpv.LJIILL(activityInfo)) != null) {
                QmiHandler.removeMessages2(this.b.mHandler, c457400Hpv.LIZ | ViewCompat.MEASURED_STATE_TOO_SMALL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PluginAMBinder selectStubReceiver from mBusyStubProcesses, ");
                sb.append(activityInfo);
                sb.append(" <<< ");
                sb.append(activityInfoLJIILL2);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
                return activityInfoLJIILL2;
            }
            C457400Hpv c457400Hpv2 = this.b.mSpareProcesses.get(strLIZ);
            if (c457400Hpv2 != null) {
                ActivityInfo activityInfoLJIILL3 = c457400Hpv2.LJIILL(activityInfo);
                LLJJI(c457400Hpv2);
                this.b.mSpareProcesses.remove(c457400Hpv2.LIZIZ);
                this.b.mBusyProcesses.put(c457400Hpv2.LIZIZ, c457400Hpv2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginAMBinder selectStubReceiver from mSpareProcesses, ");
                sb2.append(activityInfo);
                sb2.append(" <<< ");
                sb2.append(activityInfoLJIILL3);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb2));
                return activityInfoLJIILL3;
            }
        }
        for (C457400Hpv c457400Hpv3 : this.b.mBusyProcesses.values()) {
            if (c457400Hpv3.LJ(activityInfo, this.b.mProcessMap) && (activityInfoLJIILL = c457400Hpv3.LJIILL(activityInfo)) != null) {
                QmiHandler.removeMessages2(this.b.mHandler, c457400Hpv3.LIZ | ViewCompat.MEASURED_STATE_TOO_SMALL);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PluginAMBinder selectStubReceiver from mBusyProcesses canRunHere, ");
                sb3.append(activityInfo);
                sb3.append(" <<< ");
                sb3.append(activityInfoLJIILL);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb3));
                return activityInfoLJIILL;
            }
        }
        Iterator<Map.Entry<String, C457400Hpv>> it = this.b.mSpareProcesses.entrySet().iterator();
        while (it.hasNext()) {
            C457400Hpv value = it.next().getValue();
            if (value.LJ(activityInfo, this.b.mProcessMap)) {
                ActivityInfo activityInfoLJIILL4 = value.LJIILL(activityInfo);
                LLJJI(value);
                it.remove();
                this.b.mBusyProcesses.put(value.LIZIZ, value);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PluginAMBinder selectStubReceiver from mSpareProcesses to mBusyProcesses, ");
                sb4.append(activityInfo);
                sb4.append(" <<< ");
                sb4.append(activityInfoLJIILL4);
                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb4));
                return activityInfoLJIILL4;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("PluginAMBinder selectStubReceiver null, ");
        sb5.append(activityInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb5));
        return null;
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized void LJIJ(ServiceInfo serviceInfo, ServiceInfo serviceInfo2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginAMBinder serviceCreated, ");
        sb.append(serviceInfo2);
        sb.append(" <<< ");
        sb.append(serviceInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
        C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(serviceInfo.processName);
        if (c457400Hpv != null && !c457400Hpv.LJII(serviceInfo2)) {
            c457400Hpv.LIZLLL(serviceInfo, serviceInfo2);
        }
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized void LJJJJZ(ServiceInfo serviceInfo, ServiceInfo serviceInfo2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginAMBinder serviceDestroy, ");
        sb.append(serviceInfo2);
        sb.append(" <<< ");
        sb.append(serviceInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
        C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(serviceInfo.processName);
        if (c457400Hpv != null) {
            c457400Hpv.LJIIJJI(serviceInfo, serviceInfo2);
        }
        LLJJIJIIJIL();
    }

    public final synchronized void LLJJIJI(ActivityInfo activityInfo, ActivityInfo activityInfo2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginAMBinder receiverFinished, ");
        sb.append(activityInfo2);
        sb.append(" <<< ");
        sb.append(activityInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
        C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(activityInfo.processName);
        if (c457400Hpv != null) {
            c457400Hpv.LJIIJ(activityInfo, activityInfo2);
        }
        LLJJIJIIJIL();
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized void LJJII(ActivityInfo activityInfo, ActivityInfo activityInfo2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginAMBinder activityCreated, ");
        sb.append(activityInfo2);
        sb.append(" <<< ");
        sb.append(activityInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
        C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(activityInfo.processName);
        if (c457400Hpv != null) {
            if (!c457400Hpv.LJI(activityInfo2)) {
                c457400Hpv.LIZ(activityInfo, activityInfo2);
            }
            if (!c457400Hpv.LIZLLL && Build.VERSION.SDK_INT < 29) {
                MiraLogger.LIZ("mira/pam", "KeepAlive start KeepAlive");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(Mira.LIZ, new Intent(Mira.LIZ, (Class<?>) KeepAlive.class));
            }
        }
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized void LJJL(ActivityInfo activityInfo, ActivityInfo activityInfo2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginAMBinder activityDestroy, ");
        sb.append(activityInfo2);
        sb.append(" <<< ");
        sb.append(activityInfo);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
        C457400Hpv c457400Hpv = this.b.mBusyProcesses.get(activityInfo.processName);
        if (c457400Hpv != null) {
            c457400Hpv.LJIIIZ(activityInfo);
        }
        int size = 0;
        for (C457400Hpv c457400Hpv2 : this.b.mBusyProcesses.values()) {
            if (!c457400Hpv2.LIZLLL) {
                size += c457400Hpv2.LJIIJJI.size();
            }
        }
        if (size == 0 && Build.VERSION.SDK_INT < 29) {
            KeepAlive.LIZ();
        }
        LLJJIJIIJIL();
    }

    @Override // X.InterfaceC457520Hq7
    public final synchronized void LJLJJI(ActivityInfo activityInfo, ActivityInfo activityInfo2, Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginAMBinder activityOnNewIntent, ");
        sb.append(activityInfo2.name);
        MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
    
        r4.LIZ = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0054, code lost:
    
        if (r9 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        if (r8 == android.os.Process.myPid()) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
    
        if (r4.LJ != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        r1 = new X.C457430Hpy(r9, r7, r8);
        r9.asBinder().linkToDeath(r1, 0);
        r4.LJ = r1;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PluginAMBinder applicationCreated, linkToDeath from busyProcess, pid = ");
        r1.append(r8);
        r1.append(", ");
        r1.append(r6.packageName);
        com.bytedance.mira.log.MiraLogger.LIZJ("mira/pam", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008f, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PluginAMBinder applicationCreated linkToDeath failed, processRecord = ");
        r1.append(r4);
        com.bytedance.mira.log.MiraLogger.LIZIZ("mira/pam", com.bytedance.memoryx.StringBuilderCache.release(r1), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a6, code lost:
    
        r4 = r5.b.mSpareProcesses.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b0, code lost:
    
        if (r4 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b2, code lost:
    
        r4.LIZ = r8;
        r5.b.mSpareProcesses.remove(r7);
        r5.b.mBusyProcesses.put(r4.LIZIZ, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c4, code lost:
    
        if (r9 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ca, code lost:
    
        if (r8 == android.os.Process.myPid()) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ce, code lost:
    
        if (r4.LJ != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d0, code lost:
    
        r1 = new X.C457430Hpy(r9, r7, r8);
        r9.asBinder().linkToDeath(r1, 0);
        r4.LJ = r1;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PluginAMBinder applicationCreated, linkToDeath from stubProcess, pid = ");
        r1.append(r8);
        r1.append(", ");
        r1.append(r6.packageName);
        com.bytedance.mira.log.MiraLogger.LIZJ("mira/pam", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00fe, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ff, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("PluginAMBinder applicationCreated from mSpareProcesses linkToDeath failed, processRecord = ");
        r1.append(r4);
        com.bytedance.mira.log.MiraLogger.LIZIZ("mira/pam", com.bytedance.memoryx.StringBuilderCache.release(r1), r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0Hpy, android.os.IBinder$DeathRecipient] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0Hpy, android.os.IBinder$DeathRecipient] */
    @Override // X.InterfaceC457520Hq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJJJLL(android.content.pm.ApplicationInfo r6, java.lang.String r7, int r8, X.InterfaceC457490Hq4 r9) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.BinderC457410Hpw.LJJJLL(android.content.pm.ApplicationInfo, java.lang.String, int, X.0Hq4):void");
    }
}
