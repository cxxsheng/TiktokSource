package X;

import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286000B2t {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(X.C2284211EMe r4) {
        /*
            X.0a7M r0 = X.C302960BnP.LIZ()
            r3 = 0
            if (r0 == 0) goto L4c
            int r0 = r0.g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L4d
            int r1 = r2.intValue()
            r0 = -1
            if (r1 != r0) goto L4d
            r2 = 1
            if (r4 == 0) goto L4a
            boolean r0 = r4.LJIJ()
            if (r0 != r2) goto L31
            X.0a7M r0 = X.C302960BnP.LIZ()
            if (r0 == 0) goto L48
            java.lang.String r1 = r0.e
        L27:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L47
            if (r4 == 0) goto L4a
        L31:
            boolean r0 = r4.LJIILLIIL()
            if (r0 != r2) goto L4a
            X.0a7M r0 = X.C302960BnP.LIZ()
            if (r0 == 0) goto L3f
            java.lang.String r3 = r0.e
        L3f:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L4a
        L47:
            return r2
        L48:
            r1 = r3
            goto L27
        L4a:
            r2 = 0
            return r2
        L4c:
            r2 = r3
        L4d:
            if (r4 == 0) goto L57
            int r0 = r4.LJIILIIL()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L57:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C286000B2t.LIZIZ(X.1EMe):boolean");
    }

    public static String LIZ(C2284211EMe c2284211EMe) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(c2284211EMe, "<this>");
        String str7 = null;
        String str8 = "";
        if (c2284211EMe.LJIJ()) {
            LiveInnerMultiTabConfig.Companion companion = LiveInnerMultiTabConfig.LJIIIIZZ;
            C926850a7M c926850a7MLIZ = C302960BnP.LIZ();
            if (c926850a7MLIZ == null || (str4 = c926850a7MLIZ.e) == null) {
                str4 = "";
            }
            C926850a7M c926850a7MLIZ2 = C302960BnP.LIZ();
            if (c926850a7MLIZ2 == null || (str5 = c926850a7MLIZ2.f) == null) {
                str5 = "";
            }
            companion.getClass();
            List<String> listLIZJ = LiveInnerMultiTabConfig.Companion.LIZIZ().LIZJ();
            if (listLIZJ == null) {
                listLIZJ = LiveInnerMultiTabConfig.LJIIJJI;
            }
            if (C274900AjF.LIZIZ(str4, str5, listLIZJ)) {
                StringBuilder sb = StringBuilderCache.get();
                C926850a7M c926850a7MLIZ3 = C302960BnP.LIZ();
                if (c926850a7MLIZ3 != null) {
                    str6 = c926850a7MLIZ3.e;
                } else {
                    str6 = null;
                }
                sb.append(str6);
                sb.append('_');
                C926850a7M c926850a7MLIZ4 = C302960BnP.LIZ();
                if (c926850a7MLIZ4 != null) {
                    str7 = c926850a7MLIZ4.f;
                }
                sb.append(str7);
                return StringBuilderCache.release(sb);
            }
        }
        if (c2284211EMe.LJIILLIIL()) {
            LiveInnerMultiTabConfig.Companion companion2 = LiveInnerMultiTabConfig.LJIIIIZZ;
            C926850a7M c926850a7MLIZ5 = C302960BnP.LIZ();
            if (c926850a7MLIZ5 == null || (str = c926850a7MLIZ5.e) == null) {
                str = "";
            }
            C926850a7M c926850a7MLIZ6 = C302960BnP.LIZ();
            if (c926850a7MLIZ6 != null && (str3 = c926850a7MLIZ6.f) != null) {
                str8 = str3;
            }
            companion2.getClass();
            List<String> listLIZ = LiveInnerMultiTabConfig.Companion.LIZIZ().LIZ();
            if (listLIZ == null) {
                listLIZ = LiveInnerMultiTabConfig.LJIIL;
            }
            if (C274900AjF.LIZIZ(str, str8, listLIZ)) {
                StringBuilder sb2 = StringBuilderCache.get();
                C926850a7M c926850a7MLIZ7 = C302960BnP.LIZ();
                if (c926850a7MLIZ7 != null) {
                    str2 = c926850a7MLIZ7.e;
                } else {
                    str2 = null;
                }
                sb2.append(str2);
                sb2.append('_');
                C926850a7M c926850a7MLIZ8 = C302960BnP.LIZ();
                if (c926850a7MLIZ8 != null) {
                    str7 = c926850a7MLIZ8.f;
                }
                sb2.append(str7);
                return StringBuilderCache.release(sb2);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(c2284211EMe.LJ());
        sb3.append("_multi_tab");
        return StringBuilderCache.release(sb3);
    }
}
