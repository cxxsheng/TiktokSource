package X;

import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostStorage;
import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18RR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RR {
    public static Keva LIZ(String str) {
        ConcurrentHashMap<String, Keva> concurrentHashMap = ClassroomHostStorage.CACHE;
        Keva keva = concurrentHashMap.get(str);
        if (keva == null) {
            Keva repo = Keva.getRepo(str);
            concurrentHashMap.put(str, repo);
            Intrinsics.checkNotNullExpressionValue(repo, "also(...)");
            return repo;
        }
        return keva;
    }
}
