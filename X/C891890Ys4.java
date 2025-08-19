package X;

import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ys4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C891890Ys4 implements InterfaceC892010YsG {
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e A[PHI: r2 r3
      0x005e: PHI (r2v0 java.lang.String) = (r2v5 java.lang.String), (r2v6 java.lang.String) binds: [B:26:0x005c, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r3v1 int) = (r3v6 int), (r3v7 int) binds: [B:26:0x005c, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[PHI: r2 r3
      0x0064: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:28:0x0062, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0064: PHI (r3v5 int) = (r3v1 int), (r3v6 int) binds: [B:28:0x0062, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067 A[PHI: r1 r2 r3
      0x0067: PHI (r1v4 java.lang.String) = (r1v1 java.lang.String), (r1v5 java.lang.String) binds: [B:28:0x0062, B:30:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:28:0x0062, B:30:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r3v4 int) = (r3v1 int), (r3v5 int) binds: [B:28:0x0062, B:30:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b A[PHI: r1 r2 r3
      0x006b: PHI (r1v2 java.lang.String) = (r1v4 java.lang.String), (r1v5 java.lang.String) binds: [B:32:0x0069, B:30:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r2v1 java.lang.String) = (r2v3 java.lang.String), (r2v4 java.lang.String) binds: [B:32:0x0069, B:30:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r3v2 int) = (r3v4 int), (r3v5 int) binds: [B:32:0x0069, B:30:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC892010YsG
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.search.mob.ItemMobParam LIZIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r13) {
        /*
            r12 = this;
            java.lang.String r0 = "extraMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.android.ugc.aweme.discover.mob.SearchPageConfigSettings r0 = com.ss.android.ugc.aweme.discover.mob.SearchPageConfigSettings.INSTANCE
            boolean r0 = r0.getIS_OPEN()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r11 = X.C891940Ys9.LIZLLL(r13)
            org.json.JSONObject r1 = X.C891940Ys9.LIZIZ(r13)
            java.lang.Integer r0 = X.C891940Ys9.LIZJ(r13)
            if (r0 == 0) goto La2
            int r10 = r0.intValue()
        L1f:
            java.lang.String r9 = ""
            if (r11 == 0) goto L9f
            java.lang.String r8 = r11.LIZ
            java.lang.String r7 = r11.LIZIZ
        L27:
            com.ss.android.ugc.aweme.feed.model.LogPbBean r6 = new com.ss.android.ugc.aweme.feed.model.LogPbBean
            r6.<init>()
            if (r1 == 0) goto L39
            java.lang.String r0 = "impr_id"
            java.lang.String r0 = r1.optString(r0)
            if (r0 == 0) goto L39
            r6.setImprId(r0)
        L39:
            java.lang.String r0 = r6.getImprId()
            if (r0 != 0) goto L42
            r6.setImprId(r9)
        L42:
            java.lang.String r5 = r6.getImprId()
            if (r5 != 0) goto L49
            r5 = r9
        L49:
            X.0Ycn r0 = X.C1972707hK.LIZ
            java.lang.String r4 = r0.LJFF(r5)
            if (r11 == 0) goto L9d
            int r3 = r11.getSearchTypeInt()
            java.lang.String r2 = r11.getSearchType()
            if (r2 != 0) goto L5e
        L5b:
            r2 = r9
            if (r11 == 0) goto L64
        L5e:
            java.lang.String r1 = r11.getSearchLabel()
            if (r1 != 0) goto L67
        L64:
            r1 = r9
            if (r11 == 0) goto L6b
        L67:
            java.lang.String r0 = r11.LJ
            if (r0 != 0) goto L6c
        L6b:
            r0 = r9
        L6c:
            X.C1165780gKj.LIZIZ(r0)
            if (r11 == 0) goto L78
            java.lang.String r0 = r11.getResultEnterFrom()
            if (r0 == 0) goto L78
            r9 = r0
        L78:
            X.0YI8 r0 = com.ss.android.ugc.aweme.search.mob.ItemMobParam.LJLIL
            r0.getClass()
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = new com.ss.android.ugc.aweme.search.mob.ItemMobParam
            r0.<init>()
            r0.LJII = r9
            r0.LJIIZILJ(r8)
            r0.LJIILJJIL = r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r0.LJIILL(r4)
            r0.LJIILL = r6
            r0.LJIIZILJ = r10
            r0.LJIJ(r7)
            r0.LIZIZ = r3
            r0.LIZLLL = r2
            r0.LJ = r1
            return r0
        L9d:
            r3 = 0
            goto L5b
        L9f:
            r8 = r9
            r7 = r9
            goto L27
        La2:
            r10 = -1
            goto L1f
        La5:
            X.0YI8 r0 = com.ss.android.ugc.aweme.search.mob.ItemMobParam.LJLIL
            r0.getClass()
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = new com.ss.android.ugc.aweme.search.mob.ItemMobParam
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C891890Ys4.LIZIZ(java.util.Map):com.ss.android.ugc.aweme.search.mob.ItemMobParam");
    }

    @Override // X.InterfaceC892010YsG
    public void LIZ(Map extraMap, JSONObject originJson) {
        Intrinsics.checkNotNullParameter(originJson, "originJson");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (!originJson.has("enter_from")) {
            Object obj = ((LinkedHashMap) extraMap).get("extra_enter_from");
            if ((obj instanceof String) && obj != null) {
                SearchJson.LIZ.getClass();
                SearchJson.LJFF(originJson, "enter_from", obj);
            }
        }
    }
}
