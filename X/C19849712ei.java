package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.12ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19849712ei {
    public static volatile C19849712ei LJII;
    public Context LIZ;
    public final C19849912ek LIZJ;
    public final C19850412ep LIZLLL;
    public InterfaceC19851912f4 LJ;
    public final C19849412ef LJFF;
    public final Map<Task, CopyOnWriteArraySet<InterfaceC19850612er>> LJI = new HashMap();
    public volatile C19850212en LIZIZ = new C19850212en();

    public static C19849712ei LIZLLL() {
        if (LJII == null) {
            synchronized (C19849712ei.class) {
                if (LJII == null) {
                    LJII = new C19849712ei();
                }
            }
        }
        return LJII;
    }

    public C19849712ei() {
        C19850412ep c19850412ep = C19849512eg.LIZ;
        this.LIZLLL = c19850412ep;
        C19849912ek c19849912ek = new C19849912ek();
        this.LIZJ = c19849912ek;
        ((ArrayList) c19849912ek.LIZ).add(c19850412ep);
        this.LJFF = new C19849412ef();
    }

    public final Set<InterfaceC19850612er> LIZ(Task task) {
        Set<InterfaceC19850612er> set;
        synchronized (this.LJI) {
            set = (Set) ((HashMap) this.LJI).remove(task);
        }
        return set;
    }

    public final Set<InterfaceC19850612er> LIZIZ(Task task) {
        Set<InterfaceC19850612er> set;
        synchronized (this.LJI) {
            set = (Set) ((HashMap) this.LJI).get(task);
        }
        return set;
    }

    public final void LJFF(Task task) {
        if (task != null) {
            C19849412ef c19849412ef = this.LJFF;
            synchronized (c19849412ef.LIZ) {
                c19849412ef.LIZ.remove(task);
            }
            C19849512eg.LIZ.LJFF(task);
            c19849412ef.LIZ();
        }
    }

    public final synchronized void LIZJ(Context context) {
        if (this.LIZ == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            this.LIZ = applicationContext;
            if (applicationContext == null) {
                this.LIZ = context;
            }
            Context context2 = this.LIZ;
            if (context2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, new BroadcastReceiver() { // from class: X.12ej
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context3, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public static void LIZ(Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        Logger.debug();
                        C19849912ek c19849912ek = C19849712ei.LIZLLL().LIZJ;
                        c19849912ek.getClass();
                        Logger.debug();
                        Iterator it = ((ArrayList) c19849912ek.LIZ).iterator();
                        while (it.hasNext()) {
                            InterfaceC19850012el interfaceC19850012el = (InterfaceC19850012el) it.next();
                            if (interfaceC19850012el != null) {
                                interfaceC19850012el.LIZ();
                            }
                        }
                    }
                }, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
        }
    }

    public final void LJ(Task task, InterfaceC19850612er interfaceC19850612er) {
        if (task != null && interfaceC19850612er != null) {
            synchronized (this.LJI) {
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((HashMap) this.LJI).get(task);
                if (copyOnWriteArraySet == null) {
                    copyOnWriteArraySet = new CopyOnWriteArraySet();
                    ((HashMap) this.LJI).put(task, copyOnWriteArraySet);
                }
                copyOnWriteArraySet.add(interfaceC19850612er);
            }
        }
    }
}
