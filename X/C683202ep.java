package X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.experiment.JsonMemOptAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileFilter;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C683202ep {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, WeakReference<AbstractC681302eW<?>>> LIZJ = new ConcurrentHashMap<>();
    public static Future<?> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZIZ() {
        Reference reference;
        Reference reference2;
        for (Map.Entry<String, WeakReference<AbstractC681302eW<?>>> entry : LIZJ.entrySet()) {
            AbstractC681302eW<?> abstractC681302eW = entry.getValue().get();
            if (abstractC681302eW == null) {
                LIZJ.remove(entry.getKey());
            } else if (abstractC681302eW.LIZ != 0 && ((reference = abstractC681302eW.LJI) == null || reference.get() == null)) {
                if (abstractC681302eW.LJFF && abstractC681302eW.LIZ != 0) {
                    synchronized (abstractC681302eW.LIZLLL) {
                        Reference reference3 = abstractC681302eW.LJI;
                        if (reference3 == null || ((JsonElement) reference3.get()) == null) {
                            abstractC681302eW.LIZ = null;
                        }
                    }
                } else {
                    JsonElement jsonElement = (JsonElement) abstractC681302eW.LIZ;
                    if (jsonElement != null) {
                        try {
                            Keva kevaLJ = abstractC681302eW.LJ();
                            String string = jsonElement.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            if (!TextUtils.isEmpty(string)) {
                                kevaLJ.storeString(abstractC681302eW.LIZJ, string);
                                abstractC681302eW.LJFF = true;
                            }
                            if (abstractC681302eW.LJFF && ((reference2 = abstractC681302eW.LJI) == null || ((JsonElement) reference2.get()) == null)) {
                                synchronized (abstractC681302eW.LIZLLL) {
                                    Reference reference4 = abstractC681302eW.LJI;
                                    if (reference4 == null || ((JsonElement) reference4.get()) == null) {
                                        abstractC681302eW.LIZ = null;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.jso.LargeJsonElementOptDelegator", "trimMemory", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final C681402eX LIZ(final JsonObject jsonObject) {
        C681402eX c681402eX;
        if (jsonObject != null && JsonMemOptAB.LIZJ()) {
            if (LIZ.compareAndSet(false, true)) {
                if ((JsonMemOptAB.LIZ() & 2) > 0) {
                    BlockCheckServiceImpl.LJI().LJ(new InterfaceC1268560j0V() { // from class: X.02eu
                        @Override // X.InterfaceC1268560j0V
                        public final void LJJIL(C1263970it6 blockProfile) {
                            Intrinsics.checkNotNullParameter(blockProfile, "blockProfile");
                            if ((JsonMemOptAB.LIZ() & 16) > 0 && blockProfile.LJII < JsonMemOptAB.LIZIZ()) {
                                return;
                            }
                            ThreadPoolHelper.getDefaultExecutor().execute(RunnableC683502es.a);
                        }
                    });
                }
                if ((JsonMemOptAB.LIZ() & 4) > 0) {
                    AnrManager.getInstance().registerListener(new AnrListener() { // from class: X.02et
                        @Override // com.bytedance.sysoptimizer.anr.AnrListener
                        public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
                            if (ArraysKt___ArraysKt.contains(new Integer[]{3, 4}, Integer.valueOf(anrReason.getReason()))) {
                                return;
                            }
                            if ((anrReason.getReason() == 5 && (JsonMemOptAB.LIZ() & 32) > 0) || (JsonMemOptAB.LIZ() & 16) <= 0 || anrReason.getJavaMemUsage() / 100.0f >= JsonMemOptAB.LIZIZ()) {
                                ThreadPoolHelper.getDefaultExecutor().execute(RunnableC683502es.a);
                            }
                        }
                    });
                }
                if ((JsonMemOptAB.LIZ() & 8) > 0) {
                    ApplicationHolder.getApplication().registerComponentCallbacks(new ComponentCallbacks2() { // from class: X.02ev
                        @Override // android.content.ComponentCallbacks
                        public final void onConfigurationChanged(Configuration newConfig) {
                            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                        }

                        @Override // android.content.ComponentCallbacks
                        public final void onLowMemory() {
                        }

                        @Override // android.content.ComponentCallbacks2
                        public final void onTrimMemory(int i) {
                            ThreadPoolHelper.getDefaultExecutor().execute(RunnableC683502es.a);
                        }
                    });
                }
            }
            c681402eX = new AbstractC681302eW<JsonObject>(jsonObject) { // from class: X.01uG
                @Override // X.AbstractC681302eW
                public final JsonObject LIZLLL() {
                    return new JsonObject();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(jsonObject);
                    Intrinsics.checkNotNullParameter(jsonObject, "json");
                }

                @Override // X.AbstractC681302eW
                public final JsonObject LIZJ(JsonElement jsonElement) {
                    JsonObject origin = (JsonObject) jsonElement;
                    Intrinsics.checkNotNullParameter(origin, "origin");
                    JsonObject jsonObject2 = new JsonObject();
                    Set<Map.Entry<String, JsonElement>> setEntrySet = origin.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        jsonObject2.add((String) entry.getKey(), (JsonElement) entry.getValue());
                    }
                    return jsonObject2;
                }
            };
            LIZJ.put("comb_unified_setting", new WeakReference<>(c681402eX));
        } else {
            c681402eX = new C681402eX(jsonObject);
        }
        if (LIZIZ.compareAndSet(false, true)) {
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.02eJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.02eI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApplicationHolder.getApplication()), "json_mem_opt");
                            if (file.exists()) {
                                if (!JsonMemOptAB.LIZJ()) {
                                    try {
                                        FilesKt__UtilsKt.deleteRecursively(file);
                                        return;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.jso.JsonMemHelper", "cle1", "java/lang/Throwable", ProfileManager.VERSION);
                                        return;
                                    }
                                }
                                File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: X.02dd
                                    @Override // java.io.FileFilter
                                    public final boolean accept(File file2) {
                                        char cCharAt;
                                        Intrinsics.checkNotNullParameter(file2, "file");
                                        try {
                                            if (file2.isDirectory()) {
                                                String name = file2.getName();
                                                if (!TextUtils.isEmpty(name) && '1' <= (cCharAt = name.charAt(0)) && cCharAt < ':') {
                                                    Intrinsics.checkNotNull(name);
                                                    if (Long.parseLong(name) < C997103oM.LIZ.LJIIIIZZ) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.jso.JsonMemHelper$clean$1", "accept", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                        return false;
                                    }
                                });
                                if (fileArrListFiles != null) {
                                    for (File file2 : fileArrListFiles) {
                                        try {
                                            Intrinsics.checkNotNull(file2);
                                            FilesKt__UtilsKt.deleteRecursively(file2);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.jso.JsonMemHelper", "cle1", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    }
                                }
                            }
                        }
                    });
                }
            }, 60L, TimeUnit.SECONDS);
        }
        return c681402eX;
    }
}
