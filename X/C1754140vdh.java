package X;

import Y.ACallableS30S1200000_34;
import android.util.LruCache;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ReverseSenderUseCacheOptExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbMemoryCacheOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ColdLaunchPullExpKeySettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFastPanelReverseExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightInteractionReverseConsumerExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ReversePullConfigSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.ExpResult;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754140vdh {
    public static final List<String> LIZ = (List) ColdLaunchPullExpKeySettings.LIZIZ.getValue();
    public static final int LIZIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    public static final LruCache<String, ExpResult> LIZJ = new LruCache<>(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    public static final LinkedHashMap<String, C1744260vNl<String>> LIZLLL = new LinkedHashMap<>();
    public static final boolean LJ = ((C1754170vdk) ReversePullConfigSettings.LIZIZ.getValue()).LIZ();

    public static boolean LJI() {
        return Intrinsics.areEqual(AbMemoryCacheOpt.LIZ().LIZJ(), Boolean.TRUE);
    }

    static {
        PlatformAbility.LIZIZ.getAwemeUser().LJIIL();
    }

    public static void LJFF() {
        Executor executor = Task.UI_THREAD_EXECUTOR;
        if (((Number) ReverseSenderUseCacheOptExp.LIZ.getValue()).intValue() == 1) {
            executor = Task.BACKGROUND_EXECUTOR;
        }
        Task.call(new Callable() { // from class: X.0Jkq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C1754050vdY.LJ().LJJJIL();
            }
        }, ThreadPoolHelper.getIOExecutor()).continueWith((Continuation) new Continuation() { // from class: X.0Hwl
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Map map = (Map) task.getResult();
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        C1754140vdh.LJ(entry);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ReverseSenderExpHelper useCacheData value = ");
                        sb.append(entry.getValue());
                        sb.append(", key = ");
                        sb.append((String) entry.getKey());
                        IMLog.i(StringBuilderCache.release(sb));
                    }
                    return Unit.INSTANCE;
                }
                return null;
            }
        }, executor);
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        Lazy lazy = IMFastPanelReverseExp.LIZ;
        if (!((Boolean) IMFastPanelReverseExp.LIZ.getValue()).booleanValue() && !Intrinsics.areEqual(LIZ("fast_interaction_section_author_reverse", str), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(String str) {
        Lazy lazy = ImLightInteractionReverseConsumerExp.LIZ;
        if (!((Boolean) ImLightInteractionReverseConsumerExp.LIZ.getValue()).booleanValue() && !Intrinsics.areEqual(LIZ("light_interaction_reverse_receiver", str), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(Map.Entry entry) {
        Map<String, Boolean> mapLIZ;
        if (LJI()) {
            ExpResult expResult = (ExpResult) entry.getValue();
            if (expResult != null && (mapLIZ = expResult.LIZ()) != null) {
                for (Map.Entry<String, Boolean> entry2 : mapLIZ.entrySet()) {
                    if (entry2.getValue().booleanValue()) {
                        LinkedHashMap<String, C1744260vNl<String>> linkedHashMap = LIZLLL;
                        LruCache c1744260vNl = (LruCache) linkedHashMap.get(entry2.getKey());
                        if (c1744260vNl == null) {
                            c1744260vNl = new C1744260vNl(LIZIZ);
                        }
                        c1744260vNl.put(entry.getKey(), C1744260vNl.LIZ);
                        linkedHashMap.put(entry2.getKey(), c1744260vNl);
                    }
                }
                return;
            }
            return;
        }
        LruCache<String, ExpResult> lruCache = LIZJ;
        ExpResult expResult2 = (ExpResult) lruCache.get(entry.getKey());
        if (expResult2 == null) {
            expResult2 = new ExpResult(new LinkedHashMap());
        }
        C03XR.LIZ(expResult2, (ExpResult) entry.getValue());
        lruCache.put(entry.getKey(), expResult2);
    }

    @JvmStatic
    public static final Boolean LIZ(String key, String str) {
        Map<String, Boolean> mapLIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null || !LJ) {
            return null;
        }
        if (LJI()) {
            C1744260vNl<String> c1744260vNl = LIZLLL.get(key);
            if (c1744260vNl != null && c1744260vNl.get(str) != null) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        ExpResult expResult = LIZJ.get(str);
        if (expResult == null || (mapLIZ = expResult.LIZ()) == null) {
            return null;
        }
        return mapLIZ.get(key);
    }

    public static void LIZLLL(String str, List keys, List secUids) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(secUids, "secUids");
        Task.call(new ACallableS30S1200000_34(keys, secUids, str, 10), ThreadPoolHelper.getIOExecutor());
    }
}
