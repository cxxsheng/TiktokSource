package X;

import android.util.SparseIntArray;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19459310xw {
    public static final SparseIntArray LIZ = new SparseIntArray();

    @JvmStatic
    public static final JSONObject LIZ(String enterFrom) throws JSONException {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        return jSONObject;
    }

    @JvmStatic
    public static final void LIZIZ(String subScene, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(subScene, "subScene");
        C1289380jY5.LJI("fans", subScene, jSONObject);
    }

    @JvmStatic
    public static final void LIZJ(String subScene, boolean z) {
        SparseIntArray sparseIntArray;
        int iIndexOfKey;
        Intrinsics.checkNotNullParameter(subScene, "subScene");
        int iLJ = LJ(subScene, z);
        if (-1 != iLJ && (iIndexOfKey = (sparseIntArray = LIZ).indexOfKey(iLJ)) >= 0) {
            sparseIntArray.removeAt(iIndexOfKey);
        }
    }

    @JvmStatic
    public static final int LJ(String str, boolean z) {
        int i;
        if (Intrinsics.areEqual(str, "fans_list")) {
            i = 0;
        } else {
            if (!Intrinsics.areEqual(str, "fans_follow")) {
                return -1;
            }
            i = 1;
        }
        if (!z) {
            return i | 16;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(int r4, java.lang.String r5, boolean r6) {
        /*
            java.lang.String r0 = "subScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r3 = LJ(r5, r6)
            r0 = -1
            if (r0 == r3) goto L1e
            android.util.SparseIntArray r2 = X.C19459310xw.LIZ
            int r0 = r2.indexOfKey(r3)
            if (r0 >= 0) goto L1e
            r1 = 1
            r2.put(r3, r1)
        L18:
            java.lang.String r0 = "fans"
            X.C1289380jY5.LJIIJJI(r1, r4, r0, r5)
            return
        L1e:
            r1 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19459310xw.LIZLLL(int, java.lang.String, boolean):void");
    }
}
