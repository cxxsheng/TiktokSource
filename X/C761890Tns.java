package X;

import com.ss.android.ugc.aweme.data.CreationModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761890Tns {
    public final ConcurrentHashMap<InterfaceC673080QLn, CreationModel> LIZ = new ConcurrentHashMap<>();

    public final CreationModel LIZ(InterfaceC673080QLn scope) {
        CreationModel creationModelPutIfAbsent;
        Intrinsics.checkNotNullParameter(scope, "scope");
        ConcurrentHashMap<InterfaceC673080QLn, CreationModel> concurrentHashMap = this.LIZ;
        CreationModel creationModel = concurrentHashMap.get(scope);
        if (creationModel == null && (creationModelPutIfAbsent = concurrentHashMap.putIfAbsent(scope, (creationModel = new CreationModel(null)))) != null) {
            creationModel = creationModelPutIfAbsent;
        }
        return creationModel;
    }
}
