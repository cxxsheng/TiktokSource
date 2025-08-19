package X;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842160Wu3 {
    public static final Map<Integer, InterfaceC843780Wwf> LIZ = new LinkedHashMap();

    public static InterfaceC843780Wwf LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iIdentityHashCode = System.identityHashCode(context);
        return (InterfaceC843780Wwf) ((LinkedHashMap) LIZ).get(Integer.valueOf(iIdentityHashCode));
    }
}
