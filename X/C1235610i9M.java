package X;

import O.O;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.logbook.BoolConfigQuery;
import com.bytedance.squirtle.security.logbook.ILogbookService;
import com.bytedance.squirtle.security.route.api.RouteLogType;
import com.bytedance.squirtle.security.route.impl.TrafficNodeManager$updateLogbook$acceptableCheckinUri$1$1;
import io.reactivex.processors.PublishProcessor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0i9M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235610i9M {
    public C1235360i8x LIZ;
    public C1235360i8x LIZIZ;
    public C1235360i8x LIZJ;
    public boolean LJI;
    public final ExecutorService LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final C1235700i9V LIZLLL = new C1235700i9V();
    public final Map<String, List<C1235380i8z>> LJ = new LinkedHashMap();
    public final List<C1235380i8z> LJFF = new ArrayList();
    public final PublishProcessor<C1235760i9b> LJII = new PublishProcessor<>();

    public final void LIZ() {
        this.LIZJ = null;
        this.LIZ = null;
        ((LinkedHashMap) this.LJ).clear();
        this.LJI = false;
        this.LJIIIIZZ.execute(new RunnableC1235630i9O(this, null));
    }

    public final C1235360i8x LIZLLL() {
        C1235360i8x c1235360i8x = this.LIZIZ;
        if (c1235360i8x == null) {
            return null;
        }
        if (System.currentTimeMillis() - RangesKt___RangesKt.coerceAtLeast(c1235360i8x.LJIIZILJ, c1235360i8x.LJIJ) > 5000) {
            this.LIZIZ = null;
            return null;
        }
        return c1235360i8x;
    }

    public final C1235360i8x LJ() {
        C1235360i8x c1235360i8x = this.LIZJ;
        if (c1235360i8x == null) {
            return null;
        }
        if (System.currentTimeMillis() - c1235360i8x.LJ.LIZJ > 5000) {
            this.LJIIIIZZ.execute(new RunnableC1235640i9P(this, c1235360i8x));
            this.LIZJ = null;
            return null;
        }
        return c1235360i8x;
    }

    public C1235610i9M() {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.LJIIIIZZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        C1235250i8m.LIZIZ("TrafficNodeManager", "######## LinkTrace Backup By Storage, Auto Upload...");
        executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.execute(new RunnableC1235630i9O(this, null));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(279));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 75));
    }

    public static List LIZJ(C1235430i94 c1235430i94) {
        ArrayList arrayList = new ArrayList();
        if (c1235430i94 == null) {
            return arrayList;
        }
        do {
            if (c1235430i94 instanceof C1235360i8x) {
                C1235360i8x c1235360i8x = (C1235360i8x) c1235430i94;
                C1235380i8z c1235380i8z = c1235360i8x.LJIJJ;
                if (c1235380i8z != null) {
                    arrayList.addAll(LIZJ(c1235380i8z));
                }
                arrayList.add(C1235400i91.LIZIZ(c1235360i8x));
            } else if (c1235430i94 instanceof C1235380i8z) {
                arrayList.add(C1235400i91.LIZ((C1235380i8z) c1235430i94));
            }
            c1235430i94 = c1235430i94.LIZIZ;
        } while (c1235430i94 != null);
        return arrayList;
    }

    public final void LJII(C1235360i8x c1235360i8x) {
        Iterator it = ((ArrayList) this.LJFF).iterator();
        C1235380i8z c1235380i8z = null;
        while (it.hasNext()) {
            C1235380i8z c1235380i8z2 = (C1235380i8z) it.next();
            c1235380i8z2.LJFF = c1235360i8x.LJFF;
            c1235380i8z2.LJII = c1235360i8x.LJII;
            c1235380i8z2.LIZIZ = c1235380i8z;
            C1235810i9g c1235810i9g = C1235590i9K.LIZ;
            c1235380i8z2.LJIILLIIL = C1235590i9K.LJ(c1235380i8z2, c1235360i8x);
            LIZIZ(c1235380i8z2);
            c1235380i8z = c1235380i8z2;
        }
        c1235360i8x.LJIJJ = (C1235380i8z) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJFF);
        ((ArrayList) this.LJFF).clear();
    }

    public final void LIZIZ(C1235430i94 c1235430i94) {
        String str;
        String strLIZ;
        String encodedPath;
        long j = c1235430i94.LJIIIZ;
        long j2 = c1235430i94.LJIIJ;
        long j3 = j + j2;
        c1235430i94.LIZLLL = j3;
        C1235450i96 c1235450i96 = c1235430i94.LJ;
        long j4 = c1235450i96.LJI;
        long j5 = c1235450i96.LJII;
        C1235460i97 c1235460i97 = c1235430i94.LJI;
        long j6 = c1235460i97.LIZLLL;
        long j7 = c1235460i97.LJ;
        String str2 = c1235430i94.LIZJ;
        C1235470i98 c1235470i98 = c1235430i94.LJII;
        if (c1235470i98 == null || (str = c1235470i98.LIZ) == null) {
            str = "";
        }
        C02G4 c02g4 = c1235430i94.LIZ;
        if (c02g4 == null || (strLIZ = c02g4.LIZ()) == null) {
            strLIZ = "";
        }
        C02G4 c02g42 = c1235430i94.LIZ;
        if (c02g42 == null || (encodedPath = c02g42.LIZJ.getEncodedPath()) == null) {
            encodedPath = "";
        }
        C1235500i9B.LIZ(new C1235490i9A(j, j4, j5, j2, j6, j7, j3, str2, str, strLIZ, encodedPath));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishOnceRoute node = ");
        sb.append(c1235430i94.LIZJ);
        sb.append(", Node Link CostTime= ");
        sb.append(c1235430i94.LIZLLL);
        StringBuilderCache.release(sb);
        if (c1235430i94 instanceof C1235360i8x) {
            C1235750i9a c1235750i9a = c1235430i94.LJFF;
            C1235360i8x c1235360i8x = (C1235360i8x) c1235430i94;
            if (c1235750i9a != null) {
                C1235780i9d.LIZ.put(c1235750i9a.LIZIZ, new C1235730i9Y(c1235750i9a, c1235360i8x));
            }
        }
        C1235360i8x c1235360i8x2 = this.LIZJ;
        if (c1235360i8x2 != null && (!Intrinsics.areEqual(c1235360i8x2, c1235430i94))) {
            this.LJIIIIZZ.execute(new RunnableC1235640i9P(this, c1235360i8x2));
        }
        this.LJIIIIZZ.execute(new RunnableC1235640i9P(this, c1235430i94));
        this.LIZJ = null;
    }

    public final void LJFF(Uri uri, String str, String str2, long j, RouteLogType routeLogType, String str3) {
        boolean z;
        String strC;
        C1235760i9b c1235760i9b;
        String scheme = uri.getScheme();
        if (scheme != null && scheme.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String host = uri.getHost();
            if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, '.', false, 2, (Object) null) && routeLogType != RouteLogType.Hybrid) {
                return;
            }
            String path = uri.getPath();
            if (path != null && (StringsKt__StringsKt.contains$default((CharSequence) path, '=', false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) path, '&', false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) path, '?', false, 2, (Object) null))) {
                return;
            }
            Set set = (Set) this.LJIIJ.getValue();
            if ((set instanceof Collection) && set.isEmpty()) {
                return;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith$default(str2, (String) it.next(), false, 2, null)) {
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    for (Map.Entry entry : SequencesKt___SequencesKt.filter(MapsKt___MapsKt.asSequence(C02G7.LIZIZ(uri)), (TrafficNodeManager$updateLogbook$acceptableCheckinUri$1$1) new Function1<Map.Entry<? extends String, ? extends String>, Boolean>() { // from class: com.bytedance.squirtle.security.route.impl.TrafficNodeManager$updateLogbook$acceptableCheckinUri$1$1
                        /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.util.Map.Entry<? extends java.lang.String, ? extends java.lang.String> r8) {
                            /*
                                r7 = this;
                                java.util.Map$Entry r8 = (java.util.Map.Entry) r8
                                java.lang.Object r6 = r8.getKey()
                                java.lang.String r6 = (java.lang.String) r6
                                kotlin.Lazy r0 = com.bytedance.squirtle.security.network.NormalizeUrlKt.LIZ
                                java.lang.Object r5 = r0.getValue()
                                java.lang.String r5 = (java.lang.String) r5
                                r4 = 0
                                r3 = 0
                            L12:
                                int r0 = r6.length()
                                if (r3 >= r0) goto L41
                                char r2 = r6.charAt(r3)
                                r0 = 97
                                if (r0 > r2) goto L2f
                                r0 = 122(0x7a, float:1.71E-43)
                                if (r0 >= r2) goto L2c
                            L24:
                                r1 = 2
                                r0 = 0
                                boolean r0 = kotlin.text.StringsKt.contains$default(r5, r2, r4, r1, r0)
                                if (r0 == 0) goto L42
                            L2c:
                                int r3 = r3 + 1
                                goto L12
                            L2f:
                                r0 = 65
                                if (r0 > r2) goto L38
                                r0 = 90
                                if (r0 >= r2) goto L2c
                                goto L24
                            L38:
                                r0 = 48
                                if (r0 > r2) goto L24
                                r0 = 57
                                if (r0 >= r2) goto L2c
                                goto L24
                            L41:
                                r4 = 1
                            L42:
                                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.route.impl.TrafficNodeManager$updateLogbook$acceptableCheckinUri$1$1.invoke(java.lang.Object):java.lang.Object");
                        }
                    })) {
                        builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    Uri acceptableCheckinUri = builderClearQuery.build();
                    if (routeLogType == RouteLogType.InternalCheckin && ((ILogbookService) this.LJIIIZ.getValue()).LIZLLL(BoolConfigQuery.UrlRelated)) {
                        Intrinsics.checkExpressionValueIsNotNull(acceptableCheckinUri, "acceptableCheckinUri");
                        c1235760i9b = new C1235760i9b(new C5745025s(acceptableCheckinUri, str2, j, (String) null, (String) null, 56), routeLogType);
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(acceptableCheckinUri, "acceptableCheckinUri");
                        String scheme2 = acceptableCheckinUri.getScheme();
                        if (scheme2 != null) {
                            String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
                            if (StringsKt__StringsJVMKt.startsWith$default(scheme2, "snssdk", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(scheme2, strValueOf, false, 2, null)) {
                                if (scheme2.length() > 6) {
                                    String strSubstring = scheme2.substring(6);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                                    strC = O.C("target_", strSubstring);
                                } else {
                                    strC = "target_empty";
                                }
                            } else {
                                strC = null;
                            }
                        } else {
                            strC = null;
                        }
                        if (routeLogType == RouteLogType.External && ((ILogbookService) this.LJIIIZ.getValue()).LIZLLL(BoolConfigQuery.TessaRouter)) {
                            String scheme3 = acceptableCheckinUri.getScheme();
                            if (scheme3 != null && StringsKt__StringsJVMKt.startsWith$default(scheme3, "http", false, 2, null)) {
                                return;
                            }
                            String string = acceptableCheckinUri.toString();
                            Intrinsics.checkExpressionValueIsNotNull(string, "acceptableCheckinUri.toString()");
                            C5745025s c5745025s = new C5745025s(acceptableCheckinUri, string, j, str, strC, str3);
                            C02G5.LIZ(c5745025s);
                            c1235760i9b = new C1235760i9b(c5745025s, routeLogType);
                        } else if (routeLogType == RouteLogType.Hybrid && ((ILogbookService) this.LJIIIZ.getValue()).LIZLLL(BoolConfigQuery.TessaHybrid)) {
                            C5745025s c5745025s2 = new C5745025s(acceptableCheckinUri, str2, j, (String) null, strC, 40);
                            C02G5.LIZ(c5745025s2);
                            c1235760i9b = new C1235760i9b(c5745025s2, routeLogType);
                        } else {
                            if (routeLogType != RouteLogType.InternalCheckout || !((ILogbookService) this.LJIIIZ.getValue()).LIZLLL(BoolConfigQuery.TessaRouter)) {
                                return;
                            }
                            String scheme4 = acceptableCheckinUri.getScheme();
                            if (scheme4 != null && StringsKt__StringsJVMKt.startsWith$default(scheme4, "http", false, 2, null)) {
                                return;
                            }
                            C5745025s c5745025s3 = new C5745025s(acceptableCheckinUri, str2, j, str, strC, 32);
                            C02G5.LIZ(c5745025s3);
                            c1235760i9b = new C1235760i9b(c5745025s3, routeLogType);
                        }
                    }
                    this.LJII.onNext(c1235760i9b);
                    return;
                }
            }
        }
    }
}
