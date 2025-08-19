package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sweep.tools.model.SQLDBStat;
import com.bytedance.sweep.tools.model.SQLMemoryInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0it0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263910it0 {
    public static final C1263910it0 LIZ = new C1263910it0();
    public static volatile boolean LIZIZ;
    public static Method LIZJ;
    public static Field LIZLLL;
    public static Field LJ;
    public static Field LJFF;
    public static Field LJI;
    public static Field LJII;
    public static Field LJIIIIZZ;
    public static Field LJIIIZ;
    public static Field LJIIJ;
    public static Field LJIIJJI;
    public static Field LJIIL;
    public static Field LJIILIIL;

    @JvmStatic
    public static final SQLMemoryInfo LIZIZ() {
        if (!LIZIZ) {
            synchronized (LIZ) {
                try {
                    Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.database.sqlite.SQLiteDebug").getDeclaredMethod("getDatabaseInfo", new Class[0]);
                    declaredMethod.setAccessible(true);
                    LIZJ = declaredMethod;
                    Class pagerStatsClz = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.database.sqlite.SQLiteDebug$PagerStats");
                    Intrinsics.checkNotNullExpressionValue(pagerStatsClz, "pagerStatsClz");
                    LIZLLL = LIZ(pagerStatsClz, "memoryUsed");
                    LJ = LIZ(pagerStatsClz, "pageCacheOverflow");
                    LJFF = LIZ(pagerStatsClz, "largestMemAlloc");
                    LJI = LIZ(pagerStatsClz, "dbStats");
                    Class dbStatsClz = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.database.sqlite.SQLiteDebug$DbStats");
                    Intrinsics.checkNotNullExpressionValue(dbStatsClz, "dbStatsClz");
                    LJII = LIZ(dbStatsClz, "dbName");
                    LJIIIIZZ = LIZ(dbStatsClz, "pageSize");
                    LJIIIZ = LIZ(dbStatsClz, "dbSize");
                    Field fieldLIZ = LIZ(dbStatsClz, "cacheHits");
                    LJIIJ = fieldLIZ;
                    if (fieldLIZ == null) {
                        LJIILIIL = LIZ(dbStatsClz, "cache");
                    } else {
                        LJIIJJI = LIZ(dbStatsClz, "cacheMisses");
                        LJIIL = LIZ(dbStatsClz, "cacheSize");
                    }
                    LIZIZ = true;
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } finally {
                }
            }
        }
        SQLMemoryInfo sQLMemoryInfo = new SQLMemoryInfo(-1, -1, -1, new ArrayList());
        try {
            Method method = LIZJ;
            Intrinsics.checkNotNull(method);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
            Field field = LIZLLL;
            if (field != null) {
                Intrinsics.checkNotNull(field);
                Object obj = field.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                if (obj != null) {
                    sQLMemoryInfo.setMemoryUsed(((Integer) obj).intValue());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            }
            Field field2 = LJ;
            if (field2 != null) {
                Intrinsics.checkNotNull(field2);
                Object obj2 = field2.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                if (obj2 != null) {
                    sQLMemoryInfo.setPageCacheOverFlow(((Integer) obj2).intValue());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            }
            Field field3 = LJFF;
            if (field3 != null) {
                Intrinsics.checkNotNull(field3);
                Object obj3 = field3.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                if (obj3 != null) {
                    sQLMemoryInfo.setMallocSize(((Integer) obj3).intValue());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            }
            sQLMemoryInfo.setDbStats(new ArrayList());
            Field field4 = LJI;
            if (field4 != null) {
                Intrinsics.checkNotNull(field4);
                Object obj4 = field4.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                if (obj4 != null) {
                    for (Object obj5 : (List) obj4) {
                        SQLDBStat sQLDBStat = new SQLDBStat("", -1L, -1L, -1, -1, -1, -1);
                        Field field5 = LJII;
                        if (field5 != null) {
                            Intrinsics.checkNotNull(field5);
                            Object obj6 = field5.get(obj5);
                            if (obj6 != null) {
                                sQLDBStat.setDbName((String) obj6);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        }
                        Field field6 = LJIIIIZZ;
                        if (field6 != null) {
                            Intrinsics.checkNotNull(field6);
                            Object obj7 = field6.get(obj5);
                            if (obj7 != null) {
                                sQLDBStat.setPageSize(((Long) obj7).longValue());
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                        }
                        Field field7 = LJIIIZ;
                        if (field7 != null) {
                            Intrinsics.checkNotNull(field7);
                            Object obj8 = field7.get(obj5);
                            if (obj8 != null) {
                                sQLDBStat.setDbSize(((Long) obj8).longValue());
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                        }
                        Field field8 = LJIILIIL;
                        if (field8 != null) {
                            Intrinsics.checkNotNull(field8);
                            Object obj9 = field8.get(obj5);
                            if (obj9 != null) {
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) obj9, new String[]{"/"}, false, 0, 6, (Object) null);
                                if (listSplit$default.size() == 3) {
                                    sQLDBStat.setCacheHits(Integer.parseInt((String) listSplit$default.get(0)));
                                    sQLDBStat.setCacheMisses(Integer.parseInt((String) listSplit$default.get(1)));
                                    sQLDBStat.setCacheSize(Integer.parseInt((String) listSplit$default.get(2)));
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else {
                            Field field9 = LJIIJ;
                            if (field9 != null) {
                                Intrinsics.checkNotNull(field9);
                                Object obj10 = field9.get(obj5);
                                if (obj10 != null) {
                                    sQLDBStat.setCacheHits(((Integer) obj10).intValue());
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                                }
                            }
                            Field field10 = LJIIJJI;
                            if (field10 != null) {
                                Intrinsics.checkNotNull(field10);
                                Object obj11 = field10.get(obj5);
                                if (obj11 != null) {
                                    sQLDBStat.setCacheMisses(((Integer) obj11).intValue());
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                                }
                            }
                            Field field11 = LJIIL;
                            if (field11 != null) {
                                Intrinsics.checkNotNull(field11);
                                Object obj12 = field11.get(obj5);
                                if (obj12 != null) {
                                    sQLDBStat.setCacheSize(((Integer) obj12).intValue());
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                                }
                            } else {
                                continue;
                            }
                        }
                        sQLMemoryInfo.getDbStats().add(sQLDBStat);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return sQLMemoryInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.com.SQLHelper", "getSQLInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return sQLMemoryInfo;
        }
    }

    public static Field LIZ(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.com.SQLHelper", "getDeclaredField", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
