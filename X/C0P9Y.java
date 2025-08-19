package X;

import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P9Y, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P9Y {
    public static final Map<String, PublishSubject<Object>> LIZ = new LinkedHashMap();

    static {
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create()");
    }

    public static PublishSubject LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, PublishSubject<Object>> map = LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(key) == null) {
            PublishSubject<Object> publishSubjectCreate = PublishSubject.create();
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
            map.put(key, publishSubjectCreate);
            return publishSubjectCreate;
        }
        return (PublishSubject) linkedHashMap.get(key);
    }
}
