package X;

import O.O;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS376S0100000_40;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1GGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333691GGm implements InterfaceC2333811GGy<String>, InterfaceC2333771GGu {
    public final Cache<String, Aweme> LIZ;
    public final C2333711GGo LIZIZ = new C2333711GGo();
    public final ExecutorService LIZJ;

    @Override // X.InterfaceC2333811GGy
    public final C2333711GGo stats() {
        this.LIZIZ.LIZIZ = this.LIZ.size();
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2333811GGy
    public final Collection<Aweme> values() {
        return this.LIZ.asMap().values();
    }

    @Override // X.InterfaceC2333811GGy
    public final void clear() {
        try {
            this.LIZ.invalidateAll();
            FileUtils.LJIIIZ(LJ(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe7", "cle", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C2333691GGm() {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "AwemeLruMemoryAndDiskCache";
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        this.LIZJ = executorServiceCreateExecutor;
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.LIZLLL();
        cacheBuilderNewBuilder.LIZ(Runtime.getRuntime().availableProcessors());
        cacheBuilderNewBuilder.maximumSize(ABManager.getInstance().getIntValue(true, "aweme_manager_cache_opt_cache_size", 31744, 1000));
        this.LIZ = cacheBuilderNewBuilder.build();
        executorServiceCreateExecutor.execute(new ARunnableS376S0100000_40(this, 38));
    }

    @Override // X.InterfaceC2333811GGy
    public final void LIZ(List<String> list) {
        this.LIZJ.execute(new ARunnableS181S0200000_50(this, list, 15));
    }

    @Override // X.InterfaceC2333811GGy
    public final Aweme get(String str) {
        Aweme ifPresent = this.LIZ.getIfPresent(str);
        if (ifPresent == null) {
            return null;
        }
        return ifPresent;
    }

    @Override // X.InterfaceC2333811GGy
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final boolean containsKey(String str) {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe7", "con11k", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "AwemeLruCache", O.C("gcontains Key error， awemeId = ", str));
        }
        if (this.LIZ.getIfPresent(str) == null) {
            return false;
        }
        return true;
    }

    public final File LJ(Context context) {
        String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append(File.separator);
        sb.append("awemeCache");
        return new File(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2333811GGy
    public final void LIZIZ(Aweme aweme, Object obj) {
        String str = (String) obj;
        if (aweme.weakAwemeManagerReference == null) {
            aweme.weakAwemeManagerReference = new C2333761GGt(str, aweme, this);
        }
        this.LIZ.put(str, aweme);
    }

    @Override // X.InterfaceC2333811GGy
    public final boolean LIZJ(String str, int i) {
        String str2 = str;
        try {
            if (i == 1) {
                return containsKey(str2);
            }
            if (this.LIZ.getIfPresent(str2) != null) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe7", "con11k", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "AwemeLruCache", O.C("gcontains Key error， awemeId = ", str2));
            return false;
        }
    }
}
