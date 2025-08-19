package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0vxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766500vxd {
    @JvmStatic
    public static void LIZ(String[] libs) {
        Intrinsics.checkNotNullParameter(libs, "libs");
        if (C1766510vxe.LIZ) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = libs.length;
        int i = 0;
        while (i < length) {
            String strSubstring = libs[i];
            i++;
            if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "lib", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strSubstring, ".so", false, 2, null)) {
                strSubstring = strSubstring.substring(3, strSubstring.length() - 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            if (!((ArrayList) C1766510vxe.LIZJ).contains(strSubstring) && ((ArrayList) C1766510vxe.LIZIZ).contains(strSubstring)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lib");
                sb.append(strSubstring);
                sb.append(".so");
                arrayList.add(StringBuilderCache.release(sb));
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            try {
                List mutableList = ArraysKt___ArraysKt.toMutableList(array);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : mutableList) {
                    if (true ^ ((ArrayList) C1766510vxe.LIZLLL).contains((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty() && C1766510vxe.LJI) {
                    Method method = C1766510vxe.LJFF;
                    if (method != null) {
                        Class<?> cls = C1766510vxe.LJ;
                        Object[] objArr = new Object[2];
                        Object[] array2 = arrayList2.toArray(new String[0]);
                        if (array2 != null) {
                            objArr[0] = array2;
                            objArr[1] = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, objArr);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        }
                    }
                    ((ArrayList) C1766510vxe.LIZLLL).addAll(arrayList2);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tecommonenvinitializer.diagnosis.VEHookWrapper$Companion", "hooks", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
