package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02K4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02K4 {
    public static final boolean LIZIZ(Class<?> cls) {
        if (!Intrinsics.areEqual(cls, Double.TYPE) && !Intrinsics.areEqual(cls, Double.class) && !Intrinsics.areEqual(cls, Double.TYPE)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(Class<?> isDirectType) {
        Intrinsics.checkNotNullParameter(isDirectType, "$this$isDirectType");
        if (!isDirectType.isPrimitive() && !isDirectType.isAssignableFrom(String.class) && !isDirectType.isAssignableFrom(JSONObject.class) && !isDirectType.isAssignableFrom(JSONArray.class) && !Intrinsics.areEqual(isDirectType, Boolean.class) && !Intrinsics.areEqual(isDirectType, Integer.class) && !Intrinsics.areEqual(isDirectType, Float.class) && !Intrinsics.areEqual(isDirectType, Long.class) && !Intrinsics.areEqual(isDirectType, Double.class)) {
            return false;
        }
        return true;
    }

    public static final void LIZJ(Class cls, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj);
        sb.append(" cannot cast to ");
        sb.append(cls.getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final Object LJ(Class type, Object smartCastAs) {
        Intrinsics.checkNotNullParameter(smartCastAs, "$this$smartCastAs");
        Intrinsics.checkNotNullParameter(type, "type");
        if (smartCastAs instanceof String) {
            if (!Intrinsics.areEqual(type, String.class)) {
                Class cls = Integer.TYPE;
                if (!Intrinsics.areEqual(type, cls) && !Intrinsics.areEqual(type, Integer.class) && !Intrinsics.areEqual(type, cls)) {
                    Class cls2 = Float.TYPE;
                    if (!Intrinsics.areEqual(type, cls2) && !Intrinsics.areEqual(type, Float.class) && !Intrinsics.areEqual(type, cls2)) {
                        Class cls3 = Long.TYPE;
                        if (!Intrinsics.areEqual(type, cls3) && !Intrinsics.areEqual(type, Long.class) && !Intrinsics.areEqual(type, cls3)) {
                            if (LIZIZ(type)) {
                                smartCastAs = Double.valueOf(Double.parseDouble((String) smartCastAs));
                            } else {
                                Class cls4 = Boolean.TYPE;
                                if (!Intrinsics.areEqual(type, cls4) && !Intrinsics.areEqual(type, Boolean.class) && !Intrinsics.areEqual(type, cls4)) {
                                    LIZJ(type, smartCastAs);
                                    throw null;
                                }
                                smartCastAs = Boolean.valueOf(Boolean.parseBoolean((String) smartCastAs));
                            }
                        } else {
                            smartCastAs = Long.valueOf(Long.parseLong((String) smartCastAs));
                        }
                    } else {
                        smartCastAs = Float.valueOf(Float.parseFloat((String) smartCastAs));
                    }
                } else {
                    smartCastAs = Integer.valueOf(Integer.parseInt((String) smartCastAs));
                }
            }
        } else if (smartCastAs instanceof Number) {
            Class cls5 = Integer.TYPE;
            if (!Intrinsics.areEqual(type, cls5) && !Intrinsics.areEqual(type, Integer.class) && !Intrinsics.areEqual(type, cls5)) {
                Class cls6 = Float.TYPE;
                if (!Intrinsics.areEqual(type, cls6) && !Intrinsics.areEqual(type, Float.class) && !Intrinsics.areEqual(type, cls6)) {
                    Class cls7 = Long.TYPE;
                    if (!Intrinsics.areEqual(type, cls7) && !Intrinsics.areEqual(type, Long.class) && !Intrinsics.areEqual(type, cls7)) {
                        if (LIZIZ(type)) {
                            smartCastAs = Double.valueOf(((Number) smartCastAs).doubleValue());
                        } else {
                            LIZJ(type, smartCastAs);
                            throw null;
                        }
                    } else {
                        smartCastAs = Long.valueOf(((Number) smartCastAs).longValue());
                    }
                } else {
                    smartCastAs = Float.valueOf(((Number) smartCastAs).floatValue());
                }
            } else {
                smartCastAs = Integer.valueOf(((Number) smartCastAs).intValue());
            }
        } else if (smartCastAs instanceof JSONObject) {
            if (!Intrinsics.areEqual(type, JSONObject.class)) {
                if (Intrinsics.areEqual(type, String.class)) {
                    smartCastAs = smartCastAs.toString();
                } else if (!Map.class.isAssignableFrom(type)) {
                    LIZJ(type, smartCastAs);
                    throw null;
                }
            }
        } else if (smartCastAs instanceof Boolean) {
            Class cls8 = Boolean.TYPE;
            if (!Intrinsics.areEqual(type, cls8) && !Intrinsics.areEqual(type, Boolean.class) && !Intrinsics.areEqual(type, cls8)) {
                if (Intrinsics.areEqual(type, String.class)) {
                    smartCastAs = smartCastAs.toString();
                } else {
                    LIZJ(type, smartCastAs);
                    throw null;
                }
            }
        } else {
            LIZJ(type, smartCastAs);
            throw null;
        }
        if (!(smartCastAs instanceof Object)) {
            return null;
        }
        return smartCastAs;
    }

    public static final void LIZLLL(Object obj, Field safelySet, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(safelySet, "$this$safelySet");
        Intrinsics.checkNotNullParameter(obj, "obj");
        try {
            safelySet.set(obj, obj2);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TinyJson: Field.safelySet() occurs failure when set ");
            sb.append(String.valueOf(obj2));
            sb.append(" into ");
            sb.append(safelySet.getName());
            System.out.println((Object) StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new RuntimeException("Tiny json set field failed", e);
        }
    }
}
