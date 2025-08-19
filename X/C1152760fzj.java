package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152760fzj implements InterfaceC1145480fnz {
    public volatile boolean LIZ;
    public final /* synthetic */ C1151750fy6 LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ JSONObject LJI;
    public final /* synthetic */ C1151110fx4 LJII;
    public final /* synthetic */ boolean LJIIIIZZ;
    public final /* synthetic */ String LJIIIZ;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1145480fnz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess() throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r6 = "LuckyCatAdXBridge"
            java.lang.String r0 = "IExcitingVideoAdCallback onSuccess"
            X.C1160410gC4.LIZJ(r6, r0)
            boolean r0 = r8.LIZ
            if (r0 == 0) goto L11
            java.lang.String r0 = "IExcitingVideoAdCallback isAward = true"
            X.C1160410gC4.LIZJ(r6, r0)
            return
        L11:
            boolean r0 = r8.LIZJ
            if (r0 == 0) goto L4e
            java.lang.String r0 = r8.LIZLLL
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4e
            java.lang.Class<com.bytedance.ug.sdk.luckydog.service.ILuckyDogService> r0 = com.bytedance.ug.sdk.luckydog.service.ILuckyDogService.class
            com.bytedance.ug.sdk.service.IUgService r2 = com.bytedance.ug.sdk.service.UgServiceMgr.get(r0)
            com.bytedance.ug.sdk.luckydog.service.ILuckyDogService r2 = (com.bytedance.ug.sdk.luckydog.service.ILuckyDogService) r2
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r1 = "group"
            java.lang.String r0 = r8.LJ
            r6.put(r1, r0)
            java.lang.String r1 = "task_id"
            java.lang.String r0 = r8.LJFF
            r6.put(r1, r0)
            if (r2 == 0) goto L4d
            java.lang.String r3 = r8.LIZLLL
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = java.lang.String.valueOf(r0)
            r5 = 0
            X.0fzi r7 = new X.0fzi
            r7.<init>()
            r2.LJJJLL(r3, r4, r5, r6, r7)
        L4d:
            return
        L4e:
            boolean r0 = r8.LJIIIIZZ
            if (r0 != 0) goto Lbd
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            java.lang.String r2 = "LuckyCatConfigManager.getInstance()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2)
            int r1 = r0.getAppId()
            r0 = 3040(0xbe0, float:4.26E-42)
            if (r1 == r0) goto L77
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2)
            int r1 = r0.getAppId()
            r0 = 8661(0x21d5, float:1.2137E-41)
            if (r1 != r0) goto La1
        L77:
            java.lang.String r1 = "extraInfo"
            r0 = 0
            r3.put(r1, r0)     // Catch: org.json.JSONException -> L7e
            goto La1
        L7e:
            r5 = move-exception
            java.lang.String r4 = "c.b.ug.sd.lu.con.js.xb.LuckyCatAdXBridge$handle$1"
            java.lang.String r2 = "osu"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "!requestReward || !needReward,doActionWithToken onFailed, JSONException:"
            r1.append(r0)
            java.lang.String r0 = r5.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1160410gC4.LIZIZ(r6, r0)
        La1:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "invoke before: requestReward=true, needReward="
            r1.<init>(r0)
            boolean r0 = r8.LJIIIIZZ
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            X.C1160410gC4.LIZJ(r6, r0)
            X.0fx4 r2 = r8.LJII
            r1 = 1
            java.lang.String r0 = "success"
            r2.LIZ(r1, r3, r0)
            return
        Lbd:
            X.0g00 r3 = new X.0g00
            java.lang.String r2 = r8.LJIIIZ
            org.json.JSONObject r1 = r8.LJI
            X.0fzk r0 = new X.0fzk
            r0.<init>()
            r3.<init>(r2, r1, r0)
            X.RunnableC436420GxB.LIZ(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1152760fzj.onSuccess():void");
    }

    @Override // X.InterfaceC1145480fnz
    public final void LIZ(int i, int i2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_msg", "start exciting video ad error");
            jSONObject.put("detail_error_code", i2);
            jSONObject.put("detail_error_msg", str);
            jSONObject.put("extraInfo", (Object) null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.LuckyCatAdXBridge$handle$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IExcitingVideoAdCallback onFailed: JSONException:");
            sb.append(e.getMessage());
            C1160410gC4.LIZIZ("LuckyCatAdXBridge", StringBuilderCache.release(sb));
        }
        int i3 = 0;
        C1156380g5Z.LJ(false, i, this.LJI);
        switch (i) {
            case 90040:
                break;
            case 90041:
                i3 = 4;
                break;
            case 90042:
                i3 = 5;
                break;
            default:
                i3 = 7;
                break;
        }
        jSONObject.put("error_code", i3);
        C1160410gC4.LIZJ("LuckyCatAdXBridge", "invoke before: IExcitingVideoAdCallback onFailed");
        this.LIZIZ.getClass();
        C1151750fy6.LJ("failed", jSONObject, null);
        this.LJII.LIZ(1, jSONObject, "failed");
    }

    public C1152760fzj(C1151750fy6 c1151750fy6, boolean z, String str, String str2, String str3, JSONObject jSONObject, C1151110fx4 c1151110fx4, boolean z2, String str4) {
        this.LIZIZ = c1151750fy6;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = jSONObject;
        this.LJII = c1151110fx4;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = str4;
    }
}
