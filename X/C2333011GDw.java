package X;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333011GDw implements InterfaceC2333021GDx, InterfaceC2333031GDy {
    public final Function0<List<C1GE3<?, ?>>> LIZ;
    public final Map<String, Integer> LIZIZ;

    @Override // X.InterfaceC2333031GDy
    public final int LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Integer num = (Integer) ((LinkedHashMap) this.LIZIZ).get(tag);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC2333021GDx
    public final <C, D> List<C1GE3<C, D>> create(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!this.LIZIZ.containsKey(tag)) {
            return null;
        }
        Collection collectionInvoke = this.LIZ.invoke();
        Intrinsics.checkNotNull(collectionInvoke, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.cache.pipeline.Processor<C of com.ss.android.ugc.aweme.cache.processor.factory.TagProcessorFactory.create, D of com.ss.android.ugc.aweme.cache.processor.factory.TagProcessorFactory.create>>");
        return (List) collectionInvoke;
    }

    public static void LIZIZ(C2333011GDw c2333011GDw, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        c2333011GDw.LIZIZ.put(tag, 0);
    }

    public C2333011GDw(String targetTag, Function0 creator) {
        Intrinsics.checkNotNullParameter(targetTag, "targetTag");
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        linkedHashMap.put(targetTag, 0);
    }
}
