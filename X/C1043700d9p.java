package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.observex.SyncableRegister;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043700d9p {
    public static final Map<Class<?>, SyncableRegister> LIZ = new LinkedHashMap();

    static {
        Set<SyncableRegister> services = ServiceManager.get().getServices(SyncableRegister.class);
        if (services != null) {
            for (SyncableRegister syncableRegister : services) {
                Map<Class<?>, SyncableRegister> map = LIZ;
                if (!map.containsKey(syncableRegister.LIZ())) {
                    map.put(syncableRegister.LIZ(), syncableRegister);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SyncableRegister already exists for ");
                    sb.append(syncableRegister.LIZ());
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static InterfaceC1043740d9t LIZ(Comment t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        SyncableRegister syncableRegister = (SyncableRegister) ((LinkedHashMap) LIZ).get(t2.getClass());
        if (syncableRegister == null) {
            Class<? super Object> superclass = t2.getClass().getSuperclass();
            while (true) {
                if (superclass != null) {
                    if (syncableRegister != null) {
                        break;
                    }
                    syncableRegister = (SyncableRegister) ((LinkedHashMap) LIZ).get(superclass);
                    superclass = superclass.getSuperclass();
                } else if (syncableRegister == null) {
                    return null;
                }
            }
        }
        return syncableRegister.LIZIZ(t2);
    }
}
