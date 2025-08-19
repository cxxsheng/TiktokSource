package X;

import com.bytedance.android.live.browser.jsbridge.protobuf.FileContentUtilKt;
import java.io.BufferedReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C708702iw<T> {
    public final String LIZ;
    public final String LIZIZ;
    public final Function2<String, BufferedReader, T> LIZJ;
    public final ConcurrentHashMap<String, T> LIZLLL;

    public final void LIZ() {
        Map<String, BufferedReader> mapLIZ;
        if (this.LIZIZ.length() > 0) {
            mapLIZ = FileContentUtilKt.LIZ(this.LIZIZ);
        } else {
            mapLIZ = FileContentUtilKt.LIZ(this.LIZ);
        }
        if (mapLIZ.isEmpty()) {
            mapLIZ = FileContentUtilKt.LIZ(this.LIZ);
        }
        for (Map.Entry entry : MapsKt___MapsKt.asSequence(mapLIZ)) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            ConcurrentHashMap<String, T> concurrentHashMap = this.LIZLLL;
            Function2<String, BufferedReader, T> function2 = this.LIZJ;
            Intrinsics.checkNotNull(key);
            concurrentHashMap.put(key, function2.invoke(key, value));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C708702iw(String relativePath, String relativePathV2, Function2<? super String, ? super BufferedReader, ? extends T> createInstance) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(relativePathV2, "relativePathV2");
        Intrinsics.checkNotNullParameter(createInstance, "createInstance");
        this.LIZ = relativePath;
        this.LIZIZ = relativePathV2;
        this.LIZJ = createInstance;
        this.LIZLLL = new ConcurrentHashMap<>();
    }
}
