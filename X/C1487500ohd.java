package X;

import android.util.Log;
import com.bytedance.android.live.core.privacy.av.api.PrivacyConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487500ohd implements InterfaceC1487560ohj {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static InterfaceC1487570ohk LIZLLL;
    public static PrivacyConfig LJ;
    public static final C1487500ohd LIZ = new C1487500ohd();
    public static final ConcurrentHashMap<Integer, Boolean> LJFF = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, Boolean> LJI = new ConcurrentHashMap<>();

    @Override // X.InterfaceC1487560ohj
    public final boolean LIZIZ() {
        return LIZJ;
    }

    @Override // X.InterfaceC1487560ohj
    public final boolean LIZLLL() {
        return LIZIZ;
    }

    public static boolean LJ() {
        if (LIZLLL != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1487560ohj
    public final boolean LIZ() {
        return !LIZIZ;
    }

    @Override // X.InterfaceC1487560ohj
    public final boolean LIZJ() {
        return !LIZJ;
    }

    public static void LJFF(int i, int i2) {
        boolean z;
        boolean z2;
        PrivacyConfig privacyConfig;
        List<String> listLIZLLL;
        PrivacyConfig privacyConfig2;
        List<String> listLIZLLL2;
        PrivacyConfig privacyConfig3;
        List<String> listLIZLLL3;
        if (!LJ()) {
            return;
        }
        if (i2 == 1) {
            z = true;
            LJFF.clear();
        } else {
            z = false;
        }
        Integer numValueOf = Integer.valueOf(i);
        Boolean boolValueOf = Boolean.valueOf(z);
        ConcurrentHashMap<Integer, Boolean> concurrentHashMap = LJFF;
        concurrentHashMap.put(numValueOf, boolValueOf);
        Collection<Boolean> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        loop0: while (true) {
            z2 = false;
            for (Boolean bool : collectionValues) {
                if (z2 || bool.booleanValue()) {
                    z2 = true;
                }
            }
        }
        if (LIZIZ != z2) {
            if (z2) {
                if (LJ()) {
                    C1487450ohY.LIZJ.LIZ("onStartAudioCapture");
                    InterfaceC1487570ohk interfaceC1487570ohk = LIZLLL;
                    if (interfaceC1487570ohk != null) {
                        interfaceC1487570ohk.LJ();
                    }
                    PrivacyConfig privacyConfig4 = LJ;
                    if (privacyConfig4 != null && privacyConfig4.LJII() && (privacyConfig3 = LJ) != null && (listLIZLLL3 = privacyConfig3.LIZLLL()) != null && listLIZLLL3.contains("av_operation")) {
                        String stackTraceString = Log.getStackTraceString(new Exception("onStartAudioCapture"));
                        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                        InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
                        String strValueOf = String.valueOf(stackTraceString);
                        Map mapEmptyMap = Collections.emptyMap();
                        Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap(...)");
                        interfaceC1487540ohh.LIZJ(new C1458600nx1("av_operation", "onStartAudioCapture", 0, strValueOf, "", "", "", mapEmptyMap));
                    }
                }
            } else if (LJ()) {
                C1487450ohY.LIZJ.LIZ("onStopAudioCapture");
                InterfaceC1487570ohk interfaceC1487570ohk2 = LIZLLL;
                if (interfaceC1487570ohk2 != null) {
                    interfaceC1487570ohk2.LJLJLLL();
                }
                PrivacyConfig privacyConfig5 = LJ;
                if (privacyConfig5 != null && privacyConfig5.LJII() && (privacyConfig2 = LJ) != null && (listLIZLLL2 = privacyConfig2.LIZLLL()) != null && listLIZLLL2.contains("av_operation")) {
                    String stackTraceString2 = Log.getStackTraceString(new Exception("onStopAudioCapture"));
                    Intrinsics.checkNotNullExpressionValue(stackTraceString2, "getStackTraceString(...)");
                    InterfaceC1487540ohh interfaceC1487540ohh2 = C1487450ohY.LIZJ;
                    String strValueOf2 = String.valueOf(stackTraceString2);
                    Map mapEmptyMap2 = Collections.emptyMap();
                    Intrinsics.checkNotNullExpressionValue(mapEmptyMap2, "emptyMap(...)");
                    interfaceC1487540ohh2.LIZJ(new C1458600nx1("av_operation", "onStopAudioCapture", 0, strValueOf2, "", "", "", mapEmptyMap2));
                }
            }
            LIZIZ = z2;
        }
        InterfaceC1487540ohh interfaceC1487540ohh3 = C1487450ohY.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioStatusChanged; isAudioActing=");
        sb.append(LIZIZ);
        sb.append(", instanceHashCode=");
        sb.append(i);
        sb.append(", code=");
        sb.append(i2);
        interfaceC1487540ohh3.LIZ(StringBuilderCache.release(sb));
        PrivacyConfig privacyConfig6 = LJ;
        if (privacyConfig6 != null && privacyConfig6.LJII() && (privacyConfig = LJ) != null && (listLIZLLL = privacyConfig.LIZLLL()) != null && listLIZLLL.contains("av_status_change")) {
            C1487450ohY.LIZJ.LIZJ(new C1458600nx1("av_status_change", "onAudioStatusChanged", 0, "", "", "", "", MapsKt__MapsKt.mapOf(new Pair("code", String.valueOf(i2)), new Pair("isAudioActing", String.valueOf(LIZIZ)), new Pair("instanceHashCode", String.valueOf(i)))));
        }
    }

    public static void LJI(int i, int i2) {
        boolean z;
        boolean z2;
        PrivacyConfig privacyConfig;
        List<String> listLIZLLL;
        PrivacyConfig privacyConfig2;
        List<String> listLIZLLL2;
        PrivacyConfig privacyConfig3;
        List<String> listLIZLLL3;
        if (!LJ()) {
            return;
        }
        if (i2 == 1) {
            z = true;
            LJI.clear();
        } else {
            z = false;
        }
        Integer numValueOf = Integer.valueOf(i);
        Boolean boolValueOf = Boolean.valueOf(z);
        ConcurrentHashMap<Integer, Boolean> concurrentHashMap = LJI;
        concurrentHashMap.put(numValueOf, boolValueOf);
        Collection<Boolean> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        loop0: while (true) {
            z2 = false;
            for (Boolean bool : collectionValues) {
                if (z2 || bool.booleanValue()) {
                    z2 = true;
                }
            }
        }
        if (LIZJ != z2) {
            if (z2) {
                if (LJ()) {
                    C1487450ohY.LIZJ.LIZ("onStartVideoCapture");
                    InterfaceC1487570ohk interfaceC1487570ohk = LIZLLL;
                    if (interfaceC1487570ohk != null) {
                        interfaceC1487570ohk.LIZ();
                    }
                    PrivacyConfig privacyConfig4 = LJ;
                    if (privacyConfig4 != null && privacyConfig4.LJII() && (privacyConfig3 = LJ) != null && (listLIZLLL3 = privacyConfig3.LIZLLL()) != null && listLIZLLL3.contains("av_operation")) {
                        String stackTraceString = Log.getStackTraceString(new Exception("onStartVideoCapture"));
                        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                        InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
                        String strValueOf = String.valueOf(stackTraceString);
                        Map mapEmptyMap = Collections.emptyMap();
                        Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap(...)");
                        interfaceC1487540ohh.LIZJ(new C1458600nx1("av_operation", "onStartVideoCapture", 0, strValueOf, "", "", "", mapEmptyMap));
                    }
                }
            } else if (LJ()) {
                C1487450ohY.LIZJ.LIZ("onStopVideoCapture");
                InterfaceC1487570ohk interfaceC1487570ohk2 = LIZLLL;
                if (interfaceC1487570ohk2 != null) {
                    interfaceC1487570ohk2.LJLJLJ();
                }
                PrivacyConfig privacyConfig5 = LJ;
                if (privacyConfig5 != null && privacyConfig5.LJII() && (privacyConfig2 = LJ) != null && (listLIZLLL2 = privacyConfig2.LIZLLL()) != null && listLIZLLL2.contains("av_operation")) {
                    String stackTraceString2 = Log.getStackTraceString(new Exception("onStopVideoCapture"));
                    Intrinsics.checkNotNullExpressionValue(stackTraceString2, "getStackTraceString(...)");
                    InterfaceC1487540ohh interfaceC1487540ohh2 = C1487450ohY.LIZJ;
                    String strValueOf2 = String.valueOf(stackTraceString2);
                    Map mapEmptyMap2 = Collections.emptyMap();
                    Intrinsics.checkNotNullExpressionValue(mapEmptyMap2, "emptyMap(...)");
                    interfaceC1487540ohh2.LIZJ(new C1458600nx1("av_operation", "onStopVideoCapture", 0, strValueOf2, "", "", "", mapEmptyMap2));
                }
            }
            LIZJ = z2;
        }
        InterfaceC1487540ohh interfaceC1487540ohh3 = C1487450ohY.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStatusChanged; isVideoActing=");
        sb.append(LIZJ);
        sb.append(", instanceHashCode=");
        sb.append(i);
        sb.append(", code=");
        sb.append(i2);
        interfaceC1487540ohh3.LIZ(StringBuilderCache.release(sb));
        PrivacyConfig privacyConfig6 = LJ;
        if (privacyConfig6 != null && privacyConfig6.LJII() && (privacyConfig = LJ) != null && (listLIZLLL = privacyConfig.LIZLLL()) != null && listLIZLLL.contains("av_status_change")) {
            C1487450ohY.LIZJ.LIZJ(new C1458600nx1("av_status_change", "onVideoStatusChanged", 0, "", "", "", "", MapsKt__MapsKt.mapOf(new Pair("code", String.valueOf(i2)), new Pair("isVideoActing", String.valueOf(LIZIZ)), new Pair("instanceHashCode", String.valueOf(i)))));
        }
    }
}
