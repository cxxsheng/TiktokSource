package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306170jzA {
    public static HashMap LIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_private", ProfileManager.VERSION), TuplesKt.to("relation_type", "owner"));
    }

    public static void LIZIZ(C1306160jz9 c1306160jz9) {
        Context context;
        String str;
        String name;
        Intrinsics.checkNotNullParameter(c1306160jz9, "<this>");
        View view = c1306160jz9.LJIIJ().LJ;
        if ((view != null || (view = c1306160jz9.LJIIJ().LJFF) != null) && (context = view.getContext()) != null && (str = c1306160jz9.LJIIJ().LIZLLL) != null) {
            Bundle bundle = c1306160jz9.LJIIJ().LIZJ;
            c1306160jz9.LJIIIZ = null;
            Bundle bundle2 = new Bundle();
            Field[] declaredFields = C1306160jz9.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                try {
                    boolean zIsAccessible = field.isAccessible();
                    field.setAccessible(true);
                    Object obj = field.get(c1306160jz9);
                    field.setAccessible(zIsAccessible);
                    if (obj != null) {
                        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                        if (serializedName != null && (name = serializedName.value()) != null && name.length() > 0) {
                            if (name.length() != 0) {
                                ModelExtKt.LJIIJJI(bundle2, name, obj);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } else {
                            name = field.getName();
                        }
                        Intrinsics.checkNotNull(name);
                        ModelExtKt.LJIIJJI(bundle2, name, obj);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ba.ut.mod3", "tbun", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
            smartRouteBuildRoute.withParam(bundle2);
            smartRouteBuildRoute.withBundleAnimation(bundle);
            smartRouteBuildRoute.open();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1306160jz9 LIZJ(X.C1306160jz9 r10) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1306170jzA.LIZJ(X.0jz9):X.0jz9");
    }
}
