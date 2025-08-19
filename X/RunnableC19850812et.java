package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ixigua.downloader.pojo.BlockInfo;
import com.ixigua.downloader.pojo.BlockItem;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;

/* renamed from: X.12et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19850812et extends AbstractC19851812f3 implements Runnable, WeakHandler.IHandler {
    public CallbackRunnable _d_p;
    public volatile Task a;
    public String b;
    public final String c;
    public final String d;
    public volatile BlockInfo e;
    public final List<RunnableC19850912eu> f;
    public final WeakHandler g;
    public volatile int h;
    public final InterfaceC19850712es i;
    public volatile boolean j;
    public volatile long k;
    public volatile long l;

    /* renamed from: m, reason: collision with root package name */
    public final ReentrantReadWriteLock.ReadLock f4010m;
    public final ReentrantReadWriteLock.WriteLock n;
    public long o;
    public long p;

    @Override // X.AbstractC19851812f3
    public final Task LIZIZ() {
        return this.a;
    }

    public final synchronized BlockInfo LJI() {
        return this.e;
    }

    public final String toString() {
        return this.a.toString();
    }

    public final boolean isRunning() {
        if (this.h != 2 && this.h != 5) {
            return false;
        }
        return true;
    }

    public final void LJIILJJIL() {
        final BlockInfo blockInfoLJI = LJI();
        if (blockInfoLJI != null && blockInfoLJI.isBlockAvailable()) {
            new ThreadPlus(new Runnable() { // from class: X.12ey
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C445660HSv.LIZ(this.b.a.getMetaPath(), blockInfoLJI);
                }
            }, "downloader", true).start();
        }
    }

    public final int LIZJ() {
        int i;
        synchronized (this.f) {
            Iterator<RunnableC19850912eu> it = this.f.iterator();
            i = 0;
            while (it.hasNext()) {
                i = (int) (i + it.next().g);
            }
        }
        return i;
    }

    public final void LIZLLL() {
        synchronized (this.f) {
            Iterator it = ((ArrayList) this.f).iterator();
            while (it.hasNext()) {
                RunnableC19850912eu runnableC19850912eu = (RunnableC19850912eu) it.next();
                runnableC19850912eu.getClass();
                if (ThreadMethodProxy.isAlive(ThreadMethodProxy.currentThread())) {
                    runnableC19850912eu.a = true;
                }
            }
            ((ArrayList) this.f).clear();
        }
    }

    public final long LJFF() {
        long downloadedSize;
        BlockInfo blockInfoLJI = LJI();
        long j = 0;
        if (blockInfoLJI != null && blockInfoLJI.getBlockSize() > 0) {
            int blockSize = blockInfoLJI.getBlockSize();
            j = 0;
            for (int i = 0; i < blockSize; i++) {
                BlockItem blockItemByIdx = blockInfoLJI.getBlockItemByIdx(i);
                if (blockItemByIdx != null) {
                    downloadedSize = blockItemByIdx.getDownloadedSize();
                } else {
                    downloadedSize = 0;
                }
                j += downloadedSize;
            }
        }
        return j;
    }

    public final long LJII() {
        Long lValueOf;
        synchronized (this.f) {
            Iterator<RunnableC19850912eu> it = this.f.iterator();
            lValueOf = null;
            while (it.hasNext()) {
                long j = it.next().c;
                if (j > 0) {
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(j);
                    } else if (lValueOf.longValue() > j) {
                        lValueOf = Long.valueOf(j);
                    }
                }
            }
        }
        if (lValueOf == null) {
            return 0L;
        }
        return lValueOf.longValue();
    }

    public final long LJIIIIZZ() {
        BlockInfo blockInfoLJI = LJI();
        if (blockInfoLJI == null || blockInfoLJI.getBlockSize() <= 0) {
            return 0L;
        }
        int blockSize = blockInfoLJI.getBlockSize();
        long end = 0;
        for (int i = 0; i < blockSize; i++) {
            BlockItem blockItemByIdx = blockInfoLJI.getBlockItemByIdx(i);
            if (blockItemByIdx.getEnd() <= 0) {
                return -1L;
            }
            end += (blockItemByIdx.getEnd() - blockItemByIdx.getStart()) + 1;
        }
        return end;
    }

    public final boolean LJIIJ() {
        synchronized (this.f) {
            Iterator it = ((ArrayList) this.f).iterator();
            while (it.hasNext()) {
                if (!((RunnableC19850912eu) it.next()).f) {
                    return false;
                }
            }
            return true;
        }
    }

    public final synchronized void LJIIJJI() {
        if (isRunning() && LJIIJ()) {
            File file = new File(this.d);
            if (file.exists()) {
                File file2 = new File(this.c);
                if (file2.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    LJIILIIL(6, LJ(31, "file_real_delete", null));
                } else if (file.renameTo(file2)) {
                    C445650HSu.LIZ(this.a.getMetaPath());
                    LJIILIIL(4, LJ(0, null, null));
                } else {
                    LJIILIIL(6, LJ(31, "file_temp_rename", null));
                }
            } else {
                LJIILIIL(6, LJ(31, "file_temp_not_exist", null));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (r3.exists() != false) goto L21;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19850812et.run():void");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        long j;
        float f;
        int i;
        Set<InterfaceC19850612er> setLIZIZ;
        Set<InterfaceC19850612er> setLIZ;
        Set<InterfaceC19850612er> setLIZIZ2;
        Set<InterfaceC19850612er> setLIZIZ3;
        int i2 = message.what;
        if (i2 != 100) {
            Map<String, String> map = null;
            switch (i2) {
                case 2:
                    InterfaceC19850712es interfaceC19850712es = this.i;
                    if (interfaceC19850712es != null) {
                        C19850512eq c19850512eq = (C19850512eq) interfaceC19850712es;
                        Logger.debug();
                        Task task = this.a;
                        if (task != null && (setLIZIZ3 = C19849712ei.LIZLLL().LIZIZ(task)) != null) {
                            Iterator<InterfaceC19850612er> it = setLIZIZ3.iterator();
                            while (it.hasNext()) {
                                it.next().LIZJ();
                            }
                        }
                        c19850512eq.LIZ.getClass();
                    }
                    if (!this.a.isSupportProgressUpdate) {
                        return;
                    }
                    QmiHandler.removeMessages2(this.g, 100);
                    this.g.sendEmptyMessageDelayed(100, this.a.progressUpdateInterval);
                    return;
                case 3:
                    if (this.a.isSupportProgressUpdate) {
                        QmiHandler.removeMessages2(this.g, 100);
                    }
                    LJIILJJIL();
                    if (this.i == null) {
                        return;
                    }
                    Logger.debug();
                    Task task2 = this.a;
                    if (task2 == null || (setLIZIZ2 = C19849712ei.LIZLLL().LIZIZ(task2)) == null) {
                        return;
                    }
                    Iterator<InterfaceC19850612er> it2 = setLIZIZ2.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZ();
                    }
                    return;
                case 4:
                    if (this.a.isSupportProgressUpdate) {
                        QmiHandler.removeMessages2(this.g, 100);
                    }
                    InterfaceC19850712es interfaceC19850712es2 = this.i;
                    if (interfaceC19850712es2 == null) {
                        return;
                    }
                    Object obj = message.obj;
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    }
                    C19850512eq c19850512eq2 = (C19850512eq) interfaceC19850712es2;
                    Logger.debug();
                    Task task3 = this.a;
                    if (task3 != null && (setLIZ = C19849712ei.LIZLLL().LIZ(task3)) != null) {
                        Iterator<InterfaceC19850612er> it3 = setLIZ.iterator();
                        while (it3.hasNext()) {
                            it3.next().LIZLLL(task3, map);
                        }
                    }
                    c19850512eq2.LIZ.LJ(this);
                    c19850512eq2.LIZ.getClass();
                    return;
                case 5:
                    InterfaceC19850712es interfaceC19850712es3 = this.i;
                    if (interfaceC19850712es3 == null) {
                        return;
                    }
                    Object obj2 = message.obj;
                    if (!(obj2 instanceof C19851712f2)) {
                        return;
                    }
                    C19851712f2 c19851712f2 = (C19851712f2) obj2;
                    long j2 = c19851712f2.LIZ;
                    long j3 = c19851712f2.LIZIZ;
                    int i3 = c19851712f2.LIZJ;
                    float f2 = c19851712f2.LIZLLL;
                    C19850512eq c19850512eq3 = (C19850512eq) interfaceC19850712es3;
                    Task task4 = this.a;
                    if (task4 != null && (setLIZIZ = C19849712ei.LIZLLL().LIZIZ(task4)) != null) {
                        Iterator<InterfaceC19850612er> it4 = setLIZIZ.iterator();
                        while (it4.hasNext()) {
                            it4.next().LJ(j2, j3, i3, f2);
                        }
                    }
                    c19850512eq3.LIZ.getClass();
                    return;
                case 6:
                    if (this.a.isSupportProgressUpdate) {
                        QmiHandler.removeMessages2(this.g, 100);
                    }
                    LJIILJJIL();
                    if (this.i == null) {
                        return;
                    }
                    Object obj3 = message.obj;
                    if ((obj3 instanceof Map) && (map = (Map) obj3) != null && !TextUtils.isEmpty(map.get("result_code"))) {
                        try {
                            i = Integer.parseInt(map.get("result_code"));
                        } catch (Throwable unused) {
                        }
                    } else {
                        i = 18;
                    }
                    ((C19850512eq) this.i).LIZ(this, i, map);
                    return;
                case 7:
                    if (this.a.isSupportProgressUpdate) {
                        QmiHandler.removeMessages2(this.g, 100);
                    }
                    InterfaceC19850712es interfaceC19850712es4 = this.i;
                    if (interfaceC19850712es4 == null) {
                        return;
                    }
                    C19850512eq c19850512eq4 = (C19850512eq) interfaceC19850712es4;
                    Logger.debug();
                    c19850512eq4.LIZ.LJ(this);
                    Task task5 = this.a;
                    if (task5 == null) {
                        return;
                    }
                    new ThreadPlus(new RunnableC19851112ew(c19850512eq4, this, task5), "downloader", false).start();
                    return;
                default:
                    return;
            }
        }
        if (!this.a.isSupportProgressUpdate) {
            return;
        }
        synchronized (this) {
            if (isRunning()) {
                long jLJIIIIZZ = LJIIIIZZ();
                long jLJFF = LJFF();
                if (jLJIIIIZZ > 0 && jLJFF >= 0) {
                    if (this.o == 0) {
                        this.o = LJII();
                        this.p = LIZJ();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jLJFF > jLJIIIIZZ) {
                        j = jLJIIIIZZ;
                    } else {
                        j = jLJFF;
                    }
                    int i4 = (int) (((j * 1.0f) / jLJIIIIZZ) * 100.0f);
                    long j4 = jLJFF - this.p;
                    long j5 = jCurrentTimeMillis - this.o;
                    if (j4 > 0 && j5 > 0) {
                        f = (j4 / 1024.0f) / (j5 / 1000.0f);
                    } else {
                        f = 0.0f;
                    }
                    LJIILIIL(5, new C19851712f2(i4, f, jLJIIIIZZ, jLJFF));
                    this.o = jCurrentTimeMillis;
                    this.p = jLJFF;
                }
            }
        }
        this.g.sendEmptyMessageDelayed(100, this.a.progressUpdateInterval);
    }

    public final void LJIILIIL(int i, Object obj) {
        this.h = i;
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = obj;
        if (UIUtils.isInUIThread()) {
            handleMsg(messageObtain);
        } else {
            this.g.sendMessage(messageObtain);
        }
    }

    public static HttpURLConnection LJIIIZ(String str, String str2) throws ProtocolException, JSONException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setRequestMethod("GET");
        if (!TextUtils.isEmpty(str2)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Range", str2);
        }
        return httpURLConnection;
    }

    public static BlockInfo LJIIL(int i, long j) {
        long j2;
        long j3 = j / i;
        BlockInfo blockInfo = new BlockInfo();
        for (int i2 = 0; i2 < i; i2++) {
            long j4 = i2 * j3;
            if (i2 == i - 1) {
                j2 = j - 1;
            } else {
                j2 = ((i2 + 1) * j3) - 1;
            }
            blockInfo.addBlock(new BlockItem(j4, j2, 0L));
        }
        return blockInfo;
    }

    public RunnableC19850812et(Task task, C19850512eq c19850512eq) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f4010m = reentrantReadWriteLock.readLock();
        this.n = reentrantReadWriteLock.writeLock();
        this.a = task;
        this.i = c19850512eq;
        this.f = new ArrayList();
        String str = this.a.path;
        this.c = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".temp");
        this.d = StringBuilderCache.release(sb);
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "DownloadTask_<init>_mHandler");
        this.g = weakHandler;
        LJIILIIL(1, null);
    }

    public final Map<String, String> LJ(int i, String str, String str2) {
        String str3;
        String str4;
        String str5;
        boolean z;
        String str6;
        String str7;
        long j;
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        HashMap map = new HashMap();
        map.put("sdk_version", "");
        Context context = C19849712ei.LIZLLL().LIZ;
        int type = -1;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null) {
            type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
        }
        map.put("network_type", String.valueOf(type));
        map.put("result_code", String.valueOf(i));
        map.put("url", this.a.url);
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.a.path);
        if (this.a.isSupportMultiThread) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("support_multi_thread", str3);
        if (this.a.isOnlyWifi) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        map.put("is_only_wifi", str4);
        map.put("priority", String.valueOf(this.a.priority));
        if (this.a.isSupportProgressUpdate) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        map.put("is_support_progress_update", str5);
        map.put("total_size", String.valueOf(LJIIIIZZ()));
        map.put("completed_size", String.valueOf(LJFF()));
        map.put("task_id", this.b);
        map.put("download_start_time", String.valueOf(this.k));
        map.put("download_end_time", String.valueOf(System.currentTimeMillis()));
        if (i == 0) {
            long jMax = 0;
            if (this.l > 0 && this.k > 0) {
                j = this.l - this.k;
            } else {
                j = 0;
            }
            long j2 = j + 0;
            synchronized (this.f) {
                Iterator it = ((ArrayList) this.f).iterator();
                while (it.hasNext()) {
                    RunnableC19850912eu runnableC19850912eu = (RunnableC19850912eu) it.next();
                    if (runnableC19850912eu != null) {
                        jMax = Math.max(jMax, runnableC19850912eu.d - runnableC19850912eu.c);
                    }
                }
            }
            map.put("duration", String.valueOf(j2 + jMax));
            String str8 = this.c;
            long length = -1;
            if (!TextUtils.isEmpty(str8)) {
                File file = new File(str8);
                if (file.exists()) {
                    length = file.length();
                }
            }
            map.put("real_size", String.valueOf(length));
        }
        if (i != 0 && !TextUtils.isEmpty(str)) {
            map.put("fail_stage", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put(MiPushMessage.KEY_EXTRA, str2);
        }
        int blockSize = 0;
        if ("mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str6 = ProfileManager.VERSION;
        } else {
            str6 = "0";
        }
        map.put("is_sdcard_available", str6);
        BlockInfo blockInfoLJI = LJI();
        if (blockInfoLJI != null) {
            blockSize = blockInfoLJI.getBlockSize();
        }
        map.put("thread_num", String.valueOf(blockSize));
        if (this.j) {
            str7 = ProfileManager.VERSION;
        } else {
            str7 = "0";
        }
        map.put("is_breakPoint", str7);
        return map;
    }
}
