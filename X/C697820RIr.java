package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEMediaParser;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697820RIr implements C1F8C {
    public final Map<String, VEMediaParser> LIZ = new LinkedHashMap();

    @Override // X.C1F8C
    public final void onCleared() {
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            VEMediaParser vEMediaParser = (VEMediaParser) ((Map.Entry) it.next()).getValue();
            if (vEMediaParser != null) {
                vEMediaParser.release();
            }
        }
    }

    @Override // X.C1F8C
    public final Bitmap LIZ(int i, long j, int i2, String path, boolean z) {
        String extension;
        Intrinsics.checkNotNullParameter(path, "path");
        boolean z2 = true;
        if (path.length() == 0) {
            return null;
        }
        if (FileAdapterUtils.LJIJJLI(path) || ((extension = FilesKt__UtilsKt.getExtension(new File(path))) != null && extension.length() != 0)) {
            z2 = false;
        }
        if (FileAdapterUtils.LJIJ(path, z2)) {
            int i3 = C697830RIs.LIZ;
            return C677640QbH.LIZ(C697830RIs.LIZ, C697830RIs.LIZIZ, path);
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
        return ((VEMediaParser) obj2).getVideoFrame((int) j, i, i2, z);
    }
}
