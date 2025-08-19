package X;

import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Rbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703560Rbz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(JSONArray jSONArray) {
        if (jSONArray.length() < 1) {
            return false;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (TextUtils.isEmpty(jSONArray.optString(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZLLL(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() < 1) {
            return false;
        }
        int length = jSONArrayOptJSONArray2.length();
        for (int i = 0; i < length; i++) {
            if (TextUtils.isEmpty(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i).optString("index")) || (jSONArrayOptJSONArray = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i).optJSONArray(MiPushMessage.KEY_CONTENT)) == null || !LIZJ(jSONArrayOptJSONArray)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJ(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() < 1) {
            return false;
        }
        int length = jSONArrayOptJSONArray2.length();
        for (int i = 0; i < length; i++) {
            if (TextUtils.isEmpty(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i).optString("index")) || (jSONArrayOptJSONArray = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i).optJSONArray(MiPushMessage.KEY_CONTENT)) == null || jSONArrayOptJSONArray.length() < 1) {
                return false;
            }
            int length2 = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                if (TextUtils.isEmpty(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2).optString("text")) || TextUtils.isEmpty(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2).optString("tag_type"))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (LIZJ(r0) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r0 == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
    
        if (LIZJ(r9) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ea, code lost:
    
        if (LIZJ(r0) != false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r8, org.json.JSONObject r9) {
        /*
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r9 == 0) goto Lf1
            java.lang.String r0 = "type"
            java.lang.Object r2 = r9.opt(r0)
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto Lee
            java.lang.Integer r2 = (java.lang.Integer) r2
        L13:
            r4 = 0
            java.lang.String r5 = "data"
            r3 = 1
            if (r2 == 0) goto L73
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L4f
            org.json.JSONObject r1 = r9.optJSONObject(r5)
            if (r1 == 0) goto L34
            java.lang.String r0 = "options"
            org.json.JSONArray r0 = r1.optJSONArray(r0)
            if (r0 == 0) goto L34
            boolean r0 = LIZJ(r0)
            if (r0 != 0) goto Lf1
        L34:
            r0 = 10401(0x28a1, float:1.4575E-41)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sticker text format is invalid: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            return r0
        L4f:
            int r1 = r2.intValue()
            r0 = 13
            if (r1 == r0) goto L6e
            int r1 = r2.intValue()
            r0 = 28
            if (r1 == r0) goto L6e
            int r1 = r2.intValue()
            r0 = 21
            if (r1 != r0) goto L73
            boolean r0 = LJ(r9)
        L6b:
            if (r0 != 0) goto Lf1
            goto L34
        L6e:
            boolean r0 = LIZLLL(r9)
            goto L6b
        L73:
            boolean r0 = r8.isImageEditMode()
            if (r0 == 0) goto Le0
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r8.getImageAlbumData()
            if (r0 == 0) goto Le0
            org.json.JSONArray r9 = r9.optJSONArray(r5)
            if (r9 == 0) goto L34
            int r0 = r9.length()
            if (r0 < r3) goto L34
            java.lang.Object r0 = r9.opt(r4)
            boolean r0 = r0 instanceof java.lang.String
            if (r0 == 0) goto L9a
            boolean r0 = LIZJ(r9)
            if (r0 != 0) goto Lf1
            goto L34
        L9a:
            int r8 = r9.length()
            r7 = 0
        L9f:
            if (r7 >= r8) goto Lf1
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r9, r7)
            java.lang.String r0 = "index"
            java.lang.String r0 = r1.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L34
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r9, r7)
            java.lang.String r0 = "content"
            org.json.JSONArray r6 = r1.optJSONArray(r0)
            if (r6 == 0) goto L34
            int r0 = r6.length()
            if (r0 < r3) goto L34
            int r5 = r6.length()
            r4 = 0
        Lc8:
            if (r4 >= r5) goto Ldd
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r6, r4)
            java.lang.String r0 = "text"
            java.lang.String r0 = r1.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L34
            int r4 = r4 + 1
            goto Lc8
        Ldd:
            int r7 = r7 + 1
            goto L9f
        Le0:
            org.json.JSONArray r0 = r9.optJSONArray(r5)
            if (r0 == 0) goto L34
            boolean r0 = LIZJ(r0)
            if (r0 != 0) goto Lf1
            goto L34
        Lee:
            r2 = 0
            goto L13
        Lf1:
            r0 = 11000(0x2af8, float:1.5414E-41)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = ""
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703560Rbz.LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, org.json.JSONObject):kotlin.Pair");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (LIZJ(r0) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r0 == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
    
        if (LIZJ(r9) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e4, code lost:
    
        if (LIZJ(r0) != false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r8, org.json.JSONObject r9) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r9 == 0) goto Leb
            java.lang.String r0 = "type"
            java.lang.Object r2 = r9.opt(r0)
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto Le8
            java.lang.Integer r2 = (java.lang.Integer) r2
        L13:
            r4 = 0
            java.lang.String r5 = "data"
            r3 = 1
            if (r2 == 0) goto L73
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L4f
            org.json.JSONObject r1 = r9.optJSONObject(r5)
            if (r1 == 0) goto L34
            java.lang.String r0 = "options"
            org.json.JSONArray r0 = r1.optJSONArray(r0)
            if (r0 == 0) goto L34
            boolean r0 = LIZJ(r0)
            if (r0 != 0) goto Leb
        L34:
            r0 = 10401(0x28a1, float:1.4575E-41)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sticker text format is invalid: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            return r0
        L4f:
            int r1 = r2.intValue()
            r0 = 13
            if (r1 == r0) goto L6e
            int r1 = r2.intValue()
            r0 = 28
            if (r1 == r0) goto L6e
            int r1 = r2.intValue()
            r0 = 21
            if (r1 != r0) goto L73
            boolean r0 = LJ(r9)
        L6b:
            if (r0 != 0) goto Leb
            goto L34
        L6e:
            boolean r0 = LIZLLL(r9)
            goto L6b
        L73:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLLLZ(r8)
            if (r0 == 0) goto Lda
            org.json.JSONArray r9 = r9.optJSONArray(r5)
            if (r9 == 0) goto L34
            int r0 = r9.length()
            if (r0 < r3) goto L34
            java.lang.Object r0 = r9.opt(r4)
            boolean r0 = r0 instanceof java.lang.String
            if (r0 == 0) goto L94
            boolean r0 = LIZJ(r9)
            if (r0 != 0) goto Leb
            goto L34
        L94:
            int r8 = r9.length()
            r7 = 0
        L99:
            if (r7 >= r8) goto Leb
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r9, r7)
            java.lang.String r0 = "index"
            java.lang.String r0 = r1.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L34
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r9, r7)
            java.lang.String r0 = "content"
            org.json.JSONArray r6 = r1.optJSONArray(r0)
            if (r6 == 0) goto L34
            int r0 = r6.length()
            if (r0 < r3) goto L34
            int r5 = r6.length()
            r4 = 0
        Lc2:
            if (r4 >= r5) goto Ld7
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r6, r4)
            java.lang.String r0 = "text"
            java.lang.String r0 = r1.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L34
            int r4 = r4 + 1
            goto Lc2
        Ld7:
            int r7 = r7 + 1
            goto L99
        Lda:
            org.json.JSONArray r0 = r9.optJSONArray(r5)
            if (r0 == 0) goto L34
            boolean r0 = LIZJ(r0)
            if (r0 != 0) goto Leb
            goto L34
        Le8:
            r2 = 0
            goto L13
        Leb:
            r0 = 11000(0x2af8, float:1.5414E-41)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = ""
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703560Rbz.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, org.json.JSONObject):kotlin.Pair");
    }
}
