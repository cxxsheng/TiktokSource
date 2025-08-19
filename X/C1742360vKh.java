package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742360vKh {
    @JvmStatic
    public static final String LIZJ(Object o) {
        Intrinsics.checkNotNullParameter(o, "o");
        IIMInternalService.Companion.getClass();
        Gson gsonLJIIZILJ = C1844710xzm.LIZ().getUtilService().LJIIZILJ();
        Intrinsics.checkNotNull(gsonLJIIZILJ);
        String json = GsonProtectorUtils.toJson(gsonLJIIZILJ, o);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @JvmStatic
    public static final Object LIZ(Class clazz, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IIMInternalService.Companion.getClass();
        Gson gsonLJIIZILJ = C1844710xzm.LIZ().getUtilService().LJIIZILJ();
        Intrinsics.checkNotNull(gsonLJIIZILJ);
        return GsonProtectorUtils.fromJson(gsonLJIIZILJ, str, clazz);
    }

    @JvmStatic
    public static final List LIZIZ(Class clazz, String str) {
        List mutableList;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IIMInternalService.Companion.getClass();
        Gson gsonLJIIZILJ = C1844710xzm.LIZ().getUtilService().LJIIZILJ();
        Intrinsics.checkNotNull(gsonLJIIZILJ);
        Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(gsonLJIIZILJ, str, clazz);
        if (objArr == null || (mutableList = ArraysKt___ArraysKt.toMutableList(objArr)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }
}
