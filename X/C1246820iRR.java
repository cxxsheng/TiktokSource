package X;

import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.lang.reflect.Method;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0iRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246820iRR implements TimonSystem {
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "MakePrivacyEvent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            PrivacyEvent privacyEventLIZ = LIZ(c1246130iQK);
            if (privacyEventLIZ != null) {
                c1246130iQK.a = Integer.valueOf(privacyEventLIZ.F);
                timonEntity.LIZ(privacyEventLIZ.getClass(), privacyEventLIZ);
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(PrivacyEvent.class);
        if (!(c0itfLIZIZ instanceof PrivacyEvent)) {
            c0itfLIZIZ = null;
        }
        PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZIZ;
        if (privacyEvent != null) {
            PrivacyEvent privacyEventLIZ = privacyEvent.LIZ();
            timonEntity.LIZ(privacyEventLIZ.getClass(), privacyEventLIZ);
            return true;
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            boolean z = timonEntity.LIZIZ(C1245210iOq.class) instanceof C1245210iOq;
            PrivacyEvent privacyEventLIZ2 = LIZ(c1246130iQK);
            if (privacyEventLIZ2 != null) {
                c1246130iQK.a = Integer.valueOf(privacyEventLIZ2.F);
                timonEntity.LIZ(privacyEventLIZ2.getClass(), privacyEventLIZ2);
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PrivacyEvent LIZ(C1246130iQK c1246130iQK) {
        Method method;
        Object[] objArr;
        if (c1246130iQK.h) {
            Object obj = c1246130iQK.e;
            Object obj2 = null;
            if (obj != null && (obj instanceof Method) && (method = (Method) obj) != null) {
                StringBuilder sb = StringBuilderCache.get();
                Class<?> declaringClass = method.getDeclaringClass();
                Intrinsics.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
                sb.append(declaringClass.getName());
                sb.append('.');
                sb.append(method.getName());
                String strRelease = StringBuilderCache.release(sb);
                C1246840iRT.LJ.getClass();
                Integer numLIZIZ = C1246840iRT.LIZIZ(C1246840iRT.LIZ.get(strRelease));
                if (numLIZIZ != null) {
                    int iIntValue = numLIZIZ.intValue();
                    Object[] objArr2 = c1246130iQK.f;
                    if (objArr2 != null && objArr2.length != 0) {
                        Object declaringClass2 = objArr2[0];
                        if (declaringClass2 == null) {
                            declaringClass2 = method.getDeclaringClass();
                        }
                        Object[] objArr3 = c1246130iQK.f;
                        if (objArr3 != null && objArr3.length > 1) {
                            if (objArr3 != null) {
                                obj2 = objArr3[1];
                            }
                            obj2 = (Object[]) obj2;
                        }
                        objArr = obj2;
                        obj2 = declaringClass2;
                    } else {
                        objArr = 0;
                    }
                    Class<?> returnType = method.getReturnType();
                    Intrinsics.checkExpressionValueIsNotNull(returnType, "method.returnType");
                    String canonicalName = returnType.getCanonicalName();
                    Class<?> declaringClass3 = method.getDeclaringClass();
                    Intrinsics.checkExpressionValueIsNotNull(declaringClass3, "method.declaringClass");
                    String name = declaringClass3.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "method.declaringClass.name");
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(name, '.', '/', false, 4, (Object) null);
                    String name2 = method.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name2, "method.name");
                    return LIZIZ(obj2, objArr, iIntValue, canonicalName, strReplace$default, name2, true);
                }
            }
            return null;
        }
        Object obj3 = c1246130iQK.e;
        Object[] objArr4 = c1246130iQK.f;
        int iLIZ = c1246130iQK.LIZ();
        String str = c1246130iQK.g;
        String str2 = c1246130iQK.c;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = c1246130iQK.d;
        if (str4 != null) {
            str3 = str4;
        }
        return LIZIZ(obj3, objArr4, iLIZ, str, str2, str3, false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x040c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.helios.api.consumer.PrivacyEvent LIZIZ(java.lang.Object r15, java.lang.Object[] r16, int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1246820iRR.LIZIZ(java.lang.Object, java.lang.Object[], int, java.lang.String, java.lang.String, java.lang.String, boolean):com.bytedance.helios.api.consumer.PrivacyEvent");
    }
}
