package X;

import android.app.Activity;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0wBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775320wBr {
    public static final Collection<String> LIZLLL = Collections.unmodifiableList(Arrays.asList("UPC_A", "UPC_E", "EAN_8", "EAN_13", "RSS_14"));
    public static final Collection<String> LJ = Collections.unmodifiableList(Arrays.asList("UPC_A", "UPC_E", "EAN_8", "EAN_13", "CODE_39", "CODE_93", "CODE_128", "ITF", "RSS_14", "RSS_EXPANDED"));
    public static final Collection<String> LJFF = Collections.singleton("QR_CODE");
    public static final Collection<String> LJI = Collections.singleton("DATA_MATRIX");
    public final Activity LIZ;
    public final Map<String, Object> LIZIZ = new HashMap(3);
    public Class<?> LIZJ;

    public C1775320wBr(Activity activity) {
        this.LIZ = activity;
    }
}
