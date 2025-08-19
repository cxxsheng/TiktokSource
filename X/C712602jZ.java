package X;

import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import java.io.BufferedReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C712602jZ<T> {
    public final String LIZ;
    public final String LIZIZ;
    public final Function2<String, BufferedReader, T> LIZJ;
    public final ConcurrentHashMap<String, T> LIZLLL;
    public final C1537780q0j LJ;

    public final void LIZ() {
        Map mapLIZ = C707202ih.LIZ(this.LJ, this.LIZ);
        Map mapLIZ2 = C707202ih.LIZ(this.LJ, this.LIZIZ);
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_LATCH_PB_COMPLETE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_LATCH_PB_COMPLETE.value");
        if (boolLIZ.booleanValue()) {
            for (Map.Entry entry : MapsKt___MapsKt.asSequence(MapsKt__MapsKt.plus(mapLIZ, mapLIZ2))) {
                Object key = entry.getKey();
                this.LIZLLL.put(key, this.LIZJ.invoke(key, entry.getValue()));
            }
            return;
        }
        for (Map.Entry entry2 : MapsKt___MapsKt.asSequence(mapLIZ)) {
            Object key2 = entry2.getKey();
            this.LIZLLL.put(key2, this.LIZJ.invoke(key2, entry2.getValue()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C712602jZ(String relativePath, String relativePathV2, Function2<? super String, ? super BufferedReader, ? extends T> createInstance) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(relativePathV2, "relativePathV2");
        Intrinsics.checkNotNullParameter(createInstance, "createInstance");
        this.LIZ = relativePath;
        this.LIZIZ = relativePathV2;
        this.LIZJ = createInstance;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new C1537780q0j(0);
    }
}
