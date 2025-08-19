package X;

import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355030lFy {
    public static final /* synthetic */ int LIZJ = 0;
    public final Map<String, Disposable> LIZ;
    public final HashMap<String, ArrayList<Object>> LIZIZ;

    public C1355030lFy(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = new HashMap<>();
    }
}
