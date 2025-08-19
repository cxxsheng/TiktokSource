package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PKN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKN {
    public static final String LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return GsonProtectorUtils.toJson(new Gson(), obj);
    }
}
