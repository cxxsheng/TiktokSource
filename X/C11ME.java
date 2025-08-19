package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ME, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ME {
    public static final String LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return GsonProtectorUtils.toJson(new Gson(), obj);
    }
}
