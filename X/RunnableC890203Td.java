package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.loader.KevaSequenceLoader;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.03Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC890203Td implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ConcurrentHashMap<String, ThreadSafeLinkedHashMap<String, C03TP>> a;
    public final /* synthetic */ C03TT b;
    public final /* synthetic */ KevaSequenceLoader c;

    public RunnableC890203Td(C03TT c03tt, KevaSequenceLoader kevaSequenceLoader, ConcurrentHashMap concurrentHashMap) {
        this.a = concurrentHashMap;
        this.b = c03tt;
        this.c = kevaSequenceLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadSafeLinkedHashMap<String, C03TP> threadSafeLinkedHashMap;
        Set<String> setKeySet;
        if (!this.a.isEmpty() && (threadSafeLinkedHashMap = this.a.get(this.b.LIZJ)) != null && !threadSafeLinkedHashMap.isEmpty()) {
            if (!this.c.LIZIZ(this.b.LIZJ)) {
                this.c.LIZJ(this.b, this.a);
            }
            Keva kevaLIZ = this.c.LIZ();
            KevaSequenceLoader kevaSequenceLoader = this.c;
            String str = this.b.LIZJ;
            kevaSequenceLoader.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("keva_name_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            ThreadSafeLinkedHashMap<String, C03TP> threadSafeLinkedHashMap2 = this.a.get(this.b.LIZJ);
            if (threadSafeLinkedHashMap2 == null) {
                kevaLIZ.erase(strRelease);
            } else {
                try {
                    kevaLIZ.storeString(strRelease, GsonUtil.toJson(threadSafeLinkedHashMap2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.seq.loa.KevaSequenceLoader$aSyncSaveSequence$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.w("KevaStoreGsonObjectError", "can not read or parse data to ThreadSafeLinkedHashMap, content=" + threadSafeLinkedHashMap2, e);
                }
            }
            Keva kevaLIZ2 = this.c.LIZ();
            KevaSequenceLoader kevaSequenceLoader2 = this.c;
            String str2 = this.b.LIZJ;
            kevaSequenceLoader2.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keva_name_keys_");
            sb2.append(str2);
            String strRelease2 = StringBuilderCache.release(sb2);
            ThreadSafeLinkedHashMap<String, C03TP> threadSafeLinkedHashMap3 = this.a.get(this.b.LIZJ);
            if (threadSafeLinkedHashMap3 != null && (setKeySet = threadSafeLinkedHashMap3.keySet()) != null) {
                try {
                    kevaLIZ2.storeString(strRelease2, GsonUtil.toJson(setKeySet));
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.exp2.seq.loa.KevaSequenceLoader$aSyncSaveSequence$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.w("KevaStoreGsonObjectError", "can not read or parse data to " + Set.class.getSimpleName() + ", content=" + setKeySet, e2);
                    return;
                }
            }
            kevaLIZ2.erase(strRelease2);
        }
    }
}
