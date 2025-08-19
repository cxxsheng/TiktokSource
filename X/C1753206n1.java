package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06n1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1753206n1 {
    public static final String LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return GsonProtectorUtils.toJson(new Gson(), obj);
    }
}
