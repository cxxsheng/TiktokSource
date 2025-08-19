package X;

import com.ss.android.ugc.aweme.data.CreationModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761930Tnw {
    public static CreationModel.Holder LIZ(ConcurrentHashMap concurrentHashMap, Class cls) {
        Object objPutIfAbsent;
        Object holder = concurrentHashMap.get(cls);
        if (holder == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, (holder = new CreationModel.Holder(null)))) != null) {
            holder = objPutIfAbsent;
        }
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.data.CreationModel.Holder<T of com.ss.android.ugc.aweme.data.CreationModel.Companion.getHolder>");
        return (CreationModel.Holder) holder;
    }
}
