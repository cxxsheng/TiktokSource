package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.network.NormalizePolicy;
import com.bytedance.squirtle.security.network.SecureUriExtensionKt;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.026V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C026V {
    public static NormalizePolicy LIZ;
    public static NormalizePolicy LIZIZ;

    public static String LIZIZ(String str) {
        Object objCreateFailure;
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
            objCreateFailure = new C02G4(uri);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.NormalizeUrlCenter", "getNormalizedHybridUrl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C02G4 c02g4 = (C02G4) objCreateFailure;
        if (c02g4 != null) {
            return StringsKt__StringsKt.trimEnd(LIZLLL(c02g4, LIZIZ), '/');
        }
        return str;
    }

    public static String LIZJ(String str) {
        Object objCreateFailure;
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
            objCreateFailure = new C02G4(uri);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.NormalizeUrlCenter", "getNormalizedRouterUrl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C02G4 c02g4 = (C02G4) objCreateFailure;
        if (c02g4 != null) {
            return StringsKt__StringsKt.trimEnd(LIZLLL(c02g4, LIZ), '/');
        }
        return str;
    }

    public static String LIZ(C02G4 c02g4) {
        String strLIZJ;
        String str = "";
        if (Intrinsics.areEqual(c02g4.LJ(), "gecko")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gecko://");
            String strLIZJ2 = c02g4.LIZJ();
            if (strLIZJ2 != null) {
                str = strLIZJ2;
            }
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        Object obj = null;
        if ((!Intrinsics.areEqual(c02g4.LJ(), "file") && !Intrinsics.areEqual(c02g4.LJ(), MiPushMessage.KEY_CONTENT)) || (strLIZJ = c02g4.LIZJ()) == null) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new String[]{"/"}, false, 0, 6, (Object) null);
        Iterator it = CollectionsKt___CollectionsKt.withIndex(listSplit$default).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            IndexedValue indexedValue = (IndexedValue) next;
            indexedValue.getIndex();
            if (StringsKt__StringsKt.split$default((CharSequence) indexedValue.getValue(), new String[]{"."}, false, 0, 6, (Object) null).size() > 2) {
                obj = next;
                break;
            }
        }
        IndexedValue indexedValue2 = (IndexedValue) obj;
        if (indexedValue2 != null) {
            if (CollectionsKt___CollectionsKt.toSet(StringsKt__StringsKt.split$default((CharSequence) indexedValue2.getValue(), new String[]{"."}, false, 0, 6, (Object) null)).contains("aweme")) {
                if (listSplit$default.size() >= indexedValue2.getIndex() + 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c02g4.LJ());
                    sb2.append("://aweme/");
                    sb2.append(CollectionsKt___CollectionsKt.joinToString$default(listSplit$default.subList(indexedValue2.getIndex() + 1, listSplit$default.size()), "/", null, null, 0, null, null, 62, null));
                    return StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c02g4.LJ());
                sb3.append("://aweme");
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(c02g4.LJ());
            sb4.append("://");
            String strLIZIZ = c02g4.LIZIZ();
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            sb4.append(str);
            return StringBuilderCache.release(sb4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(c02g4.LJ());
        sb5.append("://normalized");
        return StringBuilderCache.release(sb5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZLLL(C02G4 c02g4, NormalizePolicy normalizePolicy) {
        Pair pair;
        Map<String, C026Z> mapLIZIZ;
        C026Z c026z;
        String strLIZ;
        String strLIZLLL;
        if (normalizePolicy != null) {
            String strLJ = c02g4.LJ();
            if (strLJ != null && strLJ.length() != 0) {
                String strLIZIZ = c02g4.LIZIZ();
                String str = "";
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                C026X c026x = (C026X) normalizePolicy.LIZ.getValue();
                c026x.getClass();
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ, new char[]{'/'}, false, 0, 6, (Object) null);
                C026W c026w = new C026W();
                C026X.LIZJ(listSplit$default, 0, c026x.LIZ, c026w);
                C026Y<T> c026y = c026w.LIZ;
                if (c026y != 0 && (pair = TuplesKt.to(c026y.LIZIZ, c026y.LIZJ)) != null && pair.getSecond() != null) {
                    Object second = pair.getSecond();
                    if (second == null) {
                        Intrinsics.throwNpe();
                    }
                    for (Object obj : (List) second) {
                        String strLIZIZ2 = SecureUriExtensionKt.LIZIZ(c02g4);
                        String str2 = (String) pair.getFirst();
                        NormalizePolicy normalizePolicy2 = LIZ;
                        if (normalizePolicy2 != null && (mapLIZIZ = normalizePolicy2.LIZIZ()) != null && (c026z = mapLIZIZ.get(obj)) != null) {
                            if (!Intrinsics.areEqual(c026z.LIZJ(), "key")) {
                                if (Intrinsics.areEqual(c026z.LIZJ(), "cel") && (strLIZ = c026z.LIZ()) != null && strLIZ.length() != 0) {
                                    Pair[] pairArr = new Pair[3];
                                    String strLIZ2 = c02g4.LIZ();
                                    if (strLIZ2 == null) {
                                        strLIZ2 = "";
                                    }
                                    pairArr[0] = TuplesKt.to("host", strLIZ2);
                                    String strLIZJ = c02g4.LIZJ();
                                    if (strLIZJ == null) {
                                        strLIZJ = "";
                                    }
                                    pairArr[1] = TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZJ);
                                    pairArr[2] = TuplesKt.to("url", strLIZIZ2);
                                    Map<String, ?> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                                    SecRulerAdapter secRulerAdapter = SecRulerAdapter.LIZJ;
                                    String strLIZ3 = c026z.LIZ();
                                    if (strLIZ3 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    if (secRulerAdapter.LIZ(strLIZ3, mapMapOf)) {
                                        String strLJ2 = c026z.LJ();
                                        if (strLJ2 != null && strLJ2.length() != 0) {
                                            Object objLIZJ = secRulerAdapter.LIZJ(c026z.LJ(), mapMapOf);
                                            if (!(objLIZJ instanceof String)) {
                                                objLIZJ = null;
                                            }
                                            String str3 = (String) objLIZJ;
                                            if (str3 != null && str3.length() > 0) {
                                                str2 = str3;
                                                str = str2;
                                                break;
                                            }
                                            strLIZLLL = c026z.LIZLLL();
                                            if (strLIZLLL != null) {
                                                str2 = strLIZLLL;
                                                str = str2;
                                                break;
                                            }
                                        } else {
                                            strLIZLLL = c026z.LIZLLL();
                                            if (strLIZLLL != null) {
                                                str2 = strLIZLLL;
                                                str = str2;
                                                break;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            if (str2 != null) {
                                str = str2;
                                break;
                            }
                        }
                    }
                    if (str.length() > 0) {
                        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(SecureUriExtensionKt.LIZ(c02g4));
                            sb.append("://");
                            sb.append(str);
                            return StringBuilderCache.release(sb);
                        }
                        return str;
                    }
                }
            } else {
                String strLIZ4 = LIZ(c02g4);
                if (strLIZ4 == null) {
                    return SecureUriExtensionKt.LIZIZ(c02g4);
                }
                return strLIZ4;
            }
        }
        String strLIZ5 = LIZ(c02g4);
        if (strLIZ5 == null) {
            return SecureUriExtensionKt.LIZIZ(c02g4);
        }
        return strLIZ5;
    }
}
