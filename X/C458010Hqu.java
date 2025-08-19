package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.PluginLoader;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Hqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458010Hqu {
    public static volatile C458010Hqu LJI;
    public volatile boolean LIZ;
    public final int LIZIZ;
    public volatile Map<String, Plugin> LIZJ;
    public final TransmitHandler LIZLLL;
    public ExecutorService LJ;
    public final PluginLoader LJFF;

    public static C458010Hqu LIZIZ() {
        if (LJI == null) {
            synchronized (C458010Hqu.class) {
                if (LJI == null) {
                    LJI = new C458010Hqu();
                }
            }
        }
        return LJI;
    }

    public final List<Plugin> LJI() {
        if (!this.LIZ) {
            LJIIIZ();
        }
        return new ArrayList(((ConcurrentHashMap) this.LIZJ).values());
    }

    public final void LIZLLL() {
        if (C440040H7f.LIZJ(Mira.LIZ)) {
            if (this.LJ == null) {
                int i = C457700HqP.LIZ().LIZLLL.LJIIZILJ;
                Executor executor = C457380Hpt.LIZ;
                this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(i, new ThreadFactory() { // from class: X.0Guy
                    public final AtomicInteger a = new AtomicInteger(1);

                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("InstallPlugin-");
                        sb.append(this.a.getAndIncrement());
                        return new TransmitThread(runnable, StringBuilderCache.release(sb));
                    }
                });
            }
            C457380Hpt.LIZ.execute(new Runnable() { // from class: X.0Hqv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LIZ(new File(C458640Hrv.LJ()));
                    String strLJIIJ = C458640Hrv.LJIIJ();
                    if (!TextUtils.isEmpty(strLJIIJ)) {
                        LIZ(new File(strLJIIJ));
                    }
                }

                public static void LIZ(File file) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PluginScanRunnable listPluginDownloadDir, dir = ");
                    sb.append(file);
                    MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
                    file.listFiles(new FileFilter() { // from class: X.0Hqw
                        @Override // java.io.FileFilter
                        public final boolean accept(File file2) {
                            if (file2 != null && (file2.getName().endsWith(".apk") || file2.getName().endsWith(".so") || file2.getName().endsWith(".jar"))) {
                                C458010Hqu.LIZIZ().LIZ(file2);
                                return false;
                            }
                            if (file2.getAbsolutePath().endsWith(".temp") && System.currentTimeMillis() - file2.lastModified() < 259200000) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("PluginScanRunnable installPluginDir find : ");
                                sb2.append(file2);
                                MiraLogger.LJ("mira/init", StringBuilderCache.release(sb2));
                                return false;
                            }
                            C21714919rs.LIZ(file2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("PluginScanRunnable installPluginDir deleted : ");
                            sb3.append(file2);
                            MiraLogger.LJ("mira/init", StringBuilderCache.release(sb3));
                            return false;
                        }
                    });
                }
            });
        }
    }

    public final List<Plugin> LJII() {
        if (!this.LIZ) {
            LJIIIZ();
        }
        Iterator it = ((ConcurrentHashMap) this.LIZJ).values().iterator();
        while (it.hasNext()) {
            ((Plugin) it.next()).LJIIJJI();
        }
        return new ArrayList(((ConcurrentHashMap) this.LIZJ).values());
    }

    public C458010Hqu() {
        this.LIZIZ = -1;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PluginManager_<init>_mHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZLLL = transmitHandler2;
        this.LJFF = new PluginLoader(transmitHandler2);
        Context context = Mira.LIZ;
        try {
            Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData.get("UPDATE_VERSION_CODE");
            if (obj != null) {
                this.LIZIZ = ((Integer) obj).intValue();
            }
        } catch (Exception unused) {
        }
    }

    public final synchronized void LJIIIZ() {
        if (this.LIZ) {
            return;
        }
        try {
            InputStream inputStreamOpen = Mira.LIZ.getAssets().open("plugins.json");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C444690HPc.LJ(inputStreamOpen, byteArrayOutputStream, 0L);
            String string = byteArrayOutputStream.toString();
            MiraLogger.LIZLLL("mira/init", "PluginManager parsePluginsJson, read plugins.json, content=...");
            try {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                JSONArray jSONArray = new JSONArray(string);
                int size = 0;
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        Plugin plugin = new Plugin(jSONObjectOptJSONObject);
                        plugin.E = this.LIZLLL;
                        if (plugin.LJIJ()) {
                            concurrentHashMap.put(plugin.a, plugin);
                        }
                    }
                }
                this.LIZJ = concurrentHashMap;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PluginManager parsePluginsJson, plugins=[");
                if (this.LIZJ != null) {
                    size = ((ConcurrentHashMap) this.LIZJ).size();
                }
                sb.append(size);
                sb.append("]");
                MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
            } catch (Exception e) {
                MiraLogger.LIZIZ("mira/init", "PluginManager parsePluginsJson failed.", e);
            }
            this.LIZ = true;
        } catch (Exception e2) {
            MiraLogger.LIZIZ("mira/init", "PluginManager parsePluginsJson read plugins.json failed.", e2);
        }
    }

    public final boolean LJIIIIZZ(String str) {
        return this.LJFF.LJ(str, null);
    }

    public final boolean LJ(String str) {
        Plugin pluginLIZJ = LIZJ(str);
        if (pluginLIZJ == null) {
            return false;
        }
        return pluginLIZJ.LJIILLIIL();
    }

    public final Plugin LIZJ(String str) {
        if (str == null) {
            return null;
        }
        if (!this.LIZ) {
            LJIIIZ();
        }
        Plugin plugin = (Plugin) ((ConcurrentHashMap) this.LIZJ).get(str);
        if (plugin == null) {
            return null;
        }
        plugin.LJIIJJI();
        return plugin;
    }

    public final boolean LJFF(String str) {
        if (str == null) {
            return false;
        }
        if (!this.LIZ) {
            LJIIIZ();
        }
        return ((ConcurrentHashMap) this.LIZJ).containsKey(str);
    }

    public final void LIZ(File file) {
        if (file != null) {
            ExecutorService executorService = this.LJ;
            if (executorService != null) {
                executorService.execute(new RunnableC458040Hqx(file));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PluginManager asyncInstall, file=");
            sb.append(file);
            MiraLogger.LIZJ("mira/install", StringBuilderCache.release(sb));
            return;
        }
        MiraLogger.LJ("mira/install", "PluginManager asyncInstall apk is null !");
    }
}
