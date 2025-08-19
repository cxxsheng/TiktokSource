package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02UT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UT {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public static C18TA LIZ(String[] array) {
        Object objCreateFailure;
        long jLongValue;
        Object objCreateFailure2;
        int iIntValue;
        Object objCreateFailure3;
        long jLongValue2;
        Object objCreateFailure4;
        long jLongValue3;
        Intrinsics.checkNotNullParameter(array, "array");
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.LongRef longRef2 = new Ref.LongRef();
        Ref.LongRef longRef3 = new Ref.LongRef();
        Ref.IntRef intRef = new Ref.IntRef();
        int length = array.length;
        String str = GeckoXAdapter.INVALID_BUCKET_ID;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        while (i2 < length) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) array[i2], new String[]{" "}, (boolean) i, i, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                String str2 = (String) listSplit$default.get(i);
                String str3 = (String) listSplit$default.get(1);
                Object obj = null;
                switch (str2.hashCode()) {
                    case -1586287648:
                        if (!str2.equals("raw_ad_id")) {
                            break;
                        } else {
                            try {
                                objCreateFailure = Long.valueOf(Long.parseLong(str3));
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ini.spl19", "f", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                obj = objCreateFailure;
                            }
                            Long l = (Long) obj;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            longRef3.element = jLongValue;
                            break;
                        }
                    case -391047734:
                        if (!str2.equals("hot_show_type")) {
                            break;
                        } else {
                            try {
                                objCreateFailure2 = Integer.valueOf(Integer.parseInt(str3));
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.com1.spl.ini.spl19", "f", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                                obj = objCreateFailure2;
                            }
                            Integer num = (Integer) obj;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            intRef.element = iIntValue;
                            break;
                        }
                    case 3247:
                        if (!str2.equals("et")) {
                            break;
                        } else {
                            try {
                                objCreateFailure3 = Long.valueOf(Long.parseLong(str3));
                                Result.m1866constructorimpl(objCreateFailure3);
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.ie.u.aw.com1.spl.ini.spl19", "f", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure3 = ResultKt.createFailure(th3);
                                Result.m1866constructorimpl(objCreateFailure3);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure3)) {
                                obj = objCreateFailure3;
                            }
                            Long l2 = (Long) obj;
                            if (l2 != null) {
                                jLongValue2 = l2.longValue();
                            } else {
                                jLongValue2 = 0;
                            }
                            longRef2.element = jLongValue2;
                            break;
                        }
                    case 96572:
                        if (!str2.equals("aid")) {
                            break;
                        } else {
                            str = str3;
                            break;
                        }
                    case 111972348:
                        if (!str2.equals("valid")) {
                            break;
                        } else {
                            z = Boolean.parseBoolean(str3);
                            break;
                        }
                    case 986059815:
                        if (!str2.equals("raw_cid")) {
                            break;
                        } else {
                            try {
                                objCreateFailure4 = Long.valueOf(Long.parseLong(str3));
                                Result.m1866constructorimpl(objCreateFailure4);
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.b.ie.u.aw.com1.spl.ini.spl19", "f", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure4 = ResultKt.createFailure(th4);
                                Result.m1866constructorimpl(objCreateFailure4);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure4)) {
                                obj = objCreateFailure4;
                            }
                            Long l3 = (Long) obj;
                            if (l3 != null) {
                                jLongValue3 = l3.longValue();
                            } else {
                                jLongValue3 = 0;
                            }
                            longRef.element = jLongValue3;
                            break;
                        }
                    case 1353658998:
                        if (!str2.equals("disable_hot")) {
                            break;
                        } else {
                            z2 = Boolean.parseBoolean(str3);
                            break;
                        }
                }
            }
            i2++;
            i = 0;
        }
        return new C18TA(intRef.element, longRef.element, longRef3.element, longRef2.element, str, z, z2);
    }
}
