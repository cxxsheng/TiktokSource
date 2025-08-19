package X;

import android.content.Context;
import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0cX5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019680cX5 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        C1019670cX4.LIZIZ = new AbstractC1019690cX6() { // from class: X.0cX2
            public final Map<String, C965420b7Z> LIZ = new LinkedHashMap();

            {
                LIZLLL("webcast_lynxview", "webcast_tmp_lynxview", "lynxview", "lynxview_popup", MapsKt__MapsKt.mapOf(TuplesKt.to("mix_container_type", "anniex"), TuplesKt.to("bid", "liveSaaS")));
                LIZLLL("webcast_redirect", "webcast_tmp_redirect", "annie_redirect", null, null);
            }

            @Override // X.AbstractC1019690cX6
            public final String LIZIZ(Uri uri) {
                C965420b7Z c965420b7ZLJ;
                if (uri == null || (c965420b7ZLJ = LJ(uri)) == null) {
                    return null;
                }
                return LJFF(uri, c965420b7ZLJ, true);
            }

            public final C965420b7Z LJ(Uri uri) {
                int iLIZ;
                AbstractC1019660cX3 abstractC1019660cX3 = C1019670cX4.LIZ;
                if (abstractC1019660cX3 == null || (iLIZ = abstractC1019660cX3.LIZ()) == 0) {
                    return null;
                }
                C965420b7Z c965420b7Z = (C965420b7Z) ((LinkedHashMap) this.LIZ).get(uri.getHost());
                if (c965420b7Z == null) {
                    return null;
                }
                if (iLIZ == 1) {
                    return c965420b7Z;
                }
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                List<String> listLIZIZ = abstractC1019660cX3.LIZIZ();
                if (listLIZIZ != null) {
                    Iterator<T> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it.next(), false, 2, (Object) null)) {
                            return c965420b7Z;
                        }
                    }
                }
                C1500610p2m.LIZ(new C1019700cX7(uri.getScheme(), uri.getHost(), uri.toString(), null));
                return null;
            }

            @Override // X.AbstractC1019690cX6
            public final boolean LIZ(Context context, Uri uri) {
                C965420b7Z c965420b7ZLJ;
                String strLJFF;
                Boolean bool;
                if (context == null || uri == null || (c965420b7ZLJ = LJ(uri)) == null || (strLJFF = LJFF(uri, c965420b7ZLJ, false)) == null) {
                    return false;
                }
                AbstractC1019660cX3 abstractC1019660cX3 = C1019670cX4.LIZ;
                if (abstractC1019660cX3 != null) {
                    abstractC1019660cX3.LIZJ(context, strLJFF);
                    bool = Boolean.TRUE;
                } else {
                    bool = null;
                }
                return Intrinsics.areEqual(bool, Boolean.TRUE);
            }

            @Override // X.AbstractC1019690cX6
            public final boolean LIZJ(Context context, Uri uri) {
                C965420b7Z c965420b7ZLJ;
                String strLJFF;
                Boolean bool;
                if (context == null || uri == null || (c965420b7ZLJ = LJ(uri)) == null || (strLJFF = LJFF(uri, c965420b7ZLJ, false)) == null) {
                    return false;
                }
                AbstractC1019660cX3 abstractC1019660cX3 = C1019670cX4.LIZ;
                if (abstractC1019660cX3 != null) {
                    abstractC1019660cX3.LIZJ(context, strLJFF);
                    bool = Boolean.TRUE;
                } else {
                    bool = null;
                }
                return Intrinsics.areEqual(bool, Boolean.TRUE);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.lang.String LJFF(android.net.Uri r11, X.C965420b7Z r12, boolean r13) {
                /*
                    r0 = r11
                    java.lang.String r8 = r0.getHost()
                    r7 = 0
                    if (r8 != 0) goto L9
                    return r7
                L9:
                    java.lang.String r6 = "toString(...)"
                    r5 = r12
                    if (r13 == 0) goto L94
                    java.lang.String r9 = r5.LIZIZ
                    if (r9 != 0) goto L14
                    java.lang.String r9 = r5.LIZJ
                L14:
                    java.lang.String r7 = r0.toString()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
                    r12 = 0
                    r10 = 0
                    r11 = 4
                    java.lang.String r7 = kotlin.text.StringsKt.replaceFirst$default(r7, r8, r9, r10, r11, r12)
                    if (r13 != 0) goto Lb1
                    java.util.Map<java.lang.String, java.lang.String> r1 = r5.LJ
                    if (r1 == 0) goto Lb1
                    java.util.Set r1 = r1.entrySet()
                    java.util.Iterator r6 = r1.iterator()
                L30:
                    boolean r1 = r6.hasNext()
                    if (r1 == 0) goto Lb1
                    java.lang.Object r1 = r6.next()
                    java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                    java.lang.Object r5 = r1.getKey()
                    java.lang.String r5 = (java.lang.String) r5
                    java.lang.Object r4 = r1.getValue()
                    java.lang.String r4 = (java.lang.String) r4
                    java.lang.String r2 = r0.getQueryParameter(r5)
                    r3 = 61
                    if (r2 != 0) goto L6a
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    r2.append(r7)
                    r1 = 38
                    r2.append(r1)
                    r2.append(r5)
                    r2.append(r3)
                    r2.append(r4)
                    java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    goto L30
                L6a:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r5)
                    r1.append(r3)
                    r1.append(r2)
                    java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r5)
                    r1.append(r3)
                    r1.append(r4)
                    java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r10 = 0
                    r11 = 4
                    r12 = r12
                    java.lang.String r7 = kotlin.text.StringsKt.replaceFirst$default(r7, r8, r9, r10, r11, r12)
                    goto L30
                L94:
                    java.lang.String r1 = r5.LIZLLL
                    if (r1 == 0) goto Lad
                    java.lang.String r4 = r0.toString()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)
                    r3 = 2
                    java.lang.String r2 = "type=popup"
                    r1 = 0
                    boolean r1 = kotlin.text.StringsKt.contains$default(r4, r2, r1, r3, r7)
                    if (r1 == 0) goto Lad
                    java.lang.String r9 = r5.LIZLLL
                    goto L14
                Lad:
                    java.lang.String r9 = r5.LIZJ
                    goto L14
                Lb1:
                    X.0cX7 r3 = new X.0cX7
                    java.lang.String r2 = r0.getScheme()
                    java.lang.String r1 = r0.getHost()
                    java.lang.String r0 = r0.toString()
                    r3.<init>(r2, r1, r0, r7)
                    X.C1500610p2m.LIZ(r3)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1019650cX2.LJFF(android.net.Uri, X.0b7Z, boolean):java.lang.String");
            }

            public final void LIZLLL(String str, String str2, String str3, String str4, Map<String, String> map) {
                this.LIZ.put(str, new C965420b7Z(str, str2, str3, str4, map));
                this.LIZ.put(str2, new C965420b7Z(str2, str2, str3, str4, map));
            }
        };
    }
}
