package X;

import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mlu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582310Mlu {
    public static final Map<String, C582310Mlu> LIZJ = new LinkedHashMap();
    public final C582350Mly LIZ;
    public final List<ECLynxCard> LIZIZ;

    public C582310Mlu(C582350Mly config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new ArrayList();
    }
}
