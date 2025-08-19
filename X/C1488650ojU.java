package X;

import com.ss.android.ugc.aweme.feed.model.poi.LifeAnchorExceptionInfoStruct;
import java.util.HashMap;

/* renamed from: X.0ojU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1488650ojU {
    public static final HashMap<String, Boolean> LIZ = new HashMap<>();
    public static final HashMap<String, LifeAnchorExceptionInfoStruct> LIZIZ = new HashMap<>();

    public static LifeAnchorExceptionInfoStruct LIZ(String str) {
        if (str != null) {
            return LIZIZ.get(str);
        }
        return null;
    }
}
