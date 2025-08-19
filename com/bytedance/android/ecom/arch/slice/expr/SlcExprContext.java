package com.bytedance.android.ecom.arch.slice.expr;

import X.C0CQF;
import X.C1895960zKR;
import X.C1896140zKj;
import X.C1GIO;
import X.C1GIR;
import android.util.LruCache;
import com.bytedance.android.ecom.arch.expr.ISlcExprEnv;
import com.bytedance.android.ecom.arch.expr.ISlcExprFunc;
import com.bytedance.android.ecom.arch.expr.parser.SlcExprParser;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.widget.css.SlcCssParser;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public final class SlcExprContext {
    public static final C0CQF Companion = new Object() { // from class: X.0CQF
    };
    public final SlcExprCacheManager cacheManager;
    public final C1896140zKj exprConfig;
    public final C1895960zKR exprEnv;
    public final SlcExprParser exprParser;
    public final HashMap<String, ISlcExprFunc> functions;
    public final ConcurrentHashMap<Object, Object> services;

    public final SlcExprCacheManager getCacheManager() {
        return this.cacheManager;
    }

    public final ISlcExprEnv getExprEnv() {
        return this.exprEnv;
    }

    public final Map<String, ISlcExprFunc> getFunctions$slice_render_release() {
        return this.functions;
    }

    public SlcExprContext() {
        this(new SlcExprCacheManager(1000));
    }

    public final Object getService(Object obj) {
        return this.services.get(obj);
    }

    private final C1GIR doParseExpr(String str) {
        SlcExprParser slcExprParser = this.exprParser;
        C1896140zKj c1896140zKj = this.exprConfig;
        slcExprParser.getClass();
        return SlcExprParser.LIZIZ(str, c1896140zKj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0zKR] */
    public SlcExprContext(SlcExprCacheManager slcExprCacheManager) {
        this.cacheManager = slcExprCacheManager;
        final ConcurrentHashMap<Object, Object> concurrentHashMap = new ConcurrentHashMap<>();
        this.services = concurrentHashMap;
        final HashMap<String, ISlcExprFunc> map = new HashMap<>();
        this.functions = map;
        this.exprEnv = new ISlcExprEnv(map, concurrentHashMap) { // from class: X.0zKR
            public static final /* synthetic */ int LJIIJ = 0;
            public C1895890zKK LIZ;
            public C1895920zKN LIZIZ;
            public C1895930zKO LIZJ;
            public C1895940zKP LIZLLL;
            public C1895950zKQ LJ;
            public C1895980zKT LJFF;
            public C1895970zKS LJI;
            public C1894890zIi LJII;
            public final Map<String, ISlcExprFunc> LJIIIIZZ;
            public final Map<Object, Object> LJIIIZ;

            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprEnv
            public final Object getService() {
                return this.LJIIIZ.get("slc_server_time");
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Type inference failed for: r0v12, types: [X.0zIi, com.bytedance.android.ecom.arch.expr.ISlcExprFunc] */
            /* JADX WARN: Type inference failed for: r0v16, types: [X.0zKS, com.bytedance.android.ecom.arch.expr.ISlcExprFunc] */
            /* JADX WARN: Type inference failed for: r0v20, types: [X.0zKT, com.bytedance.android.ecom.arch.expr.ISlcExprFunc] */
            /* JADX WARN: Type inference failed for: r0v24, types: [X.0zKN, com.bytedance.android.ecom.arch.expr.ISlcExprFunc] */
            /* JADX WARN: Type inference failed for: r0v28, types: [X.0zKK, com.bytedance.android.ecom.arch.expr.ISlcExprFunc] */
            /* JADX WARN: Type inference failed for: r0v32, types: [X.0zKO, com.bytedance.android.ecom.arch.expr.ISlcExprFunc] */
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0zKP, com.bytedance.android.ecom.arch.expr.ISlcExprFunc] */
            /* JADX WARN: Type inference failed for: r0v8, types: [X.0zKQ, com.bytedance.android.ecom.arch.expr.ISlcExprFunc] */
            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprEnv
            public final ISlcExprFunc getFunc(String str) {
                switch (str.hashCode()) {
                    case -1733354757:
                        if (str.equals("hoursWithoutDayUntil")) {
                            C1895940zKP c1895940zKP = this.LIZLLL;
                            if (c1895940zKP != null) {
                                return c1895940zKP;
                            }
                            ?? r0 = new ISlcExprFunc() { // from class: X.0zKP
                                @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
                                public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                                    boolean z;
                                    Object service;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C1778830wHW.LIZ(2, 0L);
                                    }
                                    long jLJIIJ = C0DZ4.LJIIJ(0L, list.get(0));
                                    boolean zLIZ = C0DZ4.LIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1));
                                    int iLJFF = C0DZ4.LJFF(CollectionsKt___CollectionsKt.getOrNull(list, 2), 2);
                                    long j = 1000;
                                    long j2 = jLJIIJ * j;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (iSlcExprEnv != null) {
                                        service = iSlcExprEnv.getService();
                                    } else {
                                        service = null;
                                    }
                                    long jLJIIJ2 = j2 - (jCurrentTimeMillis - (C0DZ4.LJIIJ(0L, service) * j));
                                    if (jLJIIJ2 <= 0) {
                                        return C1778830wHW.LIZ(iLJFF, 0L);
                                    }
                                    double dCeil = (jLJIIJ2 * 1.0d) / 3600000;
                                    if (zLIZ) {
                                        dCeil = Math.ceil(dCeil);
                                    }
                                    return C1778830wHW.LIZ(iLJFF, (long) dCeil);
                                }
                            };
                            this.LIZLLL = r0;
                            return r0;
                        }
                        break;
                    case -851270209:
                        if (str.equals("minutesUntil")) {
                            C1895950zKQ c1895950zKQ = this.LJ;
                            if (c1895950zKQ != null) {
                                return c1895950zKQ;
                            }
                            ?? r02 = new ISlcExprFunc() { // from class: X.0zKQ
                                @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
                                public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                                    boolean z;
                                    Object service;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C1778830wHW.LIZ(2, 0L);
                                    }
                                    long jLJIIJ = C0DZ4.LJIIJ(0L, list.get(0));
                                    boolean zLIZ = C0DZ4.LIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1));
                                    int iLJFF = C0DZ4.LJFF(CollectionsKt___CollectionsKt.getOrNull(list, 2), 2);
                                    long j = 1000;
                                    long j2 = jLJIIJ * j;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (iSlcExprEnv != null) {
                                        service = iSlcExprEnv.getService();
                                    } else {
                                        service = null;
                                    }
                                    long jLJIIJ2 = j2 - (jCurrentTimeMillis - (C0DZ4.LJIIJ(0L, service) * j));
                                    if (jLJIIJ2 <= 0) {
                                        return C1778830wHW.LIZ(iLJFF, 0L);
                                    }
                                    double dCeil = ((jLJIIJ2 * 1.0d) % 3600000) / 60000;
                                    if (zLIZ) {
                                        dCeil = Math.ceil(dCeil);
                                    }
                                    return C1778830wHW.LIZ(iLJFF, (long) dCeil);
                                }
                            };
                            this.LJ = r02;
                            return r02;
                        }
                        break;
                    case -633409492:
                        if (str.equals("lerpColor")) {
                            C1894890zIi c1894890zIi = this.LJII;
                            if (c1894890zIi != null) {
                                return c1894890zIi;
                            }
                            ?? r03 = new ISlcExprFunc() { // from class: X.0zIi
                                @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
                                public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) throws NumberFormatException {
                                    String strLJIILL;
                                    String strLJIILL2;
                                    Float fLJ;
                                    float fFloatValue;
                                    if (list == null || list.size() != 3 || (strLJIILL = C0DZ4.LJIILL(list.get(0))) == null || (strLJIILL2 = C0DZ4.LJIILL(list.get(1))) == null) {
                                        return null;
                                    }
                                    Object objValueOf = list.get(2);
                                    if (objValueOf == null) {
                                        objValueOf = Float.valueOf(0.0f);
                                    }
                                    if (objValueOf instanceof Number) {
                                        fFloatValue = ((Number) objValueOf).floatValue();
                                    } else {
                                        if (!(objValueOf instanceof String) || (fLJ = C0DZ4.LJ(objValueOf)) == null) {
                                            return null;
                                        }
                                        fFloatValue = fLJ.floatValue();
                                    }
                                    Integer numLJI = SlcCssParser.LJI(strLJIILL);
                                    if (numLJI == null) {
                                        return null;
                                    }
                                    int iIntValue = numLJI.intValue();
                                    Integer numLJI2 = SlcCssParser.LJI(strLJIILL2);
                                    if (numLJI2 == null) {
                                        return null;
                                    }
                                    int iIntValue2 = numLJI2.intValue();
                                    if (fFloatValue <= 0.0f) {
                                        return strLJIILL;
                                    }
                                    if (fFloatValue >= 1.0f) {
                                        return strLJIILL2;
                                    }
                                    float f = ((iIntValue >> 24) & 255) / 255.0f;
                                    float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
                                    float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
                                    float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
                                    float f2 = 255;
                                    String hexString = Integer.toHexString(Math.round(((float) Math.pow(fPow3 + (fFloatValue * (((float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d)) - fPow3)), 0.45454545454545453d)) * f2) | (Math.round((f + (((((iIntValue2 >> 24) & 255) / 255.0f) - f) * fFloatValue)) * f2) << 24) | (Math.round(((float) Math.pow(fPow + ((((float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d)) - fPow) * fFloatValue), 0.45454545454545453d)) * f2) << 16) | (Math.round(((float) Math.pow(fPow2 + ((((float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d)) - fPow2) * fFloatValue), 0.45454545454545453d)) * f2) << 8));
                                    int length = 8 - hexString.length();
                                    if (length != 0) {
                                        switch (length) {
                                            case 1:
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append('0');
                                                sb.append(hexString);
                                                hexString = StringBuilderCache.release(sb);
                                                break;
                                            case 2:
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("00");
                                                sb2.append(hexString);
                                                hexString = StringBuilderCache.release(sb2);
                                                break;
                                            case 3:
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("000");
                                                sb3.append(hexString);
                                                hexString = StringBuilderCache.release(sb3);
                                                break;
                                            case 4:
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("0000");
                                                sb4.append(hexString);
                                                hexString = StringBuilderCache.release(sb4);
                                                break;
                                            case 5:
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("00000");
                                                sb5.append(hexString);
                                                hexString = StringBuilderCache.release(sb5);
                                                break;
                                            case 6:
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("000000");
                                                sb6.append(hexString);
                                                hexString = StringBuilderCache.release(sb6);
                                                break;
                                            case 7:
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("0000000");
                                                sb7.append(hexString);
                                                hexString = StringBuilderCache.release(sb7);
                                                break;
                                            default:
                                                StringBuilder sb8 = StringBuilderCache.get();
                                                sb8.append("insertZeroIfNeeded:Invalid count value: ");
                                                sb8.append(length);
                                                throw new IllegalArgumentException(StringBuilderCache.release(sb8));
                                        }
                                    }
                                    return "#" + hexString;
                                }
                            };
                            this.LJII = r03;
                            return r03;
                        }
                        break;
                    case -302968724:
                        if (str.equals("millisecondsUntil")) {
                            C1895970zKS c1895970zKS = this.LJI;
                            if (c1895970zKS != null) {
                                return c1895970zKS;
                            }
                            ?? r04 = new ISlcExprFunc() { // from class: X.0zKS
                                @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
                                public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                                    boolean z;
                                    Object service;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C1778830wHW.LIZ(1, 0L);
                                    }
                                    long jLJIIJ = C0DZ4.LJIIJ(0L, list.get(0));
                                    int iLJFF = C0DZ4.LJFF(CollectionsKt___CollectionsKt.getOrNull(list, 1), 0);
                                    if (iLJFF <= 0 || iLJFF > 3) {
                                        iLJFF = 1;
                                    }
                                    long j = 1000;
                                    long j2 = jLJIIJ * j;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (iSlcExprEnv != null) {
                                        service = iSlcExprEnv.getService();
                                    } else {
                                        service = null;
                                    }
                                    long jLJIIJ2 = j2 - (jCurrentTimeMillis - (C0DZ4.LJIIJ(0L, service) * j));
                                    if (jLJIIJ2 <= 0) {
                                        return C1778830wHW.LIZ(iLJFF, 0L);
                                    }
                                    if (iLJFF != 1) {
                                        if (iLJFF != 2) {
                                            return C1778830wHW.LIZ(iLJFF, jLJIIJ2 % j);
                                        }
                                        return C1778830wHW.LIZ(iLJFF, (jLJIIJ2 % j) / 10);
                                    }
                                    return String.valueOf((jLJIIJ2 % j) / 100);
                                }
                            };
                            this.LJI = r04;
                            return r04;
                        }
                        break;
                    case 183106591:
                        if (str.equals("secondsUntil")) {
                            C1895980zKT c1895980zKT = this.LJFF;
                            if (c1895980zKT != null) {
                                return c1895980zKT;
                            }
                            ?? r05 = new ISlcExprFunc() { // from class: X.0zKT
                                @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
                                public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                                    boolean z;
                                    Object service;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C1778830wHW.LIZ(2, 0L);
                                    }
                                    long jLJIIJ = C0DZ4.LJIIJ(0L, list.get(0));
                                    int iLJFF = C0DZ4.LJFF(CollectionsKt___CollectionsKt.getOrNull(list, 2), 2);
                                    long j = 1000;
                                    long j2 = jLJIIJ * j;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (iSlcExprEnv != null) {
                                        service = iSlcExprEnv.getService();
                                    } else {
                                        service = null;
                                    }
                                    long jLJIIJ2 = j2 - (jCurrentTimeMillis - (C0DZ4.LJIIJ(0L, service) * j));
                                    if (jLJIIJ2 <= 0) {
                                        return C1778830wHW.LIZ(iLJFF, 0L);
                                    }
                                    return C1778830wHW.LIZ(iLJFF, (jLJIIJ2 % 60000) / 1000);
                                }
                            };
                            this.LJFF = r05;
                            return r05;
                        }
                        break;
                    case 285097287:
                        if (str.equals("daysUntil")) {
                            C1895920zKN c1895920zKN = this.LIZIZ;
                            if (c1895920zKN != null) {
                                return c1895920zKN;
                            }
                            ?? r06 = new ISlcExprFunc() { // from class: X.0zKN
                                @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
                                public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                                    boolean z;
                                    Object service;
                                    long jCeil;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C1778830wHW.LIZ(0, 0L);
                                    }
                                    long jLJIIJ = C0DZ4.LJIIJ(0L, list.get(0));
                                    boolean zLIZ = C0DZ4.LIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1));
                                    int iLJFF = C0DZ4.LJFF(CollectionsKt___CollectionsKt.getOrNull(list, 2), 0);
                                    long j = 1000;
                                    long j2 = jLJIIJ * j;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (iSlcExprEnv != null) {
                                        service = iSlcExprEnv.getService();
                                    } else {
                                        service = null;
                                    }
                                    long jLJIIJ2 = j2 - (jCurrentTimeMillis - (C0DZ4.LJIIJ(0L, service) * j));
                                    if (jLJIIJ2 <= 0) {
                                        return C1778830wHW.LIZ(iLJFF, 0L);
                                    }
                                    double d = (jLJIIJ2 * 1.0d) / 86400000;
                                    if (zLIZ) {
                                        jCeil = (long) Math.ceil(d);
                                    } else {
                                        jCeil = (long) d;
                                    }
                                    return C1778830wHW.LIZ(iLJFF, jCeil);
                                }
                            };
                            this.LIZIZ = r06;
                            return r06;
                        }
                        break;
                    case 1126050093:
                        if (str.equals("curTime")) {
                            C1895890zKK c1895890zKK = this.LIZ;
                            if (c1895890zKK != null) {
                                return c1895890zKK;
                            }
                            ?? r07 = new ISlcExprFunc() { // from class: X.0zKK
                                @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
                                public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                                    return Double.valueOf(C1895900zKL.LIZ(iSlcExprEnv));
                                }
                            };
                            this.LIZ = r07;
                            return r07;
                        }
                        break;
                    case 1494276495:
                        if (str.equals("hoursUntil")) {
                            C1895930zKO c1895930zKO = this.LIZJ;
                            if (c1895930zKO != null) {
                                return c1895930zKO;
                            }
                            ?? r08 = new ISlcExprFunc() { // from class: X.0zKO
                                @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
                                public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                                    boolean z;
                                    Object service;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C1778830wHW.LIZ(2, 0L);
                                    }
                                    long jLJIIJ = C0DZ4.LJIIJ(0L, list.get(0));
                                    boolean zLIZ = C0DZ4.LIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1));
                                    int iLJFF = C0DZ4.LJFF(CollectionsKt___CollectionsKt.getOrNull(list, 2), 2);
                                    long j = 1000;
                                    long j2 = jLJIIJ * j;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (iSlcExprEnv != null) {
                                        service = iSlcExprEnv.getService();
                                    } else {
                                        service = null;
                                    }
                                    long jLJIIJ2 = j2 - (jCurrentTimeMillis - (C0DZ4.LJIIJ(0L, service) * j));
                                    if (jLJIIJ2 <= 0) {
                                        return C1778830wHW.LIZ(iLJFF, 0L);
                                    }
                                    double dCeil = ((jLJIIJ2 * 1.0d) % 86400000) / 3600000;
                                    if (zLIZ) {
                                        dCeil = Math.ceil(dCeil);
                                    }
                                    return C1778830wHW.LIZ(iLJFF, (long) dCeil);
                                }
                            };
                            this.LIZJ = r08;
                            return r08;
                        }
                        break;
                }
                return this.LJIIIIZZ.get(str);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LJIIIIZZ = map;
                this.LJIIIZ = concurrentHashMap;
            }
        };
        this.exprParser = new SlcExprParser();
        this.exprConfig = new C1896140zKj(map);
    }

    public final void registerFunction(String str, ISlcExprFunc iSlcExprFunc) {
        this.functions.put(str, iSlcExprFunc);
    }

    public final void registerService(Object obj, Object obj2) {
        this.services.put(obj, obj2);
    }

    public final Object evaluate(final String str, Map<String, ? extends Object> map, Function1<? super SlcExprErrorInfo, Unit> function1) {
        try {
            LruCache<String, C1GIR> lruCache = this.cacheManager.getCacheManager$slice_render_release().LIZ;
            if (str != null) {
                C1GIR c1girLIZIZ = lruCache.get(str.trim());
                if (c1girLIZIZ == null) {
                    SlcExprParser slcExprParser = this.exprParser;
                    C1896140zKj c1896140zKj = this.exprConfig;
                    slcExprParser.getClass();
                    c1girLIZIZ = SlcExprParser.LIZIZ(str, c1896140zKj);
                    this.cacheManager.getCacheManager$slice_render_release().LIZ.put(str.trim(), c1girLIZIZ);
                }
                return C1GIO.LIZ(c1girLIZIZ, map, this.exprEnv);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.expr.SlcExprContext", "evaluate", "java/lang/Throwable", ProfileManager.VERSION);
            if (function1 != null) {
                function1.invoke(new SlcExprErrorInfo(str, th, 4));
            }
            SlcLogUtil.INSTANCE.e(new Function1<SlcLogBuilder, Unit>() { // from class: com.bytedance.android.ecom.arch.slice.expr.SlcExprContext.evaluate.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SlcLogBuilder slcLogBuilder) {
                    SlcLogBuilder slcLogBuilder2 = slcLogBuilder;
                    slcLogBuilder2.setTag("SlcExprContext");
                    slcLogBuilder2.setMsg(str);
                    slcLogBuilder2.LIZJ = th;
                    return Unit.INSTANCE;
                }
            });
            return null;
        }
    }

    public final boolean preExecute(String str, SlcExprCacheManager slcExprCacheManager, Function1<? super SlcExprErrorInfo, Unit> function1) {
        if (slcExprCacheManager == null) {
            try {
                slcExprCacheManager = this.cacheManager;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.expr.SlcExprContext", "preExecute", "java/lang/Throwable", ProfileManager.VERSION);
                if (function1 != null) {
                    function1.invoke(new SlcExprErrorInfo(str, th, 4));
                    return false;
                }
                return false;
            }
        }
        LruCache<String, C1GIR> lruCache = slcExprCacheManager.getCacheManager$slice_render_release().LIZ;
        if (str != null) {
            if (lruCache.get(str.trim()) == null) {
                SlcExprParser slcExprParser = this.exprParser;
                C1896140zKj c1896140zKj = this.exprConfig;
                slcExprParser.getClass();
                slcExprCacheManager.getCacheManager$slice_render_release().LIZ.put(str.trim(), SlcExprParser.LIZIZ(str, c1896140zKj));
                return true;
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
