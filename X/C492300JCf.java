package X;

import com.bytedance.bdp.appbase.settings.dao.LockObject;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492300JCf {
    public static LockObject LIZ(File lockFile) {
        LockObject lockObjectPutIfAbsent;
        Intrinsics.checkNotNullParameter(lockFile, "lockFile");
        ConcurrentHashMap<String, LockObject> concurrentHashMap = LockObject.lockMap;
        LockObject lockObject = concurrentHashMap.get(lockFile.getAbsolutePath());
        if (lockObject == null && (lockObjectPutIfAbsent = concurrentHashMap.putIfAbsent(lockFile.getAbsolutePath(), (lockObject = new LockObject(lockFile)))) != null) {
            return lockObjectPutIfAbsent;
        }
        return lockObject;
    }
}
