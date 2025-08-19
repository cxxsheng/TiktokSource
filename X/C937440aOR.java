package X;

import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import org.json.JSONObject;

/* renamed from: X.0aOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937440aOR extends BaseStatelessMethod<JSONObject, Object> {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001b  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(org.json.JSONObject r10, com.bytedance.ies.web.jsbridge2.CallContext r11) throws org.json.JSONException {
        /*
            r9 = this;
            org.json.JSONObject r10 = (org.json.JSONObject) r10
            java.lang.String r0 = "type"
            java.lang.String r1 = r10.optString(r0)
            java.lang.String r0 = "args"
            org.json.JSONObject r5 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r10, r0)
            r1.getClass()
            int r0 = r1.hashCode()
            r7 = 3
            r4 = 2
            r3 = 1
            switch(r0) {
                case -1853762817: goto L99;
                case -858688242: goto L8f;
                case 1708461408: goto L85;
                case 1821543916: goto L7b;
                default: goto L1b;
            }
        L1b:
            r8 = -1
        L1c:
            java.lang.String r2 = "duration"
            java.lang.String r1 = "status"
            java.lang.String r6 = "ext_json"
            java.lang.String r0 = "service"
            if (r8 == 0) goto L67
            if (r8 == r3) goto L57
            if (r8 == r4) goto L3d
            if (r8 != r7) goto L3b
            java.lang.String r2 = r5.optString(r0)
            int r1 = r5.optInt(r1)
            org.json.JSONObject r0 = r5.optJSONObject(r6)
            X.C936910aNa.LJIIIIZZ(r2, r1, r0)
        L3b:
            r0 = 0
            return r0
        L3d:
            java.lang.String r3 = r5.optString(r0)
            java.lang.String r0 = "category"
            org.json.JSONObject r2 = r5.optJSONObject(r0)
            java.lang.String r0 = "metric"
            org.json.JSONObject r1 = r5.optJSONObject(r0)
            java.lang.String r0 = "extra"
            org.json.JSONObject r0 = r5.optJSONObject(r0)
            X.C936910aNa.LJI(r3, r2, r1, r0)
            goto L3b
        L57:
            java.lang.String r3 = r5.optString(r0)
            long r1 = r5.optLong(r2)
            org.json.JSONObject r0 = r5.optJSONObject(r6)
            X.C936910aNa.LJFF(r1, r3, r0)
            goto L3b
        L67:
            java.lang.String r4 = r5.optString(r0)
            int r3 = r5.optInt(r1)
            long r1 = r5.optLong(r2)
            org.json.JSONObject r0 = r5.optJSONObject(r6)
            X.C936910aNa.LJIIJ(r4, r3, r1, r0)
            goto L3b
        L7b:
            java.lang.String r0 = "monitorStatus"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            r8 = 3
            goto L1c
        L85:
            java.lang.String r0 = "monitorEvent"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            r8 = 2
            goto L1c
        L8f:
            java.lang.String r0 = "monitorDuration"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            r8 = 1
            goto L1c
        L99:
            java.lang.String r0 = "monitorStatusAndDuration"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            r8 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C937440aOR.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):java.lang.Object");
    }
}
