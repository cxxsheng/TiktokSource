package X;

import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251420iYr {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object LIZ(C319520CXr option) {
        Intrinsics.checkNotNullParameter(option, "option");
        if (Intrinsics.areEqual(option.LIZLLL(), "op")) {
            List<Object> listLIZJ = option.LIZJ();
            if (listLIZJ == null) {
                return new Object();
            }
            boolean z = true;
            boolean z2 = false;
            if (Intrinsics.areEqual(option.LIZIZ(), "!")) {
                if (!listLIZJ.isEmpty() && C803902yI.LIZ(listLIZJ.get(0))) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (Intrinsics.areEqual(option.LIZIZ(), "&&")) {
                if (listLIZJ.isEmpty()) {
                    return Boolean.FALSE;
                }
                if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
                    Iterator<T> it = listLIZJ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (!C803902yI.LIZ(it.next())) {
                            z = false;
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
            if (Intrinsics.areEqual(option.LIZIZ(), "||")) {
                if (listLIZJ.isEmpty()) {
                    return Boolean.FALSE;
                }
                if ((listLIZJ instanceof Collection) && listLIZJ.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it2 = listLIZJ.iterator();
                    while (it2.hasNext()) {
                        if (C803902yI.LIZ(it2.next())) {
                            break;
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (listLIZJ.size() < 2) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: size less then 2, ");
                sb.append(listLIZJ);
                hybridLogger.e("AirSolution_CalcExecutor", StringBuilderCache.release(sb), null, null);
                return new Object();
            }
            if (Intrinsics.areEqual(option.LIZIZ(), "t")) {
                if (listLIZJ.size() < 3) {
                    HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("error: size less then 3, ");
                    sb2.append(listLIZJ);
                    hybridLogger2.e("AirSolution_CalcExecutor", StringBuilderCache.release(sb2), null, null);
                    return new Object();
                }
                boolean zLIZ = C803902yI.LIZ(listLIZJ.get(0));
                Object obj = listLIZJ.get(1);
                Object obj2 = listLIZJ.get(2);
                if (!zLIZ) {
                    return obj2;
                }
                return obj;
            }
            if ((listLIZJ.get(0) instanceof Number) && (listLIZJ.get(1) instanceof Number)) {
                Object obj3 = listLIZJ.get(0);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Number");
                double dDoubleValue = ((Number) obj3).doubleValue();
                Object obj4 = listLIZJ.get(1);
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Number");
                double dDoubleValue2 = ((Number) obj4).doubleValue();
                String strLIZIZ = option.LIZIZ();
                if (strLIZIZ != null) {
                    int iHashCode = strLIZIZ.hashCode();
                    if (iHashCode != 42) {
                        if (iHashCode != 43) {
                            if (iHashCode != 45) {
                                if (iHashCode != 47) {
                                    if (iHashCode != 1084) {
                                        if (iHashCode != 1921) {
                                            if (iHashCode != 1983) {
                                                switch (iHashCode) {
                                                    case 60:
                                                        if (strLIZIZ.equals("<")) {
                                                            if (dDoubleValue >= dDoubleValue2) {
                                                                z = false;
                                                            }
                                                            return Boolean.valueOf(z);
                                                        }
                                                        break;
                                                    case 61:
                                                        if (strLIZIZ.equals("=")) {
                                                            if (dDoubleValue != dDoubleValue2) {
                                                                z = false;
                                                            }
                                                            return Boolean.valueOf(z);
                                                        }
                                                        break;
                                                    case BaseNotice.CREATOR /* 62 */:
                                                        if (strLIZIZ.equals(">")) {
                                                            if (dDoubleValue <= dDoubleValue2) {
                                                                z = false;
                                                            }
                                                            return Boolean.valueOf(z);
                                                        }
                                                        break;
                                                }
                                            } else if (strLIZIZ.equals(">=")) {
                                                if (dDoubleValue < dDoubleValue2) {
                                                    z = false;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        } else if (strLIZIZ.equals("<=")) {
                                            if (dDoubleValue > dDoubleValue2) {
                                                z = false;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (strLIZIZ.equals("!=")) {
                                        if (dDoubleValue == dDoubleValue2) {
                                            z2 = true;
                                        }
                                        return Boolean.valueOf(!z2);
                                    }
                                } else if (strLIZIZ.equals("/")) {
                                    return Double.valueOf(dDoubleValue / dDoubleValue2);
                                }
                            } else if (strLIZIZ.equals(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                                return Double.valueOf(dDoubleValue - dDoubleValue2);
                            }
                        } else if (strLIZIZ.equals("+")) {
                            return Double.valueOf(dDoubleValue + dDoubleValue2);
                        }
                    } else if (strLIZIZ.equals("*")) {
                        return Double.valueOf(dDoubleValue * dDoubleValue2);
                    }
                }
            } else {
                Object obj5 = listLIZJ.get(0);
                Object obj6 = listLIZJ.get(1);
                String strLIZIZ2 = option.LIZIZ();
                if (strLIZIZ2 != null) {
                    int iHashCode2 = strLIZIZ2.hashCode();
                    if (iHashCode2 != 43) {
                        if (iHashCode2 != 61) {
                            if (iHashCode2 == 1084 && strLIZIZ2.equals("!=")) {
                                return Boolean.valueOf(!Intrinsics.areEqual(obj5, obj6));
                            }
                        } else if (strLIZIZ2.equals("=")) {
                            return Boolean.valueOf(Intrinsics.areEqual(obj5, obj6));
                        }
                    } else if (strLIZIZ2.equals("+")) {
                        if (!(obj5 instanceof String) && !(obj6 instanceof String)) {
                            return new Object();
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(obj5);
                        sb3.append(obj6);
                        return StringBuilderCache.release(sb3);
                    }
                }
                return Boolean.FALSE;
            }
        }
        return new Object();
    }
}
