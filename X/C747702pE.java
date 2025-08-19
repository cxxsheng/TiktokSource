package X;

import android.graphics.Typeface;
import com.bytedance.ies.ugc.aweme.cube.api.font.ICubeFontService;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeFontService;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.02pE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C747702pE {
    public static final ICubeFontService LIZ;
    public static final ConcurrentHashMap<String, Typeface> LIZIZ;

    static {
        ICubeFontService iCubeFontServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICubeFontService.class, false);
        if (serviceFromMap != null) {
            iCubeFontServiceLIZ = (ICubeFontService) serviceFromMap;
        } else {
            iCubeFontServiceLIZ = CubeFontService.LIZ();
        }
        LIZ = iCubeFontServiceLIZ;
        LIZIZ = new ConcurrentHashMap<>();
    }
}
