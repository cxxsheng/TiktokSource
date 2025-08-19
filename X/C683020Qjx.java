package X;

import android.graphics.Bitmap;
import com.ss.android.vesdk.VEMediaParser;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683020Qjx implements C1F85 {
    public final Map<String, VEMediaParser> LIZ = new LinkedHashMap();

    @Override // X.C1F85
    public final void onCleared() {
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            VEMediaParser vEMediaParser = (VEMediaParser) ((Map.Entry) it.next()).getValue();
            if (vEMediaParser != null) {
                vEMediaParser.release();
            }
        }
    }

    @Override // X.C1F85
    public final Bitmap LIZ(int i, long j, int i2, String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.length() == 0) {
            return null;
        }
        if (z) {
            return C677640QbH.LIZ((int) C677640QbH.LIZIZ(15), (int) C677640QbH.LIZIZ(24), path);
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ;
        Object obj = linkedHashMap.get(path);
        Object obj2 = obj;
        if (obj == null) {
            VEMediaParser vEMediaParser = new VEMediaParser();
            vEMediaParser.init(path);
            linkedHashMap.put(path, vEMediaParser);
            obj2 = vEMediaParser;
        }
        return ((VEMediaParser) obj2).getVideoFrame((int) j, i, i2, false);
    }
}
