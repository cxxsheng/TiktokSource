package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C621202Nr implements C02O2 {
    public static final C621202Nr LIZ = new C621202Nr();

    @Override // X.C02O2
    public final Object LIZIZ(Object v, String k, KClass type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        try {
            if (!(v instanceof String)) {
                return null;
            }
            String string = StringsKt__StringsKt.trim((CharSequence) v).toString();
            if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                return Boolean.valueOf(Boolean.parseBoolean(string));
            }
            if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                return Integer.valueOf(Integer.parseInt(string));
            }
            if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                return Long.valueOf(Long.parseLong(string));
            }
            if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                return Short.valueOf(Short.parseShort(string));
            }
            if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                return Byte.valueOf(Byte.parseByte(string));
            }
            if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                return Float.valueOf(Float.parseFloat(string));
            }
            if (!Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(string));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.be.CommonPropertyConverter$GetterString", "convertValueGetter", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                return null;
            }
            return objCreateFailure;
        }
    }
}
