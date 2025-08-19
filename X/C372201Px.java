package X;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C372201Px {
    public static final Set<String> LIZ = new LinkedHashSet();

    @JvmStatic
    public static final void LIZ(String key, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(action, "action");
        Set<String> set = LIZ;
        if (!set.contains(key)) {
            set.add(key);
            action.invoke();
        }
    }
}
