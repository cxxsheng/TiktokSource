package X;

import O.O;
import android.accounts.Account;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.ILaunchObserver;
import com.bytedance.applog.compress.CompressManager;
import com.bytedance.applog.isolate.DataIsolateKey;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.applog.params.CommonParamsWrapper;
import com.bytedance.applog.priority.PriorityCallbackImpl;
import com.bytedance.applog.priority.PriorityWrapper;
import com.bytedance.applog.util.DataObserverHolder;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21664919jo implements InterfaceC21665219jr {
    public static final List<C21664919jo> LJJZ = new CopyOnWriteArrayList();
    public static final AtomicInteger LJJZZI = new AtomicInteger(0);
    public final C21667119kA LIZJ;
    public volatile C21665019jp LJIIJ;
    public volatile C21661419jF LJIIJJI;
    public volatile C21664819jn LJIIL;
    public final C21667019k9 LJIILIIL;
    public volatile boolean LJIILJJIL;
    public volatile InterfaceC21418218l7 LJIILL;
    public volatile Integer LJIILLIIL;
    public volatile AbstractC21666219k1 LJIIZILJ;
    public DataObserverHolder LJIJ;
    public volatile Proxy LJIJI;
    public final C21667719kG LJIJJLI;
    public volatile InterfaceC21659719iy LJIL;
    public final C20469114wQ LJJJJL;
    public volatile Long LJJJJLI;
    public volatile Integer LJJJJLL;
    public volatile C0IC3 LJJJJZ;
    public volatile IBDAccountCallback LJJJJZI;
    public volatile DataIsolateKey LJJJLZIJ;
    public final C21651119ha LJJLL;
    public final C21671119ko LIZ = new C21671119ko();
    public final C21668219kL LIZIZ = new C21668219kL();
    public int LJII = 0;
    public String LJIIIIZZ = "";
    public volatile Application LJIIIZ = null;
    public volatile boolean LJIJJ = true;
    public volatile boolean LJJ = false;
    public volatile boolean LJJI = false;
    public volatile boolean LJJIFFI = true;
    public volatile boolean LJJII = false;
    public final AtomicInteger LJJIII = new AtomicInteger(0);
    public volatile boolean LJJIIJ = false;
    public volatile boolean LJJIIJZLJL = false;
    public volatile boolean LJJIIZ = false;
    public volatile boolean LJJIIZI = false;
    public volatile boolean LJJIJ = true;
    public volatile boolean LJJIJIIJI = false;
    public volatile int LJJIJIIJIL = 5;
    public volatile int LJJIJIL = CameraPositionSearchWaitTime.DEFAULT;
    public volatile boolean LJJIJL = false;
    public volatile HashSet<String> LJJIJLIJ = new HashSet<>();
    public volatile int LJJIL = CameraPositionSearchWaitTime.DEFAULT;
    public volatile int LJJIZ = 20;
    public volatile boolean LJJJ = false;
    public volatile boolean LJJJI = false;
    public volatile boolean LJJJIL = false;
    public volatile boolean LJJJJ = false;
    public volatile boolean LJJJJI = false;
    public volatile int LJJJJIZL = 8;
    public volatile InterfaceC21664419jj LJJJJJ = null;
    public final C21671519ks LJJJJJL = new C21671519ks();
    public volatile boolean LJJJLL = false;
    public volatile JSONObject LJJJZ = null;
    public PriorityWrapper LJJL = null;
    public volatile boolean LJJLI = true;
    public volatile boolean LJJLIIIIJ = false;
    public volatile ConcurrentHashMap<String, String> LJJLIIIJ = new ConcurrentHashMap<>();
    public volatile boolean LJJLIIIJILLIZJL = false;
    public volatile boolean LJJLIIIJJI = false;
    public volatile boolean LJJLIIIJJIZ = true;
    public volatile boolean LJJLIIIJL = true;
    public volatile boolean LJJLIIIJLJLI = false;
    public volatile boolean LJJLIIIJLLLLLLLZ = false;
    public final C21653919i2 LJJLIIJ = new C0H2N<CommonParamsWrapper>() { // from class: X.19i2
        @Override // X.C0H2N
        public final CommonParamsWrapper LIZ(Object[] objArr) {
            return new CommonParamsWrapper(String.valueOf(hashCode()));
        }
    };
    public final AtomicBoolean LJJLJ = new AtomicBoolean(false);
    public final List<String> LJJLJLI = new CopyOnWriteArrayList();
    public final int LJI = LJJZZI.getAndIncrement();
    public final C21668519kO LJJLIL = new C21668519kO();
    public final C21665119jq LJ = new C21665119jq(this);
    public final C21669719ka LJJJLIIL = new C21669719ka(this);
    public final C21663719jc LIZLLL = new C21663719jc(this);
    public final C21671319kq LJFF = new InterfaceC444260HNl(this) { // from class: X.19kq
        public final C21665119jq LIZ;

        {
            this.LIZ = this.LJ;
        }

        @Override // X.InterfaceC444260HNl
        public final String get(String str, Map<String, String> map) {
            return this.LIZ.LJ(0, str, (HashMap) map, null, 0).LIZ;
        }

        @Override // X.InterfaceC444260HNl
        public final byte[] LIZ(String str, Map map, byte[] bArr) {
            return this.LIZ.LJ(1, str, (HashMap) map, bArr, 1).LIZIZ;
        }

        @Override // X.InterfaceC444260HNl
        public final String post(String str, Map map, byte[] bArr) {
            return this.LIZ.LJ(1, str, (HashMap) map, bArr, 0).LIZ;
        }
    };

    @Override // X.InterfaceC21665219jr
    public final void LJJJJJL() {
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLILLLLZI() {
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LJIIJ() {
        return this.LJJI;
    }

    @Override // X.InterfaceC21665219jr
    public final C0IC3 LJIIZILJ() {
        return this.LJJJJZ;
    }

    @Override // X.InterfaceC21665219jr
    public final IBDAccountCallback LJJIZ() {
        return this.LJJJJZI;
    }

    @Override // X.InterfaceC21665219jr
    public final AbstractC21666219k1 LJJJJLL() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LJJLIIIJILLIZJL() {
        return this.LJJ;
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.LJJIIJZLJL;
    }

    @Override // X.InterfaceC21665219jr
    public final Integer LJJLIIJ() {
        return this.LJJJJLL;
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LJJZZIII() {
        return this.LJJII;
    }

    @Override // X.InterfaceC21665219jr
    public final InterfaceC21418218l7 LJLLLL() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LLIIL() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LLILIL() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LLIZ() {
        return this.LJJIIJ;
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LLJI() {
        return this.LJIJJ;
    }

    @Override // X.InterfaceC21665219jr
    public final String getAid() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC21665219jr
    public final String getAppId() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC21665219jr
    public final Context getContext() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJJJ() {
        this.LJIILIIL.getClass();
    }

    @Override // X.InterfaceC21665219jr
    public final InterfaceC466660IBp LLFFF() {
        return this.LJIJJLI.LIZIZ();
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIIIL() {
        DataObserverHolder dataObserverHolder = this.LJIJ;
        if (dataObserverHolder != null) {
            dataObserverHolder.removeAllDataObserver();
        }
    }

    public final int LLJILJILJ() {
        return this.LJJIII.get();
    }

    @Override // X.InterfaceC21665219jr
    public final void onActivityPause() {
        this.LJIILIIL.onActivityPaused(null);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJI() {
        if (this.LJIIL != null) {
            this.LJIIL.LJFF().getClass();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJJLI() {
        if (this.LJIIL != null) {
            this.LJIIL.LJFF().getClass();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LJJJJZI() {
        if (getInitConfig() != null) {
            getInitConfig().getClass();
        }
        return this.LJJIIZ;
    }

    @Override // X.InterfaceC21665219jr
    public final String LJJJLL() {
        C466030I9e c466030I9eLIZJ = this.LJIJJLI.LIZJ();
        if (c466030I9eLIZJ != null) {
            return c466030I9eLIZJ.d;
        }
        return null;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLIL() {
        if (this.LJIIL != null) {
            this.LJIIL.LIZ(false, 21, 0L, null);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final String LJLLL() {
        if (this.LJIIJJI != null) {
            return this.LJIIJJI.LIZLLL();
        }
        return "";
    }

    @Override // X.InterfaceC21665219jr
    public final C21661919jK LJZ() {
        if (this.LJIIL != null) {
            return this.LJIIL.s;
        }
        return null;
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LLIFFJFJJ() {
        return ((C466190I9u) this.LJIJJLI.LIZIZ()).LIZ();
    }

    public final PriorityWrapper LLJILLL() {
        if (this.LJJIIJZLJL) {
            return this.LJJL;
        }
        return null;
    }

    public final boolean LLJJ() {
        C21658919iq initConfig = getInitConfig();
        if (initConfig != null) {
            return initConfig.LJJIIJZLJL;
        }
        return false;
    }

    @Override // X.InterfaceC21665219jr
    public final C21658919iq getInitConfig() {
        if (this.LJIIJ != null) {
            return this.LJIIJ.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC21665219jr
    public final InterfaceC444260HNl getNetClient() {
        InterfaceC444260HNl interfaceC444260HNl = this.LJIIJ.LIZIZ.LJIJI;
        if (interfaceC444260HNl == null) {
            return this.LJFF;
        }
        return interfaceC444260HNl;
    }

    @Override // X.InterfaceC21665219jr
    public final String getOpenUdid() {
        C466030I9e c466030I9eLIZJ = this.LJIJJLI.LIZJ();
        if (c466030I9eLIZJ != null) {
            return c466030I9eLIZJ.c;
        }
        return null;
    }

    @Override // X.InterfaceC21665219jr
    public final String getSessionId() {
        if (this.LJIIL != null) {
            return this.LJIIL.k.LJIIIIZZ;
        }
        return null;
    }

    @Override // X.InterfaceC21665219jr
    public final int LJIJ() {
        if (this.LJIILLIIL != null) {
            return this.LJIILLIIL.intValue();
        }
        if (this.LJIIJ == null) {
            return 0;
        }
        return this.LJIIJ.LJ.getInt("http_monitor_port", 0);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIJI() {
        C0I9S c0i9s;
        Integer numLIZLLL = ((C466190I9u) this.LJIJJLI.LIZIZ()).LIZLLL();
        if (numLIZLLL != null && (c0i9s = (C0I9S) C465940I8v.LIZ(C0I9S.class, String.valueOf(numLIZLLL))) != null) {
            c0i9s.getApi();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLI() {
        this.LJJIJL = false;
        if (this.LJIIL != null) {
            this.LJIIL.f4543m.obtainMessage(26, Boolean.FALSE).sendToTarget();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLL() {
        TransmitHandler transmitHandler;
        if (this.LJIIL != null && (transmitHandler = this.LJIIL.f4543m) != null) {
            transmitHandler.obtainMessage(22, Boolean.TRUE).sendToTarget();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLD() {
        if (this.LJIIL != null) {
            C21664819jn c21664819jn = this.LJIIL;
            QmiHandler.removeMessages2(c21664819jn.f4543m, 14);
            c21664819jn.f4543m.sendEmptyMessage(14);
        }
        this.LJJJJL.LJ(StatsCountKeys.FLUSH_COUNT, 1);
    }

    @Override // X.InterfaceC21665219jr
    public final String LLIIIJ() {
        String str;
        C21667719kG c21667719kG = this.LJIJJLI;
        if (TextUtils.isEmpty(c21667719kG.LJIIIIZZ)) {
            C466030I9e c466030I9eLIZJ = c21667719kG.LIZJ();
            if (c466030I9eLIZJ != null) {
                str = c466030I9eLIZJ.b;
            } else {
                str = null;
            }
            c21667719kG.LJIIIIZZ = str;
        }
        return c21667719kG.LJIIIIZZ;
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIIIZ() {
        TransmitHandler transmitHandler;
        if (this.LJIIL != null && (transmitHandler = this.LJIIL.f4543m) != null) {
            transmitHandler.obtainMessage(22, Boolean.FALSE).sendToTarget();
        }
    }

    public final InterfaceC21652319hm LLJILJIL() {
        if (this.LJJLIIIJJIZ) {
            return LIZIZ(new Object[0]);
        }
        return C21674219lJ.LIZ;
    }

    @Override // X.InterfaceC21665219jr
    public final void flush() {
        if (this.LJJIJ) {
            LLD();
            return;
        }
        if (this.LJIIL != null) {
            this.LJIIL.LJIIIZ(true, null);
        }
        this.LJJJJL.LJ(StatsCountKeys.FLUSH_COUNT, 1);
    }

    @Override // X.InterfaceC21665219jr
    public final InterfaceC1152100fyf getCommonParams() {
        if (this.LJJLIIIJJIZ) {
            return LIZIZ(new Object[0]);
        }
        return C21674219lJ.LIZ;
    }

    @Override // X.InterfaceC21665219jr
    public final JSONObject getHeader() {
        if (this.LJIIJJI == null) {
            this.LJJLIL.LJIILIIL("Init first please to get header", new Object[0]);
            return null;
        }
        return this.LJIIJJI.LIZ();
    }

    @Override // X.InterfaceC21665219jr
    public final String getSsid() {
        String str;
        C21667719kG c21667719kG = this.LJIJJLI;
        if (TextUtils.isEmpty(c21667719kG.LJIIIZ)) {
            C466030I9e c466030I9eLIZJ = c21667719kG.LIZJ();
            if (c466030I9eLIZJ != null) {
                str = c466030I9eLIZJ.e;
            } else {
                str = null;
            }
            c21667719kG.LJIIIZ = str;
        }
        return c21667719kG.LJIIIZ;
    }

    @Override // X.InterfaceC21665219jr
    public final String getUserID() {
        if (this.LJIIL != null) {
            return String.valueOf(this.LJIIL.k.LIZ);
        }
        return null;
    }

    @Override // X.InterfaceC21665219jr
    public final void stop() {
        this.LJJLIL.LIZLLL(0, null, "System stop!", new Object[0]);
        if (this.LJIILJJIL) {
            this.LJIILJJIL = false;
        }
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LIZLLL() {
        C0I9S c0i9s;
        Integer numLIZLLL = ((C466190I9u) this.LJIJJLI.LIZIZ()).LIZLLL();
        if (numLIZLLL != null && (c0i9s = (C0I9S) C465940I8v.LIZ(C0I9S.class, String.valueOf(numLIZLLL))) != null) {
            return c0i9s.LIZLLL();
        }
        return false;
    }

    @Override // X.InterfaceC21665219jr
    public final Map<String, String> LJI() {
        C0IBO c0ibo;
        C466190I9u c466190I9u = (C466190I9u) this.LJIJJLI.LIZIZ();
        if (c466190I9u.LIZJ() && c466190I9u.LIZ != null && (c0ibo = (C0IBO) C465940I8v.LIZ(C0IBO.class, String.valueOf(c466190I9u.LIZ.LIZ))) != null) {
            return c0ibo.LJI();
        }
        return null;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIIZ() {
        if (this.LJIIL != null) {
            C21664819jn c21664819jn = this.LJIIL;
            TransmitHandler transmitHandler = c21664819jn.f4543m;
            if (transmitHandler != null) {
                QmiHandler.removeMessages2(transmitHandler, 28);
                c21664819jn.f4543m.sendEmptyMessage(28);
                return;
            }
            return;
        }
        this.LJJLIL.LJIILLIIL(null, "init priority failed for not init engine!", null, new Object[0]);
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LJJJJIZL() {
        this.LJIJJLI.LIZIZ().getClass();
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdinstall.nu.NUModeServiceImpl") != null) {
                return true;
            }
            return false;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.BdInstallInstance", "isNewUserModeAvailable", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // X.InterfaceC21665219jr
    public final String getAbSdkVersion() {
        if (this.LJIIL == null) {
            return null;
        }
        long jLongValue = this.LJIIL.k.LIZ;
        IBDAccountCallback iBDAccountCallback = this.LJJJJZI;
        if (iBDAccountCallback != null) {
            jLongValue = ((Long) iBDAccountCallback.getOdinUserInfo().second).longValue();
        }
        return LLJIJIL(String.valueOf(jLongValue));
    }

    @Override // X.InterfaceC21665219jr
    public final boolean isNewUser() {
        C466190I9u c466190I9u = (C466190I9u) this.LJIJJLI.LIZIZ();
        Context contextLJ = c466190I9u.LJ();
        if (contextLJ == null) {
            return false;
        }
        return c466190I9u.LJII.LIZIZ(contextLJ).LJFF();
    }

    @Override // X.InterfaceC21665219jr
    public final void start() {
        if (!this.LJIILJJIL) {
            this.LJIILJJIL = true;
            C21664819jn c21664819jn = this.LJIIL;
            if (!c21664819jn.o) {
                c21664819jn.o = true;
                c21664819jn.f4543m.sendEmptyMessage(1);
                c21664819jn.f4543m.sendEmptyMessageDelayed(2, 200L);
            }
            this.LJJLIL.LIZLLL(0, null, "System start!", new Object[0]);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppLogInstance{id:");
        sb.append(this.LJI);
        sb.append(";appId:");
        sb.append(this.LJIIIIZZ);
        sb.append("}@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21665219jr
    public final String getDid() {
        String did;
        C466030I9e c466030I9eLIZIZ;
        C21667719kG c21667719kG = this.LJIJJLI;
        if (TextUtils.isEmpty(c21667719kG.LJII)) {
            C466190I9u c466190I9u = (C466190I9u) c21667719kG.LIZIZ();
            if (c466190I9u.LIZ != null && c466190I9u.LIZ.LIZJ != null) {
                did = c466190I9u.LJII.LIZIZ(c466190I9u.LIZ.LIZJ).getDid();
            } else {
                C0I9Q.LIZIZ("BDInstall#getDid error, not init yet!");
                Context contextLJ = c466190I9u.LJ();
                did = null;
                if (contextLJ != null && (c466030I9eLIZIZ = c466190I9u.LJIIJJI.LIZIZ(contextLJ)) != null) {
                    did = c466030I9eLIZIZ.a;
                }
            }
            c21667719kG.LJII = did;
        }
        return c21667719kG.LJII;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.19i2] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.19kq] */
    public C21664919jo() {
        ((CopyOnWriteArrayList) LJJZ).add(this);
        this.LIZJ = new C21667119kA(this);
        this.LJIJJLI = new C21667719kG(this);
        this.LJIILIIL = new C21667019k9(this);
        this.LJJJJL = new C20469114wQ();
        this.LJJLL = new C21651119ha();
    }

    @Override // X.InterfaceC21665219jr
    public final void LJFF(boolean z) {
        this.LJJIIJZLJL = z;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIIL(boolean z) {
        this.LJJLIIIJLJLI = z;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIJJ(IBDAccountCallback iBDAccountCallback) {
        this.LJJJJZI = iBDAccountCallback;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIFFI(boolean z) {
        this.LJJJJI = z;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIII(boolean z) {
        this.LJJLI = z;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJJL(InterfaceC21659719iy interfaceC21659719iy) {
        this.LJIL = interfaceC21659719iy;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJLIIL(boolean z) {
        this.LJJLIIIJLLLLLLLZ = z;
    }

    @Override // X.InterfaceC21665219jr
    public final void LLFZ(InterfaceC21418218l7 interfaceC21418218l7) {
        this.LJIILL = interfaceC21418218l7;
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIIZ(C0IC3 c0ic3) {
        this.LJJJJZ = c0ic3;
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIL(InterfaceC21664419jj interfaceC21664419jj) {
        this.LJJJJJ = interfaceC21664419jj;
    }

    @Override // X.InterfaceC21665219jr
    public final void LLILL(DataIsolateKey dataIsolateKey) {
        this.LJJJLZIJ = dataIsolateKey;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJJZ(String str) {
        ((CopyOnWriteArrayList) this.LJJLJLI).add(str);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLL(IDataObserver iDataObserver) {
        DataObserverHolder dataObserverHolder = this.LJIJ;
        if (dataObserverHolder != null) {
            dataObserverHolder.removeDataObserver(iDataObserver);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJZ(InterfaceC21673319lA interfaceC21673319lA) {
        this.LIZIZ.LIZ(0, interfaceC21673319lA);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLIIIL(String str) {
        ((CopyOnWriteArrayList) this.LJJLJLI).remove(str);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLLI(String str) {
        LJJJJ("touch_point", str);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIIII(int i) {
        this.LJJIJIIJIL = Math.max(i, 1);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIIJLIL(boolean z) {
        this.LJJLL.LIZ = z;
    }

    @Override // X.InterfaceC21665219jr
    public final void onActivityResumed(Activity activity) {
        if (activity != null) {
            this.LJIILIIL.onActivityResumed(activity);
        }
    }

    @Override // X.InterfaceC21665219jr
    public void onEventV3(String str) {
        LLJJI(str, null);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIIIIZZ(String id) {
        C21651119ha c21651119ha = this.LJJLL;
        c21651119ha.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        c21651119ha.LIZIZ = id;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIILLIIL(boolean z) {
        this.LJJLIIIJILLIZJL = z;
        this.LJJJJL.LJIILIIL("event_param_control_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJ(boolean z) {
        this.LJJLIIIJJI = z;
        this.LJJJJL.LJIILIIL("custom_header_control_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIIZI(int i) {
        this.LJIILLIIL = Integer.valueOf(i);
        this.LJJJJL.LJIIL(i, "http_monitor_port");
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIJIIJIL(boolean z) {
        this.LJJJJL.a.LIZJ(z);
        this.LJJJJL.LJIILIIL("monitor_debug_mode", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJIL(boolean z) {
        this.LJJJI = z;
        this.LJJJJL.LJIILIIL("terminate_immediately_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJLZIJ(boolean z) {
        this.LJJJJ = z;
        this.LJJJJL.LJIILIIL("bdinstall_event_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJZ(boolean z) {
        this.LJJIIJ = z;
        this.LJJJJL.LJIILIIL("priority_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJL(boolean z) {
        this.LJJJIL = z;
        this.LJJJJL.LJIILIIL("pack_launch_desc", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLIIIIJ(boolean z) {
        this.LJJLIIIJL = z;
        this.LJJJJL.LJIILIIL("flush_threshold_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLIIIJ(boolean z) {
        this.LJJIIZ = z;
        this.LJJJJL.LJIILIIL("bg_session_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLIIIJL(boolean z) {
        this.LJJIJ = z;
        this.LJJJJL.LJIILIIL("flush_async_default_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLIIIJLJLI(InterfaceC21672819l5 interfaceC21672819l5) {
        C21671119ko c21671119ko = this.LIZ;
        if (interfaceC21672819l5 != null) {
            c21671119ko.a.remove(interfaceC21672819l5);
        } else {
            c21671119ko.getClass();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLJLI(boolean z) {
        this.LJIILIIL.h = z;
        this.LJJJJL.LJIILIIL("track_resume_event_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJZZI(boolean z) {
        this.LJJLIIIIJ = z;
        this.LJJJJL.LJIILIIL("event_forward_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJZL(InterfaceC21664519jk interfaceC21664519jk) {
        C21671519ks c21671519ks = this.LJJJJJL;
        if (interfaceC21664519jk == null) {
            c21671519ks.getClass();
        } else {
            c21671519ks.LIZ.add(interfaceC21664519jk);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLFF(ILaunchObserver iLaunchObserver) {
        C21669719ka c21669719ka = this.LJJJLIIL;
        if (iLaunchObserver != null) {
            c21669719ka.LIZIZ.remove(iLaunchObserver);
        } else {
            c21669719ka.getClass();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLFII(boolean z) {
        this.LJJIJIIJI = z;
        this.LJJJJL.LJIILIIL("insert_event_opt_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIIIILZ(InterfaceC21672819l5 interfaceC21672819l5) {
        C21671119ko c21671119ko = this.LIZ;
        if (interfaceC21672819l5 != null) {
            c21671119ko.a.add(interfaceC21672819l5);
        } else {
            c21671119ko.getClass();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIILII(boolean z) {
        this.LJJJ = z;
        this.LJJJJL.LJIILIIL("migrate_old_applog_data_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLILLJJLI(int i) {
        this.LJJIJIL = Math.max(i, 100);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLILLL(ILaunchObserver iLaunchObserver) {
        C21669719ka c21669719ka = this.LJJJLIIL;
        if (iLaunchObserver != null) {
            c21669719ka.LIZIZ.add(iLaunchObserver);
        } else {
            c21669719ka.getClass();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLILZLL(boolean z) {
        this.LJJIIZI = z;
        this.LJJJJL.LJIILIIL("bg_session_report_after_pause_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIZLLLIL(boolean z) {
        this.LJJJLL = z;
        this.LJJJJL.LJIILIIL("isolate_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void setPageName(String name) {
        C21651119ha c21651119ha = this.LJJLL;
        c21651119ha.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        c21651119ha.LIZJ = name;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJ(boolean z) {
        if (this.LJIIL != null) {
            this.LJIIL.LIZ(z, 18, 0L, null);
        }
        this.LJJJJL.LJIILIIL("child_mode", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIIIZ(boolean z) {
        this.LJJIFFI = z;
        this.LJJJJL.LJIILIIL("tourist_mode_event_enable", z);
        LLJJIJI(Boolean.valueOf(z), "游客模式采集事件");
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIIJJI(boolean z) {
        this.LJJLIIIJJIZ = z;
        if (!this.LJJLIIIJJIZ) {
            LIZIZ(new Object[0]).LIZJ();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIILJJIL(boolean z) {
        this.LJJ = z;
        LLJJIJI(Boolean.valueOf(z), "采集USER ID");
        this.LJJJJL.LJIILIIL("event_uid_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIILL(int i) {
        boolean z;
        this.LJJJJLL = Integer.valueOf(i);
        C20469114wQ c20469114wQ = this.LJJJJL;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        c20469114wQ.LJIILIIL("disable_personalization_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIIJ(boolean z) {
        this.LJJII = z;
        LLJJIJI(Boolean.valueOf(z), "DAU虚高修复");
        this.LJJJJL.LJIILIIL("dau_fix", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIJ(boolean z) {
        this.LJJI = z;
        this.LJJJJL.LJIILIIL("tourist_mode", z);
        LLJJIJI(Boolean.valueOf(z), "游客模式");
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIL(Proxy proxy) {
        boolean z;
        this.LJIJI = proxy;
        if (proxy != null) {
            z = true;
        } else {
            z = false;
        }
        LLJJIJI(Boolean.valueOf(z), "HTTP代理");
    }

    @Override // X.InterfaceC21665219jr
    public final synchronized void LJJLIIIJJIZ(IDataObserver iDataObserver) {
        if (this.LJIJ == null) {
            this.LJIJ = new DataObserverHolder();
        }
        this.LJIJ.addDataObserver(iDataObserver);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLJJI(int i) {
        this.LJJJJIZL = Math.min(Math.max(1, i), 8);
        this.LJJJJL.LJIIL(i, "max_request_once_report");
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLJJLL(HashMap<String, Object> map) {
        C21667719kG c21667719kG = this.LJIJJLI;
        if (c21667719kG.LIZJ != null) {
            c21667719kG.LIZJ.LIZ(map);
        } else {
            c21667719kG.LJFF.putAll(map);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLZ(boolean z) {
        if (this.LJIIL != null) {
            this.LJIIL.f4543m.obtainMessage(27, Boolean.valueOf(z)).sendToTarget();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LL(int i) {
        C21667119kA c21667119kA = this.LIZJ;
        c21667119kA.getClass();
        c21667119kA.LIZJ = Math.min(i, CameraPositionSearchWaitTime.DEFAULT);
        this.LJJJJL.LJIIL(i, "max_cache_event_num");
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIIJI(InterfaceC466680IBr interfaceC466680IBr) {
        C466190I9u c466190I9u = (C466190I9u) this.LJIJJLI.LIZIZ();
        if (c466190I9u.LIZJ()) {
            C466200I9v c466200I9v = c466190I9u.LJIIIIZZ;
            if (c466200I9v.LIZ == null && interfaceC466680IBr != null) {
                c466200I9v.LIZ = interfaceC466680IBr;
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLILZIL(boolean z) {
        long j;
        this.LJIJJ = z;
        C20469114wQ c20469114wQ = this.LJJJJL;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        c20469114wQ.LJIIL(j, "encrypt_enable");
    }

    @Override // X.InterfaceC21665219jr
    public void onEvent(String str) {
        onEvent("event_v1", str, null, 0L, 0L, null);
    }

    @Override // X.InterfaceC21665219jr
    public final void LIZ(Context context) {
        String name;
        if (context instanceof Activity) {
            context.hashCode();
            onActivityResumed((Activity) context);
            return;
        }
        C21668519kO c21668519kO = this.LJJLIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume context: ");
        if (context == null) {
            name = "null";
        } else {
            name = context.getClass().getName();
        }
        sb.append(name);
        c21668519kO.LJIILLIIL(null, StringBuilderCache.release(sb), null, new Object[0]);
    }

    @Override // X.InterfaceC21665219jr
    public final void LIZIZ(Account account) {
        C21667719kG c21667719kG = this.LJIJJLI;
        c21667719kG.getClass();
        synchronized (C21667719kG.class) {
            if (c21667719kG.LIZ != null) {
                c21667719kG.LIZ.LJJIIZ = account;
            } else {
                C466190I9u c466190I9u = (C466190I9u) c21667719kG.LIZIZ();
                Context contextLJ = c466190I9u.LJ();
                if (contextLJ != null) {
                    c466190I9u.LJII.LIZIZ(contextLJ).LIZIZ(account);
                }
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LIZJ(Context context) {
        String name;
        if (context instanceof Activity) {
            onActivityPause();
            return;
        }
        C21668519kO c21668519kO = this.LJJLIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause context: ");
        if (context == null) {
            name = "null";
        } else {
            name = context.getClass().getName();
        }
        sb.append(name);
        c21668519kO.LJIILLIIL(null, StringBuilderCache.release(sb), null, new Object[0]);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJI(boolean z) {
        if (z) {
            AtomicInteger atomicInteger = this.LJJIII;
            atomicInteger.set(atomicInteger.get() | 2);
        } else {
            AtomicInteger atomicInteger2 = this.LJJIII;
            atomicInteger2.set(atomicInteger2.get() & (-3));
        }
        LLJJIJI(Boolean.valueOf(z), "Tea还原采样");
        this.LJJJJL.LJIILIIL("tea_sample_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIIJZLJL(boolean z) {
        if (z) {
            AtomicInteger atomicInteger = this.LJJIII;
            atomicInteger.set(atomicInteger.get() | 1);
        } else {
            AtomicInteger atomicInteger2 = this.LJJIII;
            atomicInteger2.set(atomicInteger2.get() & (-2));
        }
        LLJJIJI(Boolean.valueOf(z), "事件采样");
        this.LJJJJL.LJIILIIL("normal_sample_enable", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIJIL(String str) {
        if (this.LJIIL != null) {
            C21664819jn c21664819jn = this.LJIIL;
            String strLIZLLL = c21664819jn.h.LIZLLL();
            if ((TextUtils.isEmpty(str) && !TextUtils.isEmpty(strLIZLLL)) || (!TextUtils.isEmpty(str) && !TextUtils.equals(str, strLIZLLL))) {
                c21664819jn.LIZLLL(str);
            }
            c21664819jn.h.LIZLLL.LJIIZILJ = str;
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJ(boolean z) {
        C0I9S c0i9s;
        Integer numLIZLLL = ((C466190I9u) this.LJIJJLI.LIZIZ()).LIZLLL();
        if (numLIZLLL != null && (c0i9s = (C0I9S) C465940I8v.LIZ(C0I9S.class, String.valueOf(numLIZLLL))) != null) {
            c0i9s.getApi();
        }
        LLJJIJI(Boolean.valueOf(z), "新用户模式");
        this.LJJJJL.LJIILIIL("new_user_mode", z);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLIIIJJI(long j) {
        if (this.LJIIL != null && this.LJIIL.k != null) {
            if (this.LJIIL.k.LIZ != j) {
                this.LJIIL.k.LIZ = j;
                return;
            }
            return;
        }
        this.LJJJJLI = Long.valueOf(j);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLIIL(InterfaceC21673319lA interfaceC21673319lA) {
        C21668219kL c21668219kL = this.LIZIZ;
        if (interfaceC21673319lA != null) {
            Iterator it = ((ConcurrentHashMap) c21668219kL.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((Map.Entry) it.next()).getValue();
                if (copyOnWriteArraySet != null && copyOnWriteArraySet.contains(interfaceC21673319lA)) {
                    copyOnWriteArraySet.remove(interfaceC21673319lA);
                }
            }
            return;
        }
        c21668219kL.getClass();
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLJL(String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            C21667719kG c21667719kG = this.LJIJJLI;
            if (c21667719kG.LIZJ != null) {
                C0IEF c0ief = c21667719kG.LIZJ;
                JSONObject jSONObjectLIZIZ = c0ief.LIZIZ();
                if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.has(str)) {
                    jSONObjectLIZIZ.remove(str);
                    JSONObject jSONObject = new JSONObject();
                    C12ZC.LJ(jSONObject, jSONObjectLIZIZ);
                    c0ief.LIZLLL(jSONObject);
                    return;
                }
                return;
            }
            c21667719kG.LJFF.remove(str);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLJLLL(C0I9R c0i9r) {
        if (getInitConfig() == null && this.LJJLJ.compareAndSet(false, true)) {
            C21675219lT.LIZ.add(new C466700IBt(c0i9r));
            LLJILJIL().LIZIZ();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LJLLILLLL(String str) {
        C21663319jY c21663319jY;
        if (LLJILJILJ() == 0 || this.LJIIL == null) {
            return false;
        }
        C21664819jn c21664819jn = this.LJIIL;
        if (c21664819jn.s == null || c21664819jn.c.LLJILJILJ() == 0) {
            return false;
        }
        C21661919jK c21661919jK = c21664819jn.s;
        C21654119i4 c21654119i4 = c21661919jK.LIZ;
        if (c21661919jK.LIZJ != null) {
            c21663319jY = c21661919jK.LIZJ;
        } else {
            c21661919jK.LIZJ = new C21663319jY(c21661919jK);
            c21663319jY = c21661919jK.LIZJ;
        }
        return c21654119i4.LIZIZ(c21663319jY, str, null);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLIILZL(C21659119is c21659119is) {
        if (this.LJIIL != null) {
            C21664819jn c21664819jn = this.LJIIL;
            c21664819jn.l = c21659119is;
            InterfaceC21661619jH interfaceC21661619jH = c21664819jn.a;
            C0IBU c0ibu = c21659119is.LJ;
            C466190I9u c466190I9u = (C466190I9u) ((C21667719kG) interfaceC21661619jH).LIZIZ();
            Context contextLJ = c466190I9u.LJ();
            if (contextLJ != null) {
                c466190I9u.LJII.LIZIZ(contextLJ).LIZ(c0ibu);
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLILLIZIL(Map<String, String> map) {
        C466030I9e c466030I9eLIZJ = this.LJIJJLI.LIZJ();
        if (c466030I9eLIZJ != null) {
            String str = c466030I9eLIZJ.a;
            if (!TextUtils.isEmpty(str)) {
                map.put("device_id", str);
            }
            String str2 = c466030I9eLIZJ.b;
            if (!TextUtils.isEmpty(str2)) {
                map.put("install_id", str2);
            }
            String str3 = c466030I9eLIZJ.c;
            if (!TextUtils.isEmpty(str3)) {
                map.put("openudid", str3);
            }
            String str4 = c466030I9eLIZJ.d;
            if (!TextUtils.isEmpty(str4)) {
                map.put("clientudid", str4);
            }
        }
    }

    public final String LLJIJIL(String str) {
        if (this.LJIL != null) {
            InterfaceC1270690j3w interfaceC1270690j3w = C21658819ip.LJIJJ;
            if (interfaceC1270690j3w == null) {
                return null;
            }
            return ((C1270710j3y) interfaceC1270690j3w).LIZ(str);
        }
        if (this.LJIIJJI == null) {
            return null;
        }
        C21665019jp c21665019jp = this.LJIIJJI.LIZLLL;
        if (c21665019jp.LJIILLIIL == null) {
            c21665019jp.LJIILLIIL = c21665019jp.LIZJ.getString("ab_sdk_version", "");
        }
        return c21665019jp.LJIILLIIL;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJII(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C21667719kG c21667719kG = this.LJIJJLI;
        Application application = this.LJIIIZ;
        c21667719kG.getClass();
        synchronized (C21667719kG.class) {
            if (c21667719kG.LIZ != null) {
                c21667719kG.LIZ.LJJIIJ = jSONObject;
            } else {
                C466190I9u c466190I9u = (C466190I9u) c21667719kG.LIZIZ();
                c466190I9u.getClass();
                if (application == null) {
                    C0I9Q.LIZIZ("context is null when setAppTrack");
                } else {
                    HashMap map = new HashMap();
                    map.put("app_track", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    c466190I9u.LJII.LIZIZ(application).LJIIIZ(application, map, false);
                }
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJJI(String str) {
        if (this.LJIIJJI != null) {
            C21661419jF c21661419jF = this.LJIIJJI;
            synchronized (c21661419jF) {
                Set setLIZJ = C21661419jF.LIZJ(c21661419jF.LIZLLL.LIZJ());
                Set setLIZJ2 = C21661419jF.LIZJ(c21661419jF.LJ.optString("ab_sdk_version"));
                setLIZJ2.removeAll(setLIZJ);
                setLIZJ2.addAll(C21661419jF.LIZJ(str));
                C21665019jp c21665019jp = c21661419jF.LIZLLL;
                c21665019jp.LJIILIIL.LJJLIL.LJFF(0, C21665019jp.LJIJJLI, "setExternalAbVersion: {}", str);
                c21665019jp.LIZJ.edit().putString("external_ab_version", str).apply();
                c21665019jp.LJFF = null;
                StringBuilder sb = new StringBuilder();
                Iterator it = ((HashSet) setLIZJ2).iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    if (it.hasNext()) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                c21661419jF.LJI(sb.toString());
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLLJ(long j) {
        if (this.LJIIL != null) {
            C21664819jn c21664819jn = this.LJIIL;
            if (c21664819jn.j != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = ((ArrayList) c21664819jn.j).iterator();
                long jCurrentTimeMillis2 = j;
                while (it.hasNext()) {
                    AbstractC21662819jT abstractC21662819jT = (AbstractC21662819jT) it.next();
                    if (abstractC21662819jT instanceof C21663819jd) {
                        C21663819jd c21663819jd = (C21663819jd) abstractC21662819jT;
                        if (jCurrentTimeMillis2 > 0) {
                            c21663819jd.LJIIIZ = jCurrentTimeMillis2;
                        }
                        try {
                            c21663819jd.LIZJ(12);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.app1.eng.Engine", "forceTimeoutReportSync", "java/lang/Throwable", ProfileManager.VERSION);
                            c21664819jn.c.LJJLIL.LJIILLIIL(C21664819jn.y, "force report by sender:{} failed", null, c21663819jd.LJIIIIZZ, th);
                        }
                        c21663819jd.LJIIIZ = 0L;
                        if (j > 0) {
                            jCurrentTimeMillis2 = j - (System.currentTimeMillis() - jCurrentTimeMillis);
                            if (jCurrentTimeMillis2 <= 0) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLI(String str) {
        C21667719kG c21667719kG = this.LJIJJLI;
        Application application = this.LJIIIZ;
        c21667719kG.getClass();
        synchronized (C21667719kG.class) {
            if (c21667719kG.LIZ != null) {
                c21667719kG.LIZ.LJJIFFI = str;
            } else {
                C466190I9u c466190I9u = (C466190I9u) c21667719kG.LIZIZ();
                c466190I9u.getClass();
                if (application == null) {
                    C0I9Q.LIZIZ("context is null when setUserAgent");
                } else {
                    HashMap map = new HashMap();
                    map.put("user_agent", str);
                    c466190I9u.LJII.LIZIZ(application).LJIIIZ(application, map, false);
                }
            }
        }
    }

    public final void LLJJIII(AbstractC21665319js abstractC21665319js) {
        C21674819lP c21674819lP;
        int size;
        abstractC21665319js.f4545m = this.LJIIIIZZ;
        C21651119ha c21651119ha = this.LJJLL;
        if (c21651119ha.LIZ) {
            c21674819lP = new C21674819lP(c21651119ha.LIZIZ, c21651119ha.LIZJ, c21651119ha.LIZLLL);
        } else {
            c21674819lP = null;
        }
        abstractC21665319js.u = c21674819lP;
        if ((abstractC21665319js instanceof C21665519ju) || (abstractC21665319js instanceof C21665819jx) || (abstractC21665319js instanceof C21666119k0)) {
            this.LJJJJL.LJ(StatsCountKeys.COLLECT_EVENT_COUNT, 1);
            int iLIZ = C21667419kD.LIZ(this.LJJJJL, abstractC21665319js);
            abstractC21665319js.s = iLIZ;
            if (iLIZ > 0) {
                C21667419kD.LIZIZ(this.LJJJJL, EventStage.PRE_PROCESS_START, abstractC21665319js);
            }
        }
        if (!this.LIZIZ.LIZIZ(1)) {
            try {
                if (abstractC21665319js instanceof C21665819jx) {
                    C21665819jx c21665819jx = (C21665819jx) abstractC21665319js;
                    this.LIZIZ.onEvent(1, c21665819jx.x, c21665819jx.y, c21665819jx.z, c21665819jx.B, c21665819jx.C, c21665819jx.A);
                } else if (abstractC21665319js instanceof C21665519ju) {
                    C21665519ju c21665519ju = (C21665519ju) abstractC21665319js;
                    this.LIZIZ.LIZJ(1, c21665519ju.z, c21665519ju.x);
                } else if (abstractC21665319js instanceof C21666119k0) {
                    C21666119k0 c21666119k0 = (C21666119k0) abstractC21665319js;
                    this.LIZIZ.onMiscEvent(1, c21666119k0.y, c21666119k0.x);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.AppLogInstance", "notifyEventObserverBeforeReceive", "java/lang/Throwable", ProfileManager.VERSION);
                this.LJJLIL.LJI(4, "notify event observer before receive failed", th, new Object[0]);
                this.LJJJJL.LJIIJJI("notify event observer before receive failed", th, true);
            }
        }
        long length = 0;
        if (this.LJIIL == null) {
            this.LIZJ.LIZ(abstractC21665319js);
            if (abstractC21665319js.s > 0) {
                C21667419kD.LIZIZ(this.LJJJJL, EventStage.CACHED_BEFORE_HANDLE, abstractC21665319js);
            }
        } else {
            C21664819jn c21664819jn = this.LJIIL;
            c21664819jn.getClass();
            if (abstractC21665319js.b == 0) {
                c21664819jn.c.LJJLIL.LJIILLIIL(C21664819jn.y, "receive zero ts", null, new Object[0]);
            }
            synchronized (c21664819jn.f) {
                size = c21664819jn.f.size();
                c21664819jn.f.add(abstractC21665319js);
            }
            if (abstractC21665319js.s > 0) {
                C21667419kD.LIZIZ(c21664819jn.c.LJJJJL, EventStage.DATA_LIST_ADDED, abstractC21665319js);
            }
            boolean z = abstractC21665319js instanceof C21666419k3;
            if (c21664819jn.c.LJJIJIIJI) {
                if (!z && (size + 1) % c21664819jn.c.LJJIJIIJIL != 0) {
                    if (!QmiHandler.hasMessages2(c21664819jn.f4543m, 4)) {
                        c21664819jn.f4543m.sendEmptyMessageDelayed(4, c21664819jn.c.LJJIJIL);
                    }
                } else {
                    QmiHandler.removeMessages2(c21664819jn.f4543m, 4);
                    c21664819jn.f4543m.sendEmptyMessage(4);
                }
            } else if (size % 5 == 0 || z) {
                QmiHandler.removeMessages2(c21664819jn.f4543m, 4);
                if (size == 0 && !z) {
                    c21664819jn.f4543m.sendEmptyMessageDelayed(4, 200L);
                } else {
                    c21664819jn.f4543m.sendEmptyMessage(4);
                }
            }
            if (abstractC21665319js.s > 0) {
                C21667419kD.LIZIZ(c21664819jn.c.LJJJJL, EventStage.PRE_PROCESS_END, abstractC21665319js);
            }
            if (z) {
                C21667919kI c21667919kI = c21664819jn.w;
                c21667919kI.getClass();
                if (((C21666419k3) abstractC21665319js).x > 0) {
                    c21667919kI.b.sendEmptyMessageDelayed(9999, 500L);
                    c21667919kI.d = Math.max(0, c21667919kI.d - 1);
                } else {
                    QmiHandler.removeMessages2(c21667919kI.b, 9999);
                    c21667919kI.d++;
                    if (c21667919kI.c) {
                        c21667919kI.c = false;
                        c21667919kI.a.LJJLIL.LJ("App first to frontend...", new Object[0]);
                    }
                    if (c21667919kI.e) {
                        c21667919kI.e = false;
                        c21667919kI.a.LJJLIL.LJ("App back to frontend...", new Object[0]);
                        if (c21667919kI.a.getInitConfig() != null) {
                            c21667919kI.a.getInitConfig().getClass();
                        }
                    }
                }
            }
        }
        if (C12ZC.LJIIIIZZ(abstractC21665319js.LJIIIZ())) {
            length = 0 + r1.length();
        }
        if (C12ZC.LJIIIIZZ(abstractC21665319js.LJIIIIZZ())) {
            length += r1.length();
        }
        if (length > Config.DEFAULT_MAX_FILE_LENGTH) {
            this.LJJJJL.LJIIJJI("receive data too big (>1MB)", new Throwable(abstractC21665319js.toString()), true);
        }
        C21667519kE.LIZLLL(abstractC21665319js, "event_receive");
    }

    @Override // X.InterfaceC21665219jr
    public final void onEventV3(String str, JSONObject jSONObject) {
        LLJJI(str, jSONObject);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLJ(int i, InterfaceC21673319lA interfaceC21673319lA) {
        this.LIZIZ.LIZ(i, interfaceC21673319lA);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIJLIJ(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            this.LJIILIIL.LIZ(str, i);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJLJI(long j, InterfaceC466510IBa interfaceC466510IBa) {
        if (this.LJIIL != null) {
            this.LJIIL.LIZ(false, 20, j, interfaceC466510IBa);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIJIIJI(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str2 == null) {
            this.LJJLIIIJ.remove(str);
        } else {
            this.LJJLIIIJ.put(str, str2);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJIJL(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.LJJLIL.LJIILIIL("event name is empty", new Object[0]);
        } else {
            LLJJIII(new C21665519ju(this.LJIIIIZZ, str, str2));
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJJJ(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put(str, obj);
            C21667719kG c21667719kG = this.LJIJJLI;
            if (c21667719kG.LIZJ != null) {
                c21667719kG.LIZJ.LIZ(map);
            } else {
                c21667719kG.LJFF.putAll(map);
            }
        }
    }

    public final void LLJJIJI(final Object obj, final String str) {
        if (!C21667519kE.LIZIZ() && !TextUtils.isEmpty(this.LJIIIIZZ)) {
            C21667519kE.LIZJ("update_config", new C0H2H() { // from class: X.0IEK
                @Override // X.C0H2H
                public final Object fetch() {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("appId", this.LIZJ.LJIIIIZZ);
                        jSONObject2.put(str, obj);
                        jSONObject.put("config", jSONObject2);
                        return jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.AppLogInstance$3", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIILIIL(Context context, JSONObject jSONObject) {
        C466190I9u c466190I9u = (C466190I9u) this.LJIJJLI.LIZIZ();
        c466190I9u.getClass();
        HashMap map = new HashMap();
        map.put("register_custom", jSONObject);
        c466190I9u.LJII.LIZIZ(context).LJII(map);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIL(String str, String str2) {
        if (this.LJIIL != null) {
            C21664819jn c21664819jn = this.LJIIL;
            InterfaceC21661619jH interfaceC21661619jH = c21664819jn.a;
            Application application = c21664819jn.c.LJIIIZ;
            C466190I9u c466190I9u = (C466190I9u) ((C21667719kG) interfaceC21661619jH).LIZIZ();
            c466190I9u.getClass();
            HashMap map = new HashMap();
            map.put("app_language", str);
            map.put("app_region", str2);
            c466190I9u.LJII.LIZIZ(application).LJIIIZ(application, map, true);
            c21664819jn.LJIILIIL(c21664819jn.e, 0);
        }
    }

    @Override // X.InterfaceC21665219jr
    public final boolean LJJLJ(String str, JSONObject jSONObject) {
        C21663319jY c21663319jY;
        if (LLJILJILJ() == 0 || this.LJIIL == null) {
            return false;
        }
        C21664819jn c21664819jn = this.LJIIL;
        if (c21664819jn.s == null || c21664819jn.c.LLJILJILJ() == 0) {
            return false;
        }
        C21661919jK c21661919jK = c21664819jn.s;
        C21654119i4 c21654119i4 = c21661919jK.LIZ;
        if (c21661919jK.LIZJ != null) {
            c21663319jY = c21661919jK.LIZJ;
        } else {
            c21661919jK.LIZJ = new C21663319jY(c21661919jK);
            c21663319jY = c21661919jK.LIZJ;
        }
        return c21654119i4.LIZIZ(c21663319jY, str, jSONObject);
    }

    public final void LLJJI(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            this.LJJLIL.LJIILIIL("event name is empty", new Object[0]);
        } else {
            LLJJIII(new C21665519ju(this.LJIIIIZZ, str, LLJJIJIIJIL(StageEventType.V3_EVENT, str, null, jSONObject)));
        }
    }

    @Override // X.InterfaceC21665219jr
    public void onEvent(String str, String str2) {
        onEvent("event_v1", str, str2, 0L, 0L, null);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJIJJLI(String str, Bundle bundle) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    jSONObject = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject.put(str2, bundle.get(str2));
                        }
                        jSONObject2 = jSONObject;
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.b.app1.AppLogInstance", "oev3", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LJJLIL.LJIILLIIL(null, "parse bundle params failed", th, new Object[0]);
                        this.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                        LLJJI(str, jSONObject);
                    }
                }
                jSONObject = jSONObject2;
            } catch (Throwable th2) {
                th = th2;
                jSONObject = null;
            }
        } else {
            jSONObject = jSONObject2;
        }
        LLJJI(str, jSONObject);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJII(List<String> list, boolean z) {
        long j;
        int i;
        AbstractC21666219k1 c21671619kt;
        AbstractC21666219k1 abstractC21666219k1 = null;
        if (list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                if (z) {
                    c21671619kt = new C21671419kr(hashSet, null);
                } else {
                    c21671619kt = new C21671619kt(hashSet, null);
                }
                abstractC21666219k1 = c21671619kt;
            }
        }
        this.LJIIZILJ = abstractC21666219k1;
        C20469114wQ c20469114wQ = this.LJJJJL;
        if (list != null) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            j = i;
        } else {
            j = 0;
        }
        c20469114wQ.LJIIL(j, "custom_event_filter");
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLI(boolean z, String str) {
        if (TextUtils.isEmpty(this.LJIIIIZZ)) {
            this.LJJLIL.LJIILIIL("Not init before change event sender", new Object[0]);
            return;
        }
        C21658619in.LJI(this.LJIIIZ, this.LJIIIIZZ, z);
        if (!TextUtils.isEmpty(str)) {
            C21658619in.LJ(this.LJIIIIZZ, str);
        }
        this.LJJJJL.LJIILIIL("et_enable", z);
        C20469114wQ c20469114wQ = this.LJJJJL;
        if (c20469114wQ.a.LIZIZ) {
            C21668519kO.LJIJJ().LJFF(8, C20469114wQ.k, "setFeature string {} = {}", "et_host", str);
            synchronized (c20469114wQ.j) {
                try {
                    c20469114wQ.j.put("et_host", str);
                } finally {
                }
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public void onMiscEvent(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject.length() > 0) {
            try {
                LLJJIII(new C21666119k0(this.LJIIIIZZ, str, jSONObject));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.app1.AppLogInstance", "onMiscEvent", "java/lang/Exception", ProfileManager.VERSION);
                if (this.LJJJJL.LJII(str)) {
                    this.LJJJJL.LJIILLIIL(EventStage.PARAMS_INVALID_DROP, str, String.valueOf(C20468414wJ.LIZ()), System.currentTimeMillis(), StageEventType.LOG_DATA);
                }
                this.LJJLIL.LJIILLIIL(null, "call onEventData get exception: ", e, new Object[0]);
                return;
            }
        }
        this.LJJLIL.LJIILIIL("call onEventData with invalid params, return", new Object[0]);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLF(Context context, final C21658919iq c21658919iq) {
        String str;
        synchronized (C21664919jo.class) {
            if (!TextUtils.isEmpty(c21658919iq.LIZ)) {
                if (!C21663019jV.LIZJ(c21658919iq.LIZ)) {
                    C21668519kO c21668519kO = this.LJJLIL;
                    String str2 = c21658919iq.LIZ;
                    c21668519kO.LIZ = str2;
                    ((ConcurrentHashMap) AbstractC21675019lR.LIZJ).put(str2, c21668519kO);
                    c21668519kO.LJ("Current logger bind to appId {}", str2);
                    this.LJIIIIZZ = c21658919iq.LIZ;
                    this.LJIIIZ = (Application) context.getApplicationContext();
                    if (c21658919iq.LJJIIJZLJL && this.LJJLJ.compareAndSet(false, true)) {
                        C0I9R c0i9r = c21658919iq.LJ;
                        if (c0i9r != null) {
                            ((ConcurrentHashMap) C21675219lT.LIZIZ).put(this.LJIIIIZZ, new C466700IBt(c0i9r));
                        } else {
                            ((ConcurrentHashMap) C21675219lT.LIZIZ).put(this.LJIIIIZZ, new InterfaceC21675519lW(this) { // from class: X.19lU
                                public final C21664919jo LIZ;

                                @Override // X.InterfaceC21675519lW
                                public final void LIZ(C21675619lX c21675619lX) {
                                    if (!this.LIZ.LLJJ()) {
                                    }
                                }

                                {
                                    this.LIZ = this;
                                    C21675419lV c21675419lV = new C21675419lV();
                                    String str3 = this.LJIIIIZZ;
                                    C21675619lX c21675619lX = c21675419lV.LIZ;
                                    c21675619lX.LIZ = str3;
                                    c21675619lX.LIZJ = 1;
                                    String name = ThreadMethodProxy.currentThread().getName();
                                    C21675619lX c21675619lX2 = c21675419lV.LIZ;
                                    c21675619lX2.LIZIZ = name;
                                    c21675619lX2.LJFF = "Console logger is ready.";
                                    LIZ(c21675619lX2);
                                }
                            });
                        }
                    }
                    this.LJJLIL.LIZLLL(0, null, "App:{} init begin...", this.LJIIIIZZ);
                    if (TextUtils.isEmpty(c21658919iq.LJJI)) {
                        String strLIZIZ = C21663019jV.LIZIZ(this, "applog_stats");
                        if (!TextUtils.isEmpty(strLIZIZ)) {
                            c21658919iq.LJJI = strLIZIZ;
                        }
                    }
                    if (!C21667519kE.LIZIZ()) {
                        C21667519kE.LIZJ("init_begin", new C0H2H() { // from class: X.19k5
                            @Override // X.C0H2H
                            public final Object fetch() {
                                boolean z;
                                boolean z2;
                                String str3;
                                boolean z3;
                                boolean z4;
                                C466440IAt c466440IAt;
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("appId", c21658919iq.LIZ);
                                    jSONObject.put("channel", c21658919iq.LIZJ);
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("AppLog版本号", "5.7.11-bugfix.3");
                                    jSONObject2.put("AppLog版本地区", "cn");
                                    jSONObject2.put("接口加密", this.LIZIZ.LJIJJ);
                                    int i = C21661519jG.LIZ;
                                    boolean z5 = false;
                                    jSONObject2.put("调试日志", false);
                                    if (c21658919iq.LJ != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    jSONObject2.put("自定义日志打印", z);
                                    jSONObject2.put("自动启动", c21658919iq.LIZIZ);
                                    jSONObject2.put("自动激活", c21658919iq.LJIJJLI);
                                    c21658919iq.getClass();
                                    jSONObject2.put("后台静默", false);
                                    jSONObject2.put("缓存文件名称", c21658919iq.LJJI);
                                    jSONObject2.put("数据库文件名称", c21658919iq.LIZ());
                                    c21658919iq.getClass();
                                    jSONObject2.put("监听生命周期", false);
                                    if (this.LIZIZ.LJJJJLL != null && this.LIZIZ.LJJJJLL.intValue() == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    jSONObject2.put("禁用个性化", z2);
                                    jSONObject2.put("小版本号", c21658919iq.LJIIZILJ);
                                    jSONObject2.put("版本号编码", String.valueOf(c21658919iq.LJIILJJIL));
                                    jSONObject2.put("版本号", c21658919iq.LJIIL);
                                    jSONObject2.put("应用名称", c21658919iq.LJIIJ);
                                    if (c21658919iq.LJIIIIZZ == 1) {
                                        str3 = "main";
                                    } else {
                                        str3 = "child";
                                    }
                                    jSONObject2.put("当前进程", str3);
                                    jSONObject2.put("地区", c21658919iq.LJFF);
                                    jSONObject2.put("语言", c21658919iq.LIZLLL);
                                    c21658919iq.getClass();
                                    jSONObject2.put("PLAY开关", false);
                                    if ((this.LIZIZ.LLJILJILJ() & 1) > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    jSONObject2.put("事件采样", z3);
                                    if ((this.LIZIZ.LLJILJILJ() & 2) > 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    jSONObject2.put("Tea还原采样", z4);
                                    jSONObject2.put("事件分级", this.LIZIZ.LJJIIJ);
                                    jSONObject2.put("采集USER ID", this.LIZIZ.LJJ);
                                    jSONObject2.put("游客模式", this.LIZIZ.LJJI);
                                    jSONObject2.put("游客模式采集事件", this.LIZIZ.LJJIFFI);
                                    jSONObject2.put("DAU虚高修复", this.LIZIZ.LJJII);
                                    if (this.LIZIZ.LJIJI != null) {
                                        z5 = true;
                                    }
                                    jSONObject2.put("HTTP代理", z5);
                                    jSONObject2.put("预期上报频率", this.LIZIZ.LJJJZ);
                                    jSONObject2.put("双发开关", this.LIZIZ.LJJLIIIIJ);
                                    jSONObject2.put("立即Terminate开关", this.LIZIZ.LJJJI);
                                    if (c21658919iq.LJIIJJI != null) {
                                        ArrayList arrayList = new ArrayList();
                                        C0IBU c0ibu = c21658919iq.LJIIJJI.LJ;
                                        if (c0ibu != null && (c466440IAt = c0ibu.b) != null) {
                                            if (!TextUtils.isEmpty(c466440IAt.a)) {
                                                arrayList.add(c21658919iq.LJIIJJI.LJ.b.a);
                                            }
                                            if (!TextUtils.isEmpty(c21658919iq.LJIIJJI.LJ.b.b)) {
                                                arrayList.add(c21658919iq.LJIIJJI.LJ.b.b);
                                            }
                                        }
                                        String[] strArr = c21658919iq.LJIIJJI.LIZ;
                                        if (strArr != null && strArr.length > 0) {
                                            arrayList.add(TextUtils.join(";", strArr));
                                        }
                                        if (!TextUtils.isEmpty(c21658919iq.LJIIJJI.LIZJ)) {
                                            arrayList.add(c21658919iq.LJIIJJI.LIZJ);
                                        }
                                        if (!TextUtils.isEmpty(c21658919iq.LJIIJJI.LIZJ)) {
                                            arrayList.add(c21658919iq.LJIIJJI.LIZJ);
                                        }
                                        jSONObject2.put("服务域名配置", TextUtils.join("、", arrayList));
                                    } else {
                                        jSONObject2.put("服务域名配置", "default");
                                    }
                                    jSONObject.put("config", jSONObject2);
                                    return jSONObject;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.app1.AppLogInstance$2", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                                    return jSONObject;
                                }
                            }
                        });
                    }
                    this.LJIIJ = new C21665019jp(this, this.LJIIIZ, c21658919iq);
                    if (this.LJJJJZ == null) {
                        final C21665019jp c21665019jp = this.LJIIJ;
                        this.LJJJJZ = new C0IC3(this, c21665019jp) { // from class: X.19jM
                            public final C21665019jp LIZ;
                            public final CompressManager LIZIZ;

                            @Override // X.C0IC3
                            public final C21660019j1 LIZ(byte[] bArr) {
                                C21660019j1 c21660019j1 = new C21660019j1();
                                C21662419jP c21662419jP = new C21662419jP();
                                c21660019j1.LIZ = this.LIZIZ.compress(bArr, this.LIZ.LJ.getInt("content_encode_method", 0), c21662419jP);
                                c21660019j1.LIZIZ = c21662419jP.LIZJ;
                                HashMap map = new HashMap(4);
                                int i = c21662419jP.LIZJ;
                                if (i == 0) {
                                    map.put("log-encode-type", "gzip");
                                    map.put("Content-Encoding", "gzip");
                                    map.put("Content-Type", "application/octet-stream;tt-data=b");
                                } else if (i != 1 && i != 2) {
                                    if (i == -1) {
                                        map.put("Content-Type", "application/json;charset=utf-8");
                                    }
                                } else {
                                    map.put("log-encode-type", "zstd");
                                    map.put("log-encode-token", String.valueOf(0));
                                    map.put("Content-Type", "application/octet-stream;tt-data=b");
                                }
                                c21660019j1.LIZJ = map;
                                return c21660019j1;
                            }

                            {
                                this.LIZ = c21665019jp;
                                this.LIZIZ = new CompressManager(this.LJIIIZ, this.LJJLIL);
                            }
                        };
                    }
                    this.LJIIJJI = new C21661419jF(this, this.LJIIJ, this.LJIJJLI);
                    this.LJIIL = new C21664819jn(this, this.LJIIJ, this.LJIIJJI, this.LJIJJLI, c21658919iq.LJJIIZ, this.LIZJ);
                    this.LJII = 1;
                    this.LJIILJJIL = c21658919iq.LIZIZ;
                    if (this.LJJJJLI != null) {
                        LJJLIIIJJI(this.LJJJJLI.longValue());
                        this.LJJJJLI = null;
                    }
                    if (this.LJJIIJZLJL) {
                        String[] strArr = this.LJIIL.LJIIIIZZ().LIZ;
                        String str3 = this.LJIIIIZZ;
                        if (strArr.length > 0) {
                            str = strArr[0];
                        } else {
                            str = "";
                        }
                        this.LJJL = new PriorityWrapper(context, str3, str, c21658919iq.LJJIIJZLJL, new PriorityCallbackImpl(this));
                    }
                    if (c21658919iq.LJIL) {
                        this.LJJJJL.LJIIL(1L, "congestion_enable");
                    }
                    if (c21658919iq.LJJII) {
                        this.LJJJJL.LJIIL(1L, "event_filter_enable");
                    }
                    String str4 = this.LJIIIIZZ;
                    if (!C21667519kE.LIZIZ() && !C12ZC.LJII("init_end")) {
                        C0H2F.y.LIZIZ(new Object[0]).LIZLLL(str4, C21667519kE.LJ("init_end"));
                    }
                    this.LJJLIL.LIZLLL(0, null, "App:{} init end.", this.LJIIIIZZ);
                    C21665019jp c21665019jp2 = this.LJIIJ;
                    c21665019jp2.getClass();
                    if (!C21667519kE.LIZIZ()) {
                        C21667519kE.LIZJ("remote_settings", new C21662719jS(c21665019jp2));
                    }
                } else {
                    throw new IllegalStateException("The app id is init already!");
                }
            } else {
                throw new IllegalStateException("App id must not be empty!");
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LJL(HashSet<String> hashSet, int i, int i2) {
        this.LJJIJLIJ = hashSet;
        this.LJJIL = i;
        this.LJJIZ = i2;
        this.LJJIJL = true;
        if (this.LJIIL != null) {
            this.LJIIL.f4543m.obtainMessage(26, Boolean.TRUE).sendToTarget();
        }
    }

    @Override // X.InterfaceC21665219jr
    public final void LLILZ(boolean z, long j, InterfaceC466510IBa interfaceC466510IBa) {
        if (this.LJIIL != null) {
            this.LJIIL.LIZ(z, 19, j, interfaceC466510IBa);
        }
        this.LJJJJL.LJIILIIL("child_mode", z);
    }

    @Override // X.InterfaceC21665219jr
    public final <T> T LJLJJL(String str, T t2, Class<T> cls) {
        T tCast = null;
        if (this.LJIIJJI == null) {
            return null;
        }
        C21661419jF c21661419jF = this.LJIIJJI;
        C21663719jc c21663719jc = c21661419jF.LJI.LIZLLL;
        JSONObject jSONObject = c21661419jF.LJ;
        if (jSONObject == null) {
            return (T) c21663719jc.LIZ.LJLJJL(str, t2, cls);
        }
        c21663719jc.getClass();
        Object objOpt = jSONObject.opt(str);
        if (objOpt != null && cls != null) {
            try {
                tCast = cls.cast(objOpt);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.ser4.ApiParamsUtil", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                c21663719jc.LIZ.LJJLIL.LJIILLIIL(Collections.singletonList("ApiParamsUtil"), "getValue cast failed", th, new Object[0]);
            }
        }
        if (tCast == null) {
            return t2;
        }
        return tCast;
    }

    @Override // X.InterfaceC21665219jr
    public final void LJJLIL(String str, String str2, int i) {
        if (i < 0) {
            this.LJJLIL.LJIILIIL("interval must not less than 0", new Object[0]);
            return;
        }
        if (this.LJJJZ == null) {
            this.LJJJZ = new JSONObject();
        }
        try {
            this.LJJJZ.put("interval", i);
            this.LJJJZ.put("caller", str);
            this.LJJJZ.put("unique_key", str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.AppLogInstance", "setExpectedBatchInterval", "java/lang/Throwable", ProfileManager.VERSION);
            this.LJJLIL.LJIILLIIL(null, "json build ExpectedBatchInterval failed", th, new Object[0]);
            this.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
        }
        C20469114wQ c20469114wQ = this.LJJJJL;
        JSONObject jSONObjectLJFF = C12ZC.LJFF(this.LJJJZ);
        if (c20469114wQ.a.LIZIZ) {
            C21668519kO.LJIJJ().LJFF(8, C20469114wQ.k, "setFeature json {} = {}", "expected_batch_interval_config", jSONObjectLJFF);
            synchronized (c20469114wQ.j) {
                try {
                    c20469114wQ.j.put("expected_batch_interval_config", jSONObjectLJFF);
                } finally {
                }
            }
        }
    }

    @Override // X.InterfaceC21665219jr
    public final String LJLLLLLL(Context context, String str, boolean z, Level level) {
        return LJLJLJ(context, new StringBuilder(str), z, level);
    }

    @Override // X.InterfaceC21665219jr
    public final String LJLJLJ(Context context, StringBuilder sb, boolean z, Level level) {
        C466190I9u c466190I9u = (C466190I9u) this.LJIJJLI.LIZIZ();
        if (c466190I9u.LIZJ()) {
            return c466190I9u.LJIIIIZZ.LIZ(context, sb, z, level);
        }
        return null;
    }

    @Override // X.InterfaceC21665219jr
    public final void LLII(Context context, Map<String, String> map, boolean z, Level level) {
        C466190I9u c466190I9u = (C466190I9u) this.LJIJJLI.LIZIZ();
        if (c466190I9u.LIZJ()) {
            c466190I9u.LJIIIIZZ.LIZIZ(context, z, map, level);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.19kO] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.19kO] */
    public final String LLJJIJIIJIL(StageEventType stageEventType, String str, String str2, JSONObject jSONObject) {
        boolean z;
        String str3 = null;
        Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = 0;
        ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = 0;
        if (jSONObject == null) {
            return null;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.AppLogInstance", "transferEventParamFromJsonToString", "java/lang/Throwable", ProfileManager.VERSION);
            C21668519kO c21668519kO = this.LJJLIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event toString failed ");
            sb.append(str);
            sb.append(", label: ");
            sb.append(str2);
            c21668519kO.LJIILLIIL(null, StringBuilderCache.release(sb), th, new Object[0]);
            JSONObject jSONObjectLJFF = C12ZC.LJFF(jSONObject);
            if (jSONObjectLJFF != null) {
                C21658919iq initConfig = getInitConfig();
                if (initConfig != null && "local_test".equalsIgnoreCase(initConfig.LIZJ)) {
                    z = true;
                } else {
                    z = false;
                }
                try {
                    Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF);
                    return Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.b.app1.AppLogInstance", "transferEventParamFromJsonToString", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    this.LJJJJL.LJ(StatsCountKeys.MEM_ERROR_COUNT, 1);
                    if (z) {
                        if (this.LJJJJL.LJII(str)) {
                            this.LJJJJL.LJIILLIIL(EventStage.PARAMS_INVALID_DROP, str, String.valueOf(C20468414wJ.LIZ()), System.currentTimeMillis(), StageEventType.V3_EVENT);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("event toString OOM tag: ");
                        sb2.append(str);
                        sb2.append(", label: ");
                        sb2.append(str2);
                        throw new RuntimeException(StringBuilderCache.release(sb2), e);
                    }
                    ?? r4 = this.LJJLIL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("event toString OOM tag: ");
                    sb3.append(str);
                    sb3.append(", label: ");
                    sb3.append(str2);
                    r4.LJIILLIIL(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, StringBuilderCache.release(sb3), e, new Object[0]);
                    return Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (StackOverflowError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.app1.AppLogInstance", "transferEventParamFromJsonToString", "java/lang/StackOverflowError", ProfileManager.VERSION);
                    this.LJJJJL.LJ(StatsCountKeys.SOF_ERROR_COUNT, 1);
                    if (z) {
                        if (this.LJJJJL.LJII(str)) {
                            this.LJJJJL.LJIILLIIL(EventStage.PARAMS_INVALID_DROP, str, String.valueOf(C20468414wJ.LIZ()), System.currentTimeMillis(), stageEventType);
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("event toString stack overflow tag: ");
                        sb4.append(str);
                        sb4.append(", label: ");
                        sb4.append(str2);
                        throw new RuntimeException(StringBuilderCache.release(sb4), e2);
                    }
                    ?? r3 = this.LJJLIL;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("event toString stack overflow tag: ");
                    sb5.append(str);
                    sb5.append(", label: ");
                    sb5.append(str2);
                    r3.LJIILLIIL(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, StringBuilderCache.release(sb5), e2, new Object[0]);
                    str3 = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    return str3;
                } catch (ConcurrentModificationException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.app1.AppLogInstance", "transferEventParamFromJsonToString", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                    this.LJJJJL.LJ(StatsCountKeys.CONCURRENT_MODIFY_ERROR_COUNT, 1);
                    try {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.app1.AppLogInstance", "transferEventParamFromJsonToString", "java/lang/Throwable", ProfileManager.VERSION);
                        if (this.LJJJJL.LJII(str)) {
                            this.LJJJJL.LJIILLIIL(EventStage.PARAMS_INVALID_DROP, str, String.valueOf(C20468414wJ.LIZ()), System.currentTimeMillis(), stageEventType);
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("event params exception tag: ");
                        sb6.append(str);
                        sb6.append(", label: ");
                        sb6.append(str2);
                        throw new RuntimeException(StringBuilderCache.release(sb6), th2);
                    }
                }
            }
            return str3;
        }
    }

    @Override // X.InterfaceC21665219jr
    public void onEvent(String str, String str2, String str3, long j, long j2) {
        onEvent(str, str2, str3, j, j2, null);
    }

    @Override // X.InterfaceC21665219jr
    public final void onInternalEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            this.LJJLIL.LJIILIIL("both second appid and second app name is empty, return", new Object[0]);
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strC = O.C("second_app_", str);
        try {
            jSONObject.put("params_for_special", "second_app");
            jSONObject.put("second_appid", str2);
            jSONObject.put("second_appname", str3);
            jSONObject.put("product_type", str4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.AppLogInstance", "onInternalEventV3", "java/lang/Throwable", ProfileManager.VERSION);
            this.LJJLIL.LJIILLIIL(null, "prepare params failed", th, new Object[0]);
            this.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
        }
        LLJJI(strC, jSONObject);
    }

    @Override // X.InterfaceC21665219jr
    public final void LLILII(String str, Bundle bundle, String str2, String str3, String str4) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            this.LJJLIL.LJIILIIL("both second appid and second app name is empty, return", new Object[0]);
            return;
        }
        String strC = O.C("second_app_", str);
        JSONObject jSONObject2 = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    jSONObject = new JSONObject();
                    try {
                        for (String str5 : bundle.keySet()) {
                            jSONObject.put(str5, bundle.get(str5));
                        }
                        jSONObject.put("params_for_special", "second_app");
                        jSONObject.put("second_appid", str2);
                        jSONObject.put("second_appname", str3);
                        jSONObject.put("product_type", str4);
                        jSONObject2 = jSONObject;
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.b.app1.AppLogInstance", "onInternalEventV3", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LJJLIL.LJIILLIIL(null, "prepare params failed", th, new Object[0]);
                        this.LJJJJL.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                        LLJJI(strC, jSONObject);
                    }
                }
                jSONObject = jSONObject2;
            } catch (Throwable th2) {
                th = th2;
                jSONObject = null;
            }
        } else {
            jSONObject = jSONObject2;
        }
        LLJJI(strC, jSONObject);
    }

    @Override // X.InterfaceC21665219jr
    public final void LJZI(long j, long j2, String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            LLJJIII(new C21665819jx(this.LJIIIIZZ, j, str, j2, str2, str3, str4));
        } else {
            this.LJJLIL.LJIILIIL("category or tag is empty", new Object[0]);
        }
    }

    @Override // X.InterfaceC21665219jr
    public void onEvent(String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            LLJJIII(new C21665819jx(this.LJIIIIZZ, j, str, j2, str2, str3, LLJJIJIIJIL(StageEventType.V1_EVENT, str2, str3, jSONObject)));
        } else {
            this.LJJLIL.LJIILIIL("category or tag is empty", new Object[0]);
        }
    }
}
