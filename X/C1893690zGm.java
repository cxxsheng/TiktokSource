package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.hybrid_impl.lynx.GameCpAnnieLynxViewClient;
import com.bytedance.android.monitorV2.lynx_helper.MonitorLynxViewClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.LynxViewClientGroup;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.LynxContext;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893690zGm {
    public static final boolean LIZIZ(LynxViewClient lynxViewClient) {
        Object objCreateFailure;
        if (lynxViewClient == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.anniex.solutions.card.dispatcher.AirSolutionLynxViewClient").isInstance(lynxViewClient));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.lyn16", "isair1sol2lyvcli", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final boolean LIZJ(LynxViewClient lynxViewClient) {
        Object objCreateFailure;
        if (lynxViewClient == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.annie.lynx.LynxComponent$AnnieLynxViewClient").isInstance(lynxViewClient));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.lyn16", "isannlyvcli", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final boolean LIZLLL(LynxViewClient lynxViewClient) {
        Object objCreateFailure;
        if (lynxViewClient == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.anniex.ui.AnnieXDefaultLynxViewClient").isInstance(lynxViewClient));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.lyn16", "isannxdeflyvcli", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final boolean LJ(LynxViewClient lynxViewClient) {
        Object objCreateFailure;
        if (lynxViewClient == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.lynx.impl.DefaultLynxViewClient").isInstance(lynxViewClient));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.lyn16", "isannxlyvcli", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final boolean LJFF(LynxViewClient lynxViewClient) {
        Object objCreateFailure;
        Class<?> declaringClass;
        if (lynxViewClient == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxTemplateRender$LogLynxViewClient").isInstance(lynxViewClient));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.lyn16", "islytemren", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            Class<?> cls = lynxViewClient.getClass();
            if (!cls.isMemberClass() || (declaringClass = cls.getDeclaringClass()) == null || !LynxTemplateRender.class.isAssignableFrom(declaringClass)) {
                return false;
            }
        }
        return true;
    }

    public static final Triple<Boolean, String, Object> LIZ(LynxContext lynxContext, String sense, Map<String, Object> params) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C1884220z1V c1884220z1V;
        CopyOnWriteArrayList copyOnWriteArrayList;
        String str;
        int iIntValue;
        Intrinsics.checkNotNullParameter(lynxContext, "<this>");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        C965380b7V value = C1884350z1i.LIZ.getValue();
        ArrayList arrayList = null;
        if (!value.LIZ()) {
            GameCPLogger.LIZIZ("HybridCardRecyclePool", "hookImageInterceptor: fail, switch is close.");
            return new Triple<>(Boolean.FALSE, "switch_master_close", null);
        }
        Map<String, C1884220z1V> mapLIZLLL = value.LIZLLL();
        if (mapLIZLLL != null && (c1884220z1V = mapLIZLLL.get(sense)) != null && c1884220z1V.LIZIZ()) {
            ImageInterceptor imageInterceptor = lynxContext.imageInterceptor();
            if (imageInterceptor instanceof LynxViewClientGroup) {
                try {
                    Field declaredField = imageInterceptor.getClass().getDeclaredField("mClients");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(imageInterceptor);
                    if ((obj instanceof CopyOnWriteArrayList) && (copyOnWriteArrayList = (CopyOnWriteArrayList) obj) != null) {
                        Iterable iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : iterableWithIndex) {
                            LynxViewClient lynxViewClient = (LynxViewClient) ((IndexedValue) obj2).getValue();
                            if (LIZJ(lynxViewClient) || LJ(lynxViewClient) || LIZLLL(lynxViewClient)) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(Integer.valueOf(((IndexedValue) it.next()).getIndex()));
                        }
                        if (!(!arrayList3.isEmpty()) || arrayList3.size() != 1 || (iIntValue = ((Number) arrayList3.get(0)).intValue()) == -1) {
                            str = "no_find_first";
                            int size = copyOnWriteArrayList.size();
                            if (size != 4) {
                                if (size == 5) {
                                    Iterable iterableWithIndex2 = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList);
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj3 : iterableWithIndex2) {
                                        LynxViewClient lynxViewClient2 = (LynxViewClient) ((IndexedValue) obj3).getValue();
                                        if (!(lynxViewClient2 instanceof LynxViewClientGroup) && !(lynxViewClient2 instanceof MonitorLynxViewClient) && !LJFF(lynxViewClient2) && !LIZIZ(lynxViewClient2)) {
                                            arrayList4.add(obj3);
                                        }
                                    }
                                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                                    Iterator it2 = arrayList4.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(Integer.valueOf(((IndexedValue) it2.next()).getIndex()));
                                    }
                                }
                            } else {
                                Iterable iterableWithIndex3 = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList);
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj4 : iterableWithIndex3) {
                                    LynxViewClient lynxViewClient3 = (LynxViewClient) ((IndexedValue) obj4).getValue();
                                    if (!(lynxViewClient3 instanceof LynxViewClientGroup) && !(lynxViewClient3 instanceof MonitorLynxViewClient) && !LJFF(lynxViewClient3)) {
                                        arrayList5.add(obj4);
                                    }
                                }
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                                Iterator it3 = arrayList5.iterator();
                                while (it3.hasNext()) {
                                    arrayList.add(Integer.valueOf(((IndexedValue) it3.next()).getIndex()));
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("hookImageInterceptor: normal find is fail, other find way result is nonMatchingIndices=");
                            sb.append(arrayList);
                            sb.append(' ');
                            GameCPLogger.LIZIZ("HybridCardRecyclePool", StringBuilderCache.release(sb));
                            if (arrayList != null && (!arrayList.isEmpty()) && arrayList.size() == 1) {
                                iIntValue = ((Number) arrayList.get(0)).intValue();
                            } else {
                                iIntValue = -1;
                            }
                        } else {
                            str = null;
                        }
                        if (iIntValue == -1) {
                            GameCPLogger.LIZIZ("HybridCardRecyclePool", "hookImageInterceptor: fail,not find the client.nonMatchingIndices=" + arrayList3);
                            return new Triple<>(Boolean.FALSE, str, null);
                        }
                        LynxViewClient lynxViewClient4 = (LynxViewClient) copyOnWriteArrayList.get(iIntValue);
                        Intrinsics.checkNotNull(lynxViewClient4);
                        GameCpAnnieLynxViewClient gameCpAnnieLynxViewClient = new GameCpAnnieLynxViewClient(lynxViewClient4, sense, c1884220z1V, params);
                        copyOnWriteArrayList.set(iIntValue, gameCpAnnieLynxViewClient);
                        GameCPLogger.LIZJ("HybridCardRecyclePool", "hookImageInterceptor: success. index=" + iIntValue);
                        return new Triple<>(Boolean.TRUE, null, gameCpAnnieLynxViewClient);
                    }
                    return new Triple<>(Boolean.FALSE, null, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.ly.lyn16", "hoimint5", "java/lang/Exception", ProfileManager.VERSION);
                    return new Triple<>(Boolean.FALSE, e.getMessage(), null);
                }
            }
            GameCPLogger.LIZIZ("HybridCardRecyclePool", "hookImageInterceptor: fail,imageInterceptor is not type of LynxViewClientGroup");
            return new Triple<>(Boolean.FALSE, "type_error", null);
        }
        GameCPLogger.LIZIZ("HybridCardRecyclePool", "hookImageInterceptor: fail, memory switch is close.");
        return new Triple<>(Boolean.FALSE, "switch_memory_close", null);
    }
}
