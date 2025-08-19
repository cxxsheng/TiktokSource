package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0fLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127670fLG extends AbstractC1127720fLL<C1102960ehP> {
    public final String c = "VideoInfoEvent";
    public final String d = "videoInfoTrigger";

    @Override // X.InterfaceC1127730fLM
    public final String getKey() {
        return this.c;
    }

    @Override // X.AbstractC1127720fLL
    public final void LIZJ() {
        C1102960ehP currentVideoInfo;
        InterfaceC1102540egj interfaceC1102540egj = new InterfaceC1102540egj() { // from class: X.0fLI
            @Override // X.InterfaceC1102540egj
            public final void LIZ(C1102960ehP c1102960ehP) {
                String str = this.LIZ.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("new video info: ");
                sb.append(c1102960ehP);
                C1102220egD.LIZ(str, StringBuilderCache.release(sb));
                this.LIZ.LIZ(c1102960ehP);
            }
        };
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        Object obj2 = null;
        if (!(obj instanceof InterfaceC1102510egg)) {
            obj = null;
        }
        InterfaceC1102510egg interfaceC1102510egg = (InterfaceC1102510egg) obj;
        if (interfaceC1102510egg != null) {
            interfaceC1102510egg.LIZ(interfaceC1102540egj);
        }
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
        if (obj3 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj3 instanceof InterfaceC1102510egg) {
            obj2 = obj3;
        }
        InterfaceC1102510egg interfaceC1102510egg2 = (InterfaceC1102510egg) obj2;
        if (interfaceC1102510egg2 != null && (currentVideoInfo = interfaceC1102510egg2.getCurrentVideoInfo()) != null) {
            LIZ(currentVideoInfo);
        }
    }
}
