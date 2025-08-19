package X;

import com.bytedance.gamecp.cloudgame_impl.jsb.utils.JsbRegisterRecordType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Um9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786300Um9 {
    public static final ConcurrentHashMap<String, Disposable> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Disposable> LIZIZ = new ConcurrentHashMap<>();

    public static ConcurrentHashMap LIZIZ(JsbRegisterRecordType jsbRegisterRecordType) {
        int i = C786310UmA.LIZ[jsbRegisterRecordType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LIZIZ;
            }
            throw new NoWhenBranchMatchedException();
        }
        return LIZ;
    }

    public static void LIZJ(JsbRegisterRecordType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C197347123a.LIZLLL("CloudGameJsbRegisterManager", "remove all JSB register");
        ConcurrentHashMap concurrentHashMapLIZIZ = LIZIZ(type);
        Iterator it = concurrentHashMapLIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            ((Disposable) ((Map.Entry) it.next()).getValue()).dispose();
        }
        concurrentHashMapLIZIZ.clear();
    }

    public static void LIZLLL(String instanceKey, JsbRegisterRecordType type) {
        Intrinsics.checkNotNullParameter(instanceKey, "instanceKey");
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove JSB register, instance key: ");
        sb.append(instanceKey);
        C197347123a.LIZLLL("CloudGameJsbRegisterManager", StringBuilderCache.release(sb));
        ConcurrentHashMap concurrentHashMapLIZIZ = LIZIZ(type);
        Disposable disposable = (Disposable) concurrentHashMapLIZIZ.get(instanceKey);
        if (disposable != null) {
            disposable.dispose();
        }
        concurrentHashMapLIZIZ.remove(instanceKey);
    }

    public static void LIZ(String instanceKey, CompositeDisposable disposable, JsbRegisterRecordType type) {
        Intrinsics.checkNotNullParameter(instanceKey, "instanceKey");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add JSB register, instance key: ");
        sb.append(instanceKey);
        C197347123a.LIZLLL("CloudGameJsbRegisterManager", StringBuilderCache.release(sb));
        LIZIZ(type).put(instanceKey, disposable);
    }
}
